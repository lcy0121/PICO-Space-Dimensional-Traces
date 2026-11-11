package com.lcy.spatiallearning.state

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.data.*
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class LearningServiceTest {
    private val reducer=LearningReducer(catalog())
    @Test fun failedPersistenceIsNotPublishedAndCanBeRetried()=runBlocking {
        val disk=MemoryStorage();val service=LearningService(reducer,ProgressRepository(disk,ProgressCodec(reducer)))
        service.initialize();disk.fail=true
        try { service.dispatch(LearningAction.Enter(LessonId.MAPPING));fail() } catch(_:java.io.IOException) { }
        assertNull(service.state.value.currentLesson);assertEquals(0L,service.state.value.revision)
        assertNotNull((service.status.value as LearningStatus.Ready).saveError)
        disk.fail=false;service.dispatch(LearningAction.Enter(LessonId.MAPPING));assertEquals(LessonId.MAPPING,service.state.value.currentLesson)
    }
    @Test fun futureVersionBlocksActionsAndPreservesBytes()=runBlocking {
        val disk=MemoryStorage();disk.bytes="{\"schemaVersion\":99}".toByteArray();val original=disk.read()!!
        val service=LearningService(reducer,ProgressRepository(disk,ProgressCodec(reducer)));service.initialize()
        assertTrue(service.status.value is LearningStatus.Blocked)
        try { service.dispatch(LearningAction.Enter(LessonId.MAPPING));fail() } catch(_:IllegalStateException) { }
        assertArrayEquals(original,disk.bytes)
    }
    @Test fun concurrentActionsProduceOneAcknowledgedSnapshot()=runBlocking {
        val disk=MemoryStorage();val repo=ProgressRepository(disk,ProgressCodec(reducer));val service=LearningService(reducer,repo);service.initialize()
        coroutineScope { (1..20).map { i->async(Dispatchers.Default) { service.dispatch(LearningAction.Configure(Settings(i%2==0,true))) } }.awaitAll() }
        assertEquals(SavedProgress.from(service.state.value),(repo.load() as LoadResult.Restored).progress)
    }
}
