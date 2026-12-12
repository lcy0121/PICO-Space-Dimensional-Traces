package com.lcy.spatiallearning.platform

import android.app.Application
import com.lcy.spatiallearning.spatial.ExperimentFrames
import com.pico.spatial.ui.foundation.dsl.launch
import com.lcy.spatiallearning.mainApp
import com.lcy.spatiallearning.content.ContentRepository
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import java.io.File

sealed interface LearningStartup {
    data object Loading: LearningStartup
    data class Ready(val service: LearningService,val input: com.lcy.spatiallearning.spatial.InputAdapter): LearningStartup {
        val frames = ExperimentFrames(service.reducer.catalog)
    }
    data class Failed(val detail: String): LearningStartup
}

class SpatialApplication : Application() {
    val audio by lazy { com.lcy.spatiallearning.audio.AudioController(this) }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mutableLearning = MutableStateFlow<LearningStartup>(LearningStartup.Loading)
    val learning: StateFlow<LearningStartup> = mutableLearning.asStateFlow()

    override fun onCreate() {
        super.onCreate()
        audio // Register lifecycle callbacks before the launch activity resumes.
        scope.launch {
            try {
                val catalog = ContentRepository { name -> assets.open("content/$name").bufferedReader(Charsets.UTF_8).use { it.readText() } }.loadCatalog()
                val reducer = LearningReducer(catalog)
                val repository = ProgressRepository(AndroidProgressStorage(File(filesDir, "progress.json")), ProgressCodec(reducer))
                val service = LearningService(reducer, repository)
                service.initialize()
                mutableLearning.value = LearningStartup.Ready(service,com.lcy.spatiallearning.spatial.InputAdapter(service,scope))
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                mutableLearning.value = LearningStartup.Failed(e.message ?: "内容或存档加载失败")
            }
        }
        launch(::mainApp)
    }
}
