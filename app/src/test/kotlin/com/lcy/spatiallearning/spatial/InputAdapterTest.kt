package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class InputAdapterTest {
    @Test fun queuedVolumeNudgesUseCommittedMixAndSwitchesPreserveLevels()=runBlocking { fixture { s,a,d->
        assertEquals(1,s.state.value.settings.audibleMusic)
        val changes=List(6) { a.submit(InputIntent.Configure(musicDelta=1)) }
        changes.forEach { it.await() }
        assertEquals(4,s.state.value.settings.musicLevel)
        assertEquals(3L,s.state.value.revision)
        a.submit(InputIntent.Configure(music=false)).await()
        assertEquals(0,s.state.value.settings.audibleMusic)
        assertEquals(2,s.state.value.settings.audibleCue)
        val restored=ProgressCodec(s.reducer).decode(d.read()!!) as DecodedProgress.Ready
        assertEquals(s.state.value.settings,restored.progress.state.settings)
        a.submit(InputIntent.Configure(audio=false)).await()
        a.submit(InputIntent.Configure(music=true)).await()
        assertEquals(0,s.state.value.settings.audibleMusic)
        assertEquals(0,s.state.value.settings.audibleCue)
        a.submit(InputIntent.Configure(audio=true)).await()
        assertEquals(4,s.state.value.settings.audibleMusic)
    } }

    @Test fun queuedVoiceChangesSurviveMuteAndRestoreWithoutChangingMusic()=runBlocking { fixture { s,a,d->
        val play=a.submit(InputIntent.Configure(autoNarrate=true))
        val quieter=List(5) { a.submit(InputIntent.Configure(voiceDelta=-1)) }
        play.await()
        quieter.forEach { it.await() }
        assertEquals(Settings(voiceLevel=0,autoNarrate=true),s.state.value.settings)
        a.submit(InputIntent.Configure(voiceDelta=1)).await()
        a.submit(InputIntent.Configure(audio=false)).await()
        assertEquals(0,s.state.value.settings.audibleVoice)
        val saved=ProgressCodec(s.reducer).decode(d.read()!!) as DecodedProgress.Ready
        assertEquals(Settings(audioEnabled=false,voiceLevel=1,autoNarrate=true),saved.progress.state.settings)
        a.submit(InputIntent.Configure(audio=true)).await()
        assertEquals(1,s.state.value.settings.audibleVoice)
        assertEquals(1,s.state.value.settings.audibleMusic)
    } }

    @Test fun nonQuestionPointTapInspectsWithoutSavingAndPreviewRejectsOldDragContext()=runBlocking { fixture { s,a,d->
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await()
        val old=s.state.value;val bytes=d.read()
        assertTrue(a.submit(InputIntent.ToggleSample(5,a.context.value!!)).await())
        assertEquals(5,s.state.value.projection.sample);assertEquals(old.revision,s.state.value.revision)
        assertArrayEquals(bytes,d.read())
        a.submit(InputIntent.Step("projection.orientation",a.context.value!!)).await()
        a.submit(InputIntent.Mode(ManipulationMode.PARAMETERS,a.context.value!!)).await()
        val key=a.context.value!!;val manual=s.state.value.lessons.getValue(LessonId.PROJECTION).parameters
        assertTrue(a.submit(InputIntent.Act(LearningAction.PreviewPca(true),key)).await())
        assertEquals(ManipulationMode.OBSERVE,a.mode.value)
        assertFalse(a.submit(InputIntent.Drag(20.0,30.0,ManipulationMode.PARAMETERS,key)).await())
        assertEquals(manual,s.state.value.lessons.getValue(LessonId.PROJECTION).parameters)
    } }
    private suspend fun fixture(block: suspend (LearningService,InputAdapter,MemoryStorage)->Unit) {
        val r=LearningReducer(catalog());val disk=MemoryStorage();val service=LearningService(r,ProgressRepository(disk,ProgressCodec(r)));service.initialize()
        val scope=CoroutineScope(SupervisorJob()+Dispatchers.Default)
        try { block(service,InputAdapter(service,scope),disk) } finally { scope.cancel() }
    }
    @Test fun topicSwitchPreservesParametersAndResumesTheLastStep()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await()
        a.submit(InputIntent.Step("mapping.transfer",a.context.value!!)).await()
        a.submit(InputIntent.Set(Control.HEIGHT,1.7,a.context.value!!)).await()
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await();a.submit(InputIntent.Open(LessonId.MAPPING)).await()
        assertEquals("mapping.transfer",s.state.value.lessons.getValue(LessonId.MAPPING).stepId)
        assertEquals(1.7,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,0.0)
    } }
    @Test fun staleContextCannotEditTheNewExperimentAndResetInvalidatesDrags()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await();a.submit(InputIntent.Step("mapping.separate",a.context.value!!)).await()
        val old=a.context.value!!;a.submit(InputIntent.Act(LearningAction.ResetExperiment,old)).await()
        assertFalse(a.submit(InputIntent.Set(Control.HEIGHT,9.0,old)).await())
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await()
        assertFalse(a.submit(InputIntent.Set(Control.HEIGHT,2.0,old)).await())
        assertEquals(4.0,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,0.0)
    } }
    @Test fun highFrequencyInputKeepsFinalValueBeforeAQueuedBarrier()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await();a.submit(InputIntent.Step("mapping.separate",a.context.value!!)).await()
        val key=a.context.value!!;val pending=(0..100).map { a.submit(InputIntent.Set(Control.AMOUNT,it/100.0,key)) }
        a.submit(InputIntent.Act(LearningAction.SelectAnswer("feature"),key)).await()
        val accepted=pending.map { it.await() }
        assertEquals(1.0,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.amount,0.0)
        assertTrue(accepted.count { it }<20)
        a.submit(InputIntent.Act(LearningAction.Check,key)).await();assertNotNull(s.state.value.feedback)
    } }
    @Test fun observationAndParameterNudgesUseLatestStateAndSeparateResets()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await();a.submit(InputIntent.Step("projection.orientation",a.context.value!!)).await()
        val key=a.context.value!!;val old=s.state.value.lessons
        a.submit(InputIntent.Nudge(Control.VIEW_YAW,15.0,key)).await();assertEquals(old,s.state.value.lessons)
        a.submit(InputIntent.Nudge(Control.PLANE_YAW,5.0,key)).await()
        val params=s.state.value.lessons.getValue(LessonId.PROJECTION).parameters
        a.submit(InputIntent.Act(LearningAction.ResetObservation,key)).await()
        assertEquals(params,s.state.value.lessons.getValue(LessonId.PROJECTION).parameters)
        assertEquals(ObservationState(),s.state.value.observation)
    } }
    @Test fun sampleTapsAndBothDragModesUseTheCanonicalState()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await();val key=a.context.value!!
        a.submit(InputIntent.Step("projection.overlap",key)).await();val pair=a.context.value!!
        val taps=listOf(a.submit(InputIntent.ToggleSample(4,pair)),a.submit(InputIntent.ToggleSample(5,pair)))
        taps.forEach { it.await() }
        assertEquals(listOf(4,5),s.state.value.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").selectedSamples)
        a.submit(InputIntent.Mode(ManipulationMode.PARAMETERS,pair)).await()
        assertEquals(ManipulationMode.PARAMETERS,a.mode.value)
        a.submit(InputIntent.Step("projection.orientation",a.context.value!!)).await()
        a.submit(InputIntent.Drag(0.0,10.0,ManipulationMode.PARAMETERS,a.context.value!!)).await()
        assertTrue(ExperimentPresenter.angles(s.state.value.lessons.getValue(LessonId.PROJECTION).parameters.basis).second<90.0)
    } }
    @Test fun continuousDragCoalescesAndANewStepStartsInObservationMode()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await();a.submit(InputIntent.Step("mapping.separate",a.context.value!!)).await()
        a.submit(InputIntent.Mode(ManipulationMode.PARAMETERS,a.context.value!!)).await()
        val key=a.context.value!!
        val burst=(1..100).map { a.submit(InputIntent.Drag(0.0,-.1,ManipulationMode.PARAMETERS,key)) }
        val accepted=burst.map { it.await() }
        assertTrue(accepted.count { it }<20)
        assertEquals(4.2,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,1e-9)
        a.submit(InputIntent.Step("mapping.boundary",a.context.value!!)).await()
        assertEquals(ManipulationMode.OBSERVE,a.mode.value)
    } }
    @Test fun settingsFromDifferentWindowsDoNotOverwriteEachOther()=runBlocking { fixture { s,a,_->
        val audio=a.submit(InputIntent.Configure(audio=false));val motion=a.submit(InputIntent.Configure(reducedMotion=false))
        audio.await();motion.await();assertEquals(Settings(false,false),s.state.value.settings)
    } }
    @Test fun cancelRejectsOldGestureButNewInputStillWorksAtBounds()=runBlocking { fixture { s,a,_->
        a.submit(InputIntent.Open(LessonId.MAPPING)).await();a.submit(InputIntent.Step("mapping.separate",a.context.value!!)).await()
        val old=a.context.value!!;a.submit(InputIntent.Cancel(old)).await()
        assertFalse(a.submit(InputIntent.Set(Control.HEIGHT,3.0,old)).await())
        val key=a.context.value!!
        assertFalse(a.submit(InputIntent.Set(Control.HEIGHT,Double.NaN,key)).await())
        assertNotNull(a.status.value.error)
        assertTrue(a.submit(InputIntent.Set(Control.HEIGHT,99.0,key)).await())
        assertEquals(12.0,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,0.0)
        assertTrue(a.submit(InputIntent.Set(Control.HEIGHT,-99.0,key)).await())
        assertEquals(-1.0,s.state.value.lessons.getValue(LessonId.MAPPING).parameters.height,0.0)
    } }
    @Test fun obliquePlaneIsPreservedWhenTheSavedExperimentReopens()=runBlocking { fixture { s,a,d->
        a.submit(InputIntent.Open(LessonId.PROJECTION)).await();a.submit(InputIntent.Step("projection.orientation",a.context.value!!)).await()
        val key=a.context.value!!
        a.submit(InputIntent.Set(Control.PLANE_PITCH,23.0,key)).await();a.submit(InputIntent.Set(Control.PLANE_YAW,47.0,key)).await()
        val before=s.state.value.lessons.getValue(LessonId.PROJECTION).parameters.basis
        val r=LearningReducer(catalog());val reopened=LearningService(r,ProgressRepository(d,ProgressCodec(r)));reopened.initialize()
        assertNull(reopened.state.value.currentLesson)
        reopened.dispatch(LearningAction.Continue())
        val after=reopened.state.value.lessons.getValue(LessonId.PROJECTION).parameters.basis
        assertEquals(1.0,before.u.cross(before.v).dot(after.u.cross(after.v)),1e-10)
    } }
    @Test fun saveFailureKeepsOldStateAndQueueRemainsUsable()=runBlocking { fixture { s,a,d->
        d.fail=true;assertFalse(a.submit(InputIntent.Open(LessonId.MAPPING)).await());assertNull(s.state.value.currentLesson);assertNotNull(a.status.value.error)
        d.fail=false;assertTrue(a.submit(InputIntent.Open(LessonId.MAPPING)).await());assertNull(a.status.value.error)
    } }
}
