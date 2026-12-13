package com.lcy.spatiallearning.data

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class ProgressCodecTest {
    private val reducer=LearningReducer(catalog())
    private val codec=ProgressCodec(reducer)
    fun sample(): SavedProgress {
        var s=reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.transfer"))
        s=reducer.reduce(s,LearningAction.Configure(Settings(false,true)))
        s=reducer.reduce(s,LearningAction.OpenArchiveClue("mapping.annotation_01"))
        s=reducer.reduce(s,LearningAction.DiscoverClue("mapping.annotation_01",true))
        s=reducer.reduce(s,LearningAction.Observe(30.0,20.0))
        return SavedProgress.from(s)
    }
    @Test fun roundTripPreservesProgressButNotObservationOrActiveRoute() {
        val saved=sample();val read=codec.decode(codec.encode(saved)) as DecodedProgress.Ready
        assertEquals(saved,read.progress);assertTrue(read.notices.isEmpty());assertNull(read.progress.state.currentLesson)
        assertEquals(ObservationState(),read.progress.state.observation)
    }
    @Test fun savedMappingExperimentsKeepTheirOldSettingsUntilExplicitReset() {
        for ((stepId, previous) in mapOf(
            "mapping.separate" to Parameters(amount=1.0, height=4.0),
            "mapping.transfer" to Parameters(amount=1.0, height=1.0)
        )) {
            val lesson = LessonId.MAPPING
            val completed = listOf(LearningAction.Enter(lesson, stepId), LearningAction.SetParameters(previous),
                LearningAction.SelectAnswer("feature"), LearningAction.Check).fold(reducer.initial(), reducer::reduce)
            val decoded = codec.decode(codec.encode(SavedProgress.from(completed))) as DecodedProgress.Ready
            assertTrue(decoded.notices.isEmpty())
            val resumed = reducer.reduce(decoded.progress.state, LearningAction.Continue())
            val saved = resumed.lessons.getValue(lesson)
            assertEquals(previous, saved.parameters)
            assertTrue(saved.exercises.getValue(stepId).independentCorrect)
            val reset = reducer.reduce(resumed, LearningAction.ResetExperiment).lessons.getValue(lesson)
            assertEquals(reducer.step(resumed)!!.initial, reset.parameters)
            assertNotEquals(previous, reset.parameters)
            assertEquals(saved.exercises, reset.exercises)
        }
    }

    @Test fun oldV2MutedSaveGainsIndependentMixWithoutChangingProgress() {
        val current=String(codec.encode(sample()))
        val legacy=current.replace("\"schemaVersion\":6","\"schemaVersion\":2")
            .replace(Regex(""","musicEnabled":true,"autoNarrate":false,"levels":\[[0-9,]+\]"""),"")
        val restored=codec.decode(legacy.toByteArray()) as DecodedProgress.Ready
        assertEquals(sample(),restored.progress)
        assertTrue("MIGRATED_V2" in restored.notices)
    }

    @Test fun independentMixSurvivesRestartAndRejectsDamagedLevels() {
        val mixed=Settings(audioEnabled=false,reducedMotion=true,musicLevel=2,cueLevel=4,musicEnabled=false,autoNarrate=true,voiceLevel=2)
        val snapshot=SavedProgress.from(reducer.reduce(sample().state,LearningAction.Configure(mixed)))
        val encoded=codec.encode(snapshot)
        assertEquals(snapshot,(codec.decode(encoded) as DecodedProgress.Ready).progress)
        val bad=String(encoded).replace("[2,4,2]","[2,4,5]").toByteArray()
        assertTrue(codec.decode(bad) is DecodedProgress.Corrupt)
    }

    @Test fun rc3PreservesSilentMixProgressAndKnnAcrossTheFirstWrite() {
        var state=reducer.reduce(sample().state,LearningAction.Enter(LessonId.DISTANCE,"distance.vote"))
        state=reducer.reduce(state,LearningAction.Configure(Settings(musicLevel=0,cueLevel=3,voiceLevel=4)))
        val saved=SavedProgress.from(state)
        val legacy=String(codec.encode(saved)).replace("\"schemaVersion\":6","\"schemaVersion\":4")
            .replace("\"musicEnabled\":true,\"autoNarrate\":false,\"levels\":[0,3,4]","\"levels\":[0,3,4]")
        val read=codec.decode(legacy.encodeToByteArray()) as DecodedProgress.Ready
        assertEquals(listOf("MIGRATED_V4"),read.notices)
        assertEquals(saved,read.progress)
        assertEquals(0,read.progress.state.settings.audibleMusic)
        assertEquals(saved,(codec.decode(codec.encode(read.progress)) as DecodedProgress.Ready).progress)
        assertTrue(codec.decode(legacy.replace("[0,3,4]","[0,3,7]").encodeToByteArray()) is DecodedProgress.Corrupt)
    }

    @Test fun musicOnlyV5KeepsMuteAndStartsWithManualNarration() {
        val state = reducer.reduce(sample().state, LearningAction.Configure(Settings(musicEnabled=false)))
        val saved = SavedProgress.from(state)
        val old = String(codec.encode(saved)).replace("\"schemaVersion\":6","\"schemaVersion\":5")
            .replace("\"autoNarrate\":false,\"levels\":[1,2,3]", "\"levels\":[1,2]")
        val read = codec.decode(old.toByteArray()) as DecodedProgress.Ready
        assertEquals(listOf("MIGRATED_V5"), read.notices)
        assertEquals(saved, read.progress)
        assertEquals(0, read.progress.state.settings.audibleMusic)
        assertFalse(read.progress.state.settings.autoNarrate)
        assertTrue(codec.decode(old.replace("[1,2]","[1,2,3]").toByteArray()) is DecodedProgress.Corrupt)
    }

    @Test fun selectedOverlapSamplesSurviveRoundTrip() {
        var s=reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.PROJECTION,"projection.overlap"))
        s=reducer.reduce(s,LearningAction.SelectSamples(listOf(4,5)))
        s=reducer.reduce(s,LearningAction.SelectAnswer("lost"))
        val saved=SavedProgress.from(s)
        assertEquals(saved,(codec.decode(codec.encode(saved)) as DecodedProgress.Ready).progress)
    }
    @Test fun futureVersionRemainsUnsupportedEvenWithUnknownFields() {
        val decoded=codec.decode("{\"schemaVersion\":99,\"futureData\":true}".toByteArray())
        assertEquals(DecodedProgress.Unsupported(99),decoded)
    }
    @Test fun corruptBytesAndUnknownCurrentFieldsAreNotFirstUse() {
        assertTrue(codec.decode(byteArrayOf(0,-1,4)) is DecodedProgress.Corrupt)
        val text=String(codec.encode(sample())).replace("\"schemaVersion\":6","\"schemaVersion\":6,\"unknown\":true")
        assertTrue(codec.decode(text.toByteArray()) is DecodedProgress.Corrupt)
    }
    @Test fun outOfBoundsParametersRecoverWithAnExplicitNotice() {
        val text=String(codec.encode(sample())).replace("\"amount\":1.0","\"amount\":99.0")
        val recovered=codec.decode(text.toByteArray()) as DecodedProgress.Ready
        assertTrue(recovered.notices.isNotEmpty());assertEquals(1.0,recovered.progress.state.lessons.getValue(LessonId.MAPPING).parameters.amount,0.0)
    }
    @Test fun unknownStepResetsItsParametersToTheFallbackExperiment() {
        val text=String(codec.encode(sample())).replace("mapping.transfer", "mapping.removed")
        val read=codec.decode(text.toByteArray()) as DecodedProgress.Ready
        val restored=read.progress.state.lessons.getValue(LessonId.MAPPING)
        assertEquals("mapping.entry",restored.stepId)
        assertEquals(reducer.catalog.lessons.getValue(LessonId.MAPPING).steps.first().initial,restored.parameters)
    }
    @Test fun knownV1FormatMigratesWithoutInventingPriorReleaseHistory() {
        val current=String(codec.encode(sample()))
        val old=current.replace(",\"musicEnabled\":true,\"autoNarrate\":false,\"levels\":[1,2,3]","").replace("\"schemaVersion\":6","\"schemaVersion\":1").replace("\"settings\":{\"audioEnabled\":false,\"reducedMotion\":true}","\"soundEnabled\":false,\"reducedMotion\":true")
        val read=codec.decode(old.toByteArray()) as DecodedProgress.Ready
        assertFalse(read.progress.state.settings.audioEnabled);assertTrue(read.notices.contains("MIGRATED_V1"))
    }
}
