package com.lcy.spatiallearning.data

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class MemoryStorage: ProgressStorage {
    var bytes: ByteArray?=null;var original: ByteArray?=null;var fail=false
    override fun read()=bytes?.clone()
    override fun write(bytes: ByteArray) { if(fail) throw java.io.IOException("interrupted write");this.bytes=bytes.clone() }
    override fun backup(bytes: ByteArray) { original=bytes.clone() }
}
class ProgressRepositoryTest {
    private val reducer=LearningReducer(catalog());private val codec=ProgressCodec(reducer)
    private fun next()=SavedProgress.from(reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.MAPPING)))
    @Test fun firstUseAndReopenAreDistinct()= runBlocking {
        val disk=MemoryStorage();val repo=ProgressRepository(disk,codec)
        assertTrue(repo.load() is LoadResult.First);repo.save(next())
        assertEquals(next(),(ProgressRepository(disk,codec).load() as LoadResult.Restored).progress)
    }
    @Test fun healthyMigrationKeepsEarlierAbnormalOriginal() = runBlocking {
        val disk=MemoryStorage()
        val sentinel=byteArrayOf(-1,18,0)
        disk.original=sentinel.clone()
        disk.bytes=String(codec.encode(next())).replace("\"schemaVersion\":6","\"schemaVersion\":2")
            .replace(",\"musicEnabled\":true,\"autoNarrate\":false,\"levels\":[1,2,3]","").toByteArray()
        val repo=ProgressRepository(disk,codec)
        val old=repo.load() as LoadResult.Recovered
        assertArrayEquals(sentinel,disk.original)
        repo.save(SavedProgress.from(reducer.reduce(old.progress.state,LearningAction.Enter(LessonId.PROJECTION))))
        assertArrayEquals(sentinel,disk.original)
    }
    @Test fun futureDataCannotBeSilentlyOverwritten()= runBlocking {
        val disk=MemoryStorage();disk.bytes="{\"schemaVersion\":99}".toByteArray();val before=disk.read()!!
        val repo=ProgressRepository(disk,codec);assertEquals(LoadResult.UnsupportedVersion(99),repo.load())
        try { repo.save(next());fail("Future file overwritten") } catch(_: UnsupportedProgressVersion) { }
        assertArrayEquals(before,disk.bytes)
    }
    @Test fun corruptionPreservesOriginalAndReportsRecovery()= runBlocking {
        val disk=MemoryStorage();disk.bytes=byteArrayOf(1,2,3)
        val repo=ProgressRepository(disk,codec);assertTrue(repo.load() is LoadResult.Recovered)
        assertArrayEquals(byteArrayOf(1,2,3),disk.original);assertArrayEquals(byteArrayOf(1,2,3),disk.bytes)
        repo.save(next());assertTrue(repo.load() is LoadResult.Restored)
    }
    @Test fun failedSaveDoesNotDestroyPreviouslyAcknowledgedState()= runBlocking {
        val disk=MemoryStorage();val repo=ProgressRepository(disk,codec);repo.save(next());val before=disk.read()!!
        disk.fail=true
        try { repo.save(SavedProgress.from(reducer.reduce(next().state,LearningAction.Configure(Settings(false,false)))));fail() } catch(_: java.io.IOException) { }
        assertArrayEquals(before,disk.bytes)
    }
    @Test fun lateOlderRevisionCannotWin()= runBlocking {
        val disk=MemoryStorage();val repo=ProgressRepository(disk,codec);val newer=SavedProgress.from(reducer.reduce(next().state,LearningAction.Configure(Settings(false,false))))
        repo.save(newer)
        try { repo.save(next());fail("Stale write accepted") } catch(_: StaleProgress) { }
        assertEquals(newer,(repo.load() as LoadResult.Restored).progress)
        repo.save(newer) // byte-identical idempotent retry is safe
    }
    @Test fun sequentialConcurrentSavesNeverLoseTheLatestConfirmedRevision()= runBlocking {
        val disk=MemoryStorage();val repo=ProgressRepository(disk,codec)
        coroutineScope { (1L..20L).map { revision->async { try { repo.save(SavedProgress(next().state.copy(revision=revision))) } catch(_: StaleProgress) { } } }.awaitAll() }
        assertEquals(20L,(repo.load() as LoadResult.Restored).progress.revision)
    }
}
