package com.lcy.spatiallearning.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

interface ProgressStorage {
    fun read(): ByteArray?
    fun write(bytes: ByteArray)
    /** Retain one latest abnormal original; never an unbounded history. */
    fun backup(bytes: ByteArray)
}
class UnsupportedProgressVersion(val version: Int): IllegalStateException("Unsupported progress version $version; original preserved")
class StaleProgress: IllegalStateException("Refusing stale or conflicting progress revision")

/** Exactly one application-owned instance per storage path; all writers go through this mutex. */
class ProgressRepository(private val storage: ProgressStorage,val codec: ProgressCodec) {
    private val mutex=Mutex()
    private fun needsRecoveryCopy(result: DecodedProgress.Ready) =
        result.notices.any { it != "MIGRATED_V1" && it != "MIGRATED_V2" && it != "MIGRATED_V3" && it != "MIGRATED_V4" && it != "MIGRATED_V5" }

    suspend fun load(): LoadResult = withContext(Dispatchers.IO) { mutex.withLock {
        try {
            val bytes=storage.read() ?: return@withLock LoadResult.First(SavedProgress.from(codec.reducer.initial()))
            when(val read=codec.decode(bytes)) {
                is DecodedProgress.Unsupported -> LoadResult.UnsupportedVersion(read.version)
                is DecodedProgress.Corrupt -> { storage.backup(bytes);LoadResult.Recovered(SavedProgress.from(codec.reducer.initial()),listOf("CORRUPT_ORIGINAL_PRESERVED",read.detail)) }
                is DecodedProgress.Ready -> if(read.notices.isEmpty()) LoadResult.Restored(read.progress) else {
                    if (needsRecoveryCopy(read)) storage.backup(bytes)
                    LoadResult.Recovered(read.progress,read.notices)
                }
            }
        } catch(e: Exception) {
            if(e is kotlinx.coroutines.CancellationException) throw e
            LoadResult.Failed(e.message ?: "Storage read failed")
        }
    } }
    suspend fun save(snapshot: SavedProgress): Unit = withContext(Dispatchers.IO) { mutex.withLock {
        val bytes=codec.encode(snapshot)
        val old=storage.read()
        if(old!=null) when(val decoded=codec.decode(old)) {
            is DecodedProgress.Unsupported -> throw UnsupportedProgressVersion(decoded.version)
            is DecodedProgress.Corrupt -> storage.backup(old)
            is DecodedProgress.Ready -> {
                if(snapshot.revision==decoded.progress.revision && old.contentEquals(bytes)) return@withLock
                if(snapshot.revision<=decoded.progress.revision) throw StaleProgress()
                if(needsRecoveryCopy(decoded)) storage.backup(old)
            }
        }
        storage.write(bytes)
    } }
}
