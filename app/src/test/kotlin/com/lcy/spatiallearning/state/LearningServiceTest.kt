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
    @Test fun archiveCollectionWaitsForDiskAcknowledgementAndRetriesWithoutChangingMath()=runBlocking {
        val disk=MemoryStorage();val service=LearningService(reducer,ProgressRepository(disk,ProgressCodec(reducer)));service.initialize()
        service.dispatch(LearningAction.OpenArchiveClue("mapping.annotation_01"))
        val initial=service.state.value
        disk.fail=true
        try { service.dispatch(LearningAction.DiscoverClue("mapping.annotation_01",true));fail() } catch(_:java.io.IOException) { }
        assertEquals(initial,service.state.value)
        disk.fail=false;service.dispatch(LearningAction.DiscoverClue("mapping.annotation_01",true))
        assertTrue(service.state.value.clues.getValue("mapping.annotation_01"));assertEquals(initial.lessons,service.state.value.lessons)
        val restored=LearningService(reducer,ProgressRepository(disk,ProgressCodec(reducer)));restored.initialize()
        assertEquals(service.state.value.clues,restored.state.value.clues)
    }
    @Test fun concurrentDuplicateFragmentViewsAreOnePersistedCollection()=runBlocking {
        val disk=MemoryStorage();val service=LearningService(reducer,ProgressRepository(disk,ProgressCodec(reducer)));service.initialize()
        service.dispatch(LearningAction.OpenArchiveClue("projection.annotation_01"))
        coroutineScope { (1..12).map { async { service.dispatch(LearningAction.DiscoverClue("projection.annotation_01",true)) } }.awaitAll() }
        assertEquals(1L,service.state.value.revision)
        assertEquals(mapOf("projection.annotation_01" to true),service.state.value.clues)
    }
}
