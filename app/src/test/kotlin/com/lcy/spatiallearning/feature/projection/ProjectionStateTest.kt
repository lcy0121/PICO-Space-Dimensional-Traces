package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.AssessmentResult
import com.lcy.spatiallearning.data.SavedProgress
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class ProjectionStateTest {
    @Test fun selectingAPairUpdatesInspectionAndAnExplicitInspectorCanLookAtAnotherPoint() {
        var s=enter("projection.overlap");s=r.reduce(s,LearningAction.SelectSamples(listOf(4,5)))
        assertEquals(5,s.projection.sample)
        s=r.reduce(s,LearningAction.InspectSample(2))
        val f=com.lcy.spatiallearning.spatial.ExperimentPresenter.present(r.catalog,s).projection!!
        assertEquals(listOf(2),f.focusedSamples)
        assertEquals(listOf(4,5),s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.overlap_pair").selectedSamples)
    }
    @Test fun reconstructionInspectorCanFocusAnyPointWithoutRemainingOnTheInitialPair() {
        val s=r.reduce(enter("projection.reconstruction"),LearningAction.InspectSample(4))
        val f=com.lcy.spatiallearning.spatial.ExperimentPresenter.present(r.catalog,s).projection!!
        assertEquals(listOf(4),f.focusedSamples)
    }
    @Test fun viewingTheAlgorithmReferenceIsRecordedAsHelpBeforeAnyLaterCorrectAnswer() {
        var s=r.reduce(enter(),LearningAction.PreviewPca(true))
        assertTrue(s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.retain_variance").explanationViewed)
        s=r.reduce(s,LearningAction.PreviewPca(false))
        s=r.reduce(s,LearningAction.SetParameters(Parameters(basis("XY"))))
        s=r.reduce(s,LearningAction.SelectAnswer("variance"));s=r.reduce(s,LearningAction.Check)
        val e=s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.retain_variance")
        assertTrue(e.solved);assertFalse(e.independentCorrect);assertTrue(e.afterExplanationCorrect)
    }
    @Test fun acceptedApproximationRecordsSuccessAndPreservesHintProvenance() {
        var s=r.reduce(enter(),LearningAction.SelectAnswer("variance"))
        val a=Math.toRadians(5.0)
        s=r.reduce(s,LearningAction.SetParameters(Parameters(com.lcy.spatiallearning.core.math.PlaneBasis(
            com.lcy.spatiallearning.core.math.Vec3(kotlin.math.cos(a),0.0,-kotlin.math.sin(a)),com.lcy.spatiallearning.core.math.Vec3.Y))))
        s=r.reduce(s,LearningAction.Hint);s=r.reduce(s,LearningAction.Check)
        assertTrue(s.feedback is AssessmentResult.AcceptedApproximation)
        val e=s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.retain_variance")
        assertTrue(e.solved);assertFalse(e.independentCorrect);assertEquals(1,e.hintsUsed)
    }
    private val r=LearningReducer(catalog())
    private fun enter(step: String="projection.orientation")=r.reduce(r.initial(),LearningAction.Enter(LessonId.PROJECTION,step))
    @Test fun inspectingASampleIsTransientAndNeverRewritesTheMathOrSaveRevision() {
        val s=enter();val next=r.reduce(s,LearningAction.InspectSample(5))
        assertEquals(5,next.projection.sample);assertEquals(s.lessons,next.lessons);assertEquals(s.revision,next.revision)
        assertEquals(ProjectionInspection(),SavedProgress.from(next).state.projection)
    }
    @Test fun invalidSampleDoesNotChangeFocusOrMathematicalParameters() {
        val s=enter();val next=r.reduce(s,LearningAction.InspectSample(99))
        assertEquals(s.projection,next.projection);assertEquals(s.lessons,next.lessons)
        assertTrue(next.feedback is AssessmentResult.InvalidInput)
    }
    @Test fun pcaPreviewAndReturnKeepTheManualPlaneAndAcknowledgedProgressUntouched() {
        val s=enter();val preview=r.reduce(s,LearningAction.PreviewPca(true))
        assertTrue(preview.projection.previewPca)
        assertEquals(s.lessons.getValue(LessonId.PROJECTION).parameters,preview.lessons.getValue(LessonId.PROJECTION).parameters)
        assertTrue(preview.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.retain_variance").explanationViewed)
        val manual=r.reduce(preview,LearningAction.PreviewPca(false));assertFalse(manual.projection.previewPca)
        assertEquals(preview.lessons,manual.lessons);assertEquals(preview.revision,manual.revision)
    }
    @Test fun checkingTheReferenceCannotEarnAnAttemptOrSuccessForTheManualPlane() {
        val s=r.reduce(enter(),LearningAction.SelectAnswer("variance"))
        val preview=r.reduce(s,LearningAction.PreviewPca(true));val check=r.reduce(preview,LearningAction.Check)
        assertEquals(preview.lessons,check.lessons);assertEquals(preview.revision,check.revision)
        assertTrue(check.feedback is AssessmentResult.InvalidInput)
    }
    @Test fun manualAdjustmentDismissesReferenceAndKeepsSampleFocus() {
        var s=r.reduce(enter(),LearningAction.InspectSample(4));s=r.reduce(s,LearningAction.PreviewPca(true))
        s=r.reduce(s,LearningAction.SetParameters(Parameters(basis("XY"))))
        assertFalse(s.projection.previewPca);assertEquals(4,s.projection.sample)
        assertEquals(basis("XY"),s.lessons.getValue(LessonId.PROJECTION).parameters.basis)
    }
    @Test fun navigationResetAndContinueNeverLeakPreviewOrOutOfRangeFocus() {
        for(action in listOf(LearningAction.Enter(LessonId.PROJECTION,"projection.transfer"),LearningAction.ReturnHub,LearningAction.ResetExperiment,LearningAction.Continue())) {
            var s=r.reduce(enter(),LearningAction.InspectSample(7));s=r.reduce(s,LearningAction.PreviewPca(true))
            s=r.reduce(s,action);assertEquals(ProjectionInspection(),s.projection)
        }
    }
    @Test fun zeroVarianceHasNoInventedPcaPlane() {
        val s=enter("projection.optional_zero");assertFalse(r.reduce(s,LearningAction.PreviewPca(true)).projection.previewPca)
    }
}
