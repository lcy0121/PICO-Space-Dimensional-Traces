package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class AccessibleInputTest {
    private suspend fun fixture(block: suspend (LearningService,InputAdapter,CoroutineScope)->Unit) {
        val r=LearningReducer(catalog());val s=LearningService(r,ProgressRepository(MemoryStorage(),ProgressCodec(r)));s.initialize()
        val scope=CoroutineScope(SupervisorJob()+Dispatchers.Default)
        try { block(s,InputAdapter(s,scope),scope) } finally { scope.cancel() }
    }
    @Test fun publishedPointActionUsesTheSameSelectionAndRejectsStaleContexts()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await()
        a.submit(InputIntent.Step("projection.overlap",a.context.value!!)).await()
        val key=a.context.value!!
        assertTrue(a.offer(InputIntent.ToggleSample(0,key)))
        a.submit(InputIntent.Cancel(key)).await() // A discrete barrier waits behind the offered input.
        assertEquals(listOf(0),s.state.value.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").selectedSamples)
        assertFalse(a.offer(InputIntent.ToggleSample(1,key)))
        assertEquals(listOf(0),s.state.value.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").selectedSamples)
    } }
    @Test fun publishedPlaneNudgeChangesParametersButObservationDoesNot()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await()
        a.submit(InputIntent.Step("mapping.separate",a.context.value!!)).await()
        val key=a.context.value!!;val p=s.state.value.lessons.getValue(LessonId.MAPPING).parameters
        assertTrue(a.offer(InputIntent.Nudge(Control.HEIGHT,0.25,key)))
        a.submit(InputIntent.Nudge(Control.VIEW_YAW,5.0,key)).await()
        assertEquals(p.height+0.25,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,0.0)
        assertEquals(p.amount,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.amount,0.0)
        assertEquals(5.0,s.state.value.observation.yaw,0.0)
    } }
    @Test fun closedQueueReportsUnhandledInsteadOfClaimingSuccess()=runBlocking { fixture { _,a,scope->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await()
        val key=a.context.value!!
        scope.coroutineContext[Job]!!.cancelAndJoin()
        assertFalse(a.offer(InputIntent.Nudge(Control.HEIGHT,0.25,key)))
        assertEquals(0,a.status.value.pending)
    } }
}
