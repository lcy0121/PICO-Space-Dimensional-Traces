package com.lcy.spatiallearning.state

import com.lcy.spatiallearning.data.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

sealed interface LearningStatus {
    data object Loading: LearningStatus
    data class Ready(val notices: List<String>, val saveError: String? = null): LearningStatus
    data class Blocked(val detail: String): LearningStatus
}

/** One application-owned writer: a state is published only after its snapshot is acknowledged. */
class LearningService(val reducer: LearningReducer, private val repository: ProgressRepository) {
    private val mutex = Mutex()
    private val initialized = CompletableDeferred<Unit>()
    private val mutableState = MutableStateFlow(reducer.initial())
    private val mutableStatus = MutableStateFlow<LearningStatus>(LearningStatus.Loading)
    val state: StateFlow<LearningState> = mutableState.asStateFlow()
    val status: StateFlow<LearningStatus> = mutableStatus.asStateFlow()

    suspend fun initialize() = mutex.withLock {
        if (initialized.isCompleted) return@withLock
        when (val loaded = repository.load()) {
            is LoadResult.First -> { mutableState.value = loaded.progress.state; mutableStatus.value = LearningStatus.Ready(emptyList()) }
            is LoadResult.Restored -> { mutableState.value = loaded.progress.state; mutableStatus.value = LearningStatus.Ready(emptyList()) }
            is LoadResult.Recovered -> { mutableState.value = loaded.progress.state; mutableStatus.value = LearningStatus.Ready(loaded.notices) }
            is LoadResult.UnsupportedVersion -> mutableStatus.value = LearningStatus.Blocked("存档版本 ${loaded.version} 无法读取。已保留原文件并暂停保存。")
            is LoadResult.Failed -> mutableStatus.value = LearningStatus.Blocked("读取存档失败，已暂停保存：${loaded.detail}")
        }
        initialized.complete(Unit)
        Unit
    }

    suspend fun dispatch(action: LearningAction) {
        initialized.await()
        mutex.withLock {
            val ready = mutableStatus.value as? LearningStatus.Ready ?: error("Learning storage is blocked")
            val next = reducer.reduce(mutableState.value, action)
            // Cancellation between disk acknowledgement and publication must not strand the live revision.
            withContext(NonCancellable) {
                try {
                    if (next.revision != mutableState.value.revision) repository.save(SavedProgress.from(next))
                    mutableState.value = next
                    mutableStatus.value = ready.copy(saveError = null)
                } catch (e: Exception) {
                    mutableStatus.value = ready.copy(saveError = "本次修改保存失败：${e.message}")
                    throw e
                }
            }
        }
    }
}
