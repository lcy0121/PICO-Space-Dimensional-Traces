package com.lcy.spatiallearning.state

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.AssessmentResult
import org.junit.Assert.*
import org.junit.Test

class LearningReducerTest {
    private val reducer=LearningReducer(catalog())
    private fun enter(id: LessonId=LessonId.PROJECTION,step: String="projection.overlap"): LearningState {
        val s=reducer.reduce(reducer.initial(),LearningAction.Enter(id,step))
        return if(step=="projection.overlap") reducer.reduce(s,LearningAction.SelectSamples(listOf(0,1))) else s
    }
    private fun apply(s: LearningState,vararg actions: LearningAction)=actions.fold(s,reducer::reduce)
    @Test fun overlapAcceptsEveryValidPairAndRejectsDifferentLandings() {
        var wrong=apply(enter(),LearningAction.SelectSamples(listOf(0,2)),LearningAction.SelectAnswer("lost"),LearningAction.Check)
        assertTrue(wrong.feedback is AssessmentResult.TryAgain)
        for(pair in listOf(listOf(0,1),listOf(2,3),listOf(4,5),listOf(6,7))) {
            val s=apply(enter(),LearningAction.SelectSamples(pair),LearningAction.SelectAnswer("lost"),LearningAction.Check)
            assertEquals(AssessmentResult.Correct,s.feedback)
        }
    }
    @Test fun separationNeedsALiftAndResetRestoresTheFlatStart() {
        val flat=enter(LessonId.MAPPING,"mapping.separate")
        val checked=apply(flat,LearningAction.SelectAnswer("feature"),LearningAction.Check)
        assertTrue(checked.feedback is AssessmentResult.TryAgain)
        val lifted=apply(checked,LearningAction.SetParameters(Parameters(amount=1.0,height=4.0)),LearningAction.Check)
        assertEquals(AssessmentResult.Correct,lifted.feedback)
        val reset=apply(lifted,LearningAction.ResetExperiment,LearningAction.Check)
        assertTrue(reset.feedback is AssessmentResult.TryAgain)
        assertTrue(reset.lessons.getValue(LessonId.MAPPING).exercises.getValue("mapping.separate").solved)
    }
    @Test fun migrationUsesNewRadiiRatherThanCopyingTheOldHeight() {
        var s=enter(LessonId.MAPPING,"mapping.transfer")
        assertEquals(Parameters(amount=1.0,height=4.0),s.lessons.getValue(LessonId.MAPPING).parameters)
        s=apply(s,LearningAction.SelectAnswer("feature"),LearningAction.Check)
        assertTrue(s.feedback is AssessmentResult.TryAgain)
        s=apply(s,LearningAction.SetParameters(Parameters(amount=1.0,height=1.0)),LearningAction.Check)
        assertEquals(AssessmentResult.Correct,s.feedback)
    }
    @Test fun eitherTopicCanBeEnteredWithoutPreviousAnswers() {
        val s=enter(LessonId.MAPPING,"mapping.transfer");assertEquals(LessonId.MAPPING,s.currentLesson)
        assertNull(s.feedback);assertEquals(0,s.lessons.getValue(LessonId.PROJECTION).exercises.size)
    }
    @Test fun explorationDoesNotGradeAndOnlyCheckRecordsAttempt() {
        var s=enter();s=reducer.reduce(s,LearningAction.SelectAnswer("same"));assertNull(s.feedback)
        s=reducer.reduce(s,LearningAction.Check);assertTrue(s.feedback is AssessmentResult.TryAgain)
        assertEquals(1,s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").attempts)
        s=apply(s,LearningAction.Retry,LearningAction.SelectSamples(listOf(0,1)),LearningAction.SelectAnswer("lost"),LearningAction.Check)
        assertTrue(s.feedback is AssessmentResult.Correct)
    }
    @Test fun viewingExplanationIsNotIndependentSuccess() {
        val s=apply(enter(),LearningAction.Explain,LearningAction.SelectAnswer("lost"),LearningAction.Check)
        val p=s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair")
        assertTrue(p.solved);assertTrue(p.afterExplanationCorrect);assertFalse(p.independentCorrect)
        val only=apply(enter(),LearningAction.Explain).lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair")
        assertFalse(only.solved)
    }
    @Test fun hintsAndIndependentCorrectAreRecordedSeparately() {
        val helped=apply(enter(),LearningAction.Hint,LearningAction.SelectAnswer("lost"),LearningAction.Check).lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair")
        assertTrue(helped.solved);assertEquals(1,helped.hintsUsed);assertFalse(helped.independentCorrect)
        assertTrue(apply(enter(),LearningAction.SelectAnswer("lost"),LearningAction.Check).lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").independentCorrect)
    }
    @Test fun projectionRulesUseActualDatasetAndDeclaredObjective() {
        var s=enter(step="projection.orientation")
        s=apply(s,LearningAction.SelectAnswer("variance"),LearningAction.Check);assertTrue(s.feedback is AssessmentResult.TryAgain)
        s=apply(s,LearningAction.SetParameters(Parameters(basis("XY"))),LearningAction.Check);assertEquals(AssessmentResult.Correct,s.feedback)
        s=reducer.reduce(s,LearningAction.Enter(LessonId.PROJECTION,"projection.transfer"))
        s=apply(s,LearningAction.SelectAnswer("xz"),LearningAction.Check);assertTrue(s.feedback is AssessmentResult.TryAgain)
        s=apply(s,LearningAction.SetParameters(Parameters(basis("XZ"))),LearningAction.Check);assertEquals(AssessmentResult.Correct,s.feedback)
    }
    @Test fun observationDoesNotChangeMathOrPersistedRevision() {
        val s=enter(step="projection.orientation");val viewed=reducer.reduce(s,LearningAction.Observe(30.0,20.0))
        assertEquals(s.lessons,viewed.lessons);assertEquals(s.revision,viewed.revision);assertEquals(30.0,viewed.observation.yaw,0.0)
    }
    @Test fun resetsAndReturnPreserveOtherLessonsAndClues() {
        var s=enter(LessonId.MAPPING,"mapping.transfer");val mapping=s.lessons.getValue(LessonId.MAPPING)
        s=apply(s,LearningAction.OpenArchiveClue("mapping.annotation_01"),LearningAction.DiscoverClue("mapping.annotation_01",true),LearningAction.Enter(LessonId.PROJECTION,"projection.orientation"),LearningAction.SetParameters(Parameters(basis("XY"))),LearningAction.ResetExperiment,LearningAction.ReturnHub)
        assertNull(s.currentLesson);assertEquals(mapping,s.lessons.getValue(LessonId.MAPPING));assertTrue(s.clues.getValue("mapping.annotation_01"))
        s=reducer.reduce(s,LearningAction.Continue());assertEquals("projection.orientation",s.lessons.getValue(LessonId.PROJECTION).stepId)
    }
    @Test fun lockedQuestionAndUnavailableLessonRejectChanges() {
        val s=enter();assertEquals(s.lessons,reducer.reduce(s,LearningAction.SetParameters(Parameters(basis("XZ")))).lessons)
        assertNull(reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.DISTANCE,"distance.missing")).currentLesson)
    }
    @Test fun mappingUsesSameClassifierAndClearAllDiffersFromReset() {
        var s=enter(LessonId.MAPPING,"mapping.separate")
        s=apply(s,LearningAction.SetParameters(Parameters(amount=1.0)),LearningAction.SelectAnswer("feature"),LearningAction.Check);assertEquals(AssessmentResult.Correct,s.feedback)
        s=reducer.reduce(s,LearningAction.ClearAll);assertNull(s.lastLesson);assertTrue(s.clues.isEmpty());assertTrue(s.lessons.values.all { it.exercises.isEmpty() })
    }
}
