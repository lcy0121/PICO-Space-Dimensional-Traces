package com.lcy.spatiallearning.core.lesson

import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test
import kotlin.math.*

class ProjectionAssessmentTest {
    private val box=listOf(-1.0,1.0).flatMap { s->listOf(-1.0,1.0).flatMap { t->listOf(-1.0,1.0).map { r->Vec3(2+3*s,-1+2*t,3+r) } } }
    private val xy=PlaneBasis(Vec3.X,Vec3.Y)
    private val xz=PlaneBasis(Vec3.X,Vec3.Z)
    private val transfer=listOf(Vec3(3.0,2.0,-1.0),Vec3(-1.0,2.0,-1.0),Vec3(1.0,2.0,0.0),Vec3(1.0,2.0,-2.0))
    @Test fun analyticOptimumIsCorrectAndNearOptimumWithinTheLessonGoalIsAccepted() {
        assertEquals(AssessmentResult.Correct,assessProjectionTarget(box,xy,ProjectionTarget.MIN_RETAINED_RATIO,.92))
        val a=Math.toRadians(5.0);val near=PlaneBasis(Vec3(cos(a),0.0,-sin(a)),Vec3.Y)
        assertTrue(assessProjectionTarget(box,near,ProjectionTarget.MIN_RETAINED_RATIO,.92) is AssessmentResult.AcceptedApproximation)
    }
    @Test fun planeBelowTheTargetReportsTheActualShortfall() {
        val result=assessProjectionTarget(box,xz,ProjectionTarget.MIN_RETAINED_RATIO,.92) as AssessmentResult.TryAgain
        assertEquals(.92-10.0/14,result.normalizedGap!!,1e-10)
    }
    @Test fun transferUsesItsOwnVarianceAndAllowsSmallRealResiduals() {
        assertEquals(AssessmentResult.Correct,assessProjectionTarget(transfer,xz,ProjectionTarget.MAX_RECONSTRUCTION_FRACTION,.01))
        val near=PlaneBasis(Vec3.X,Vec3(0.0,-.1,sqrt(.99)))
        assertTrue(assessProjectionTarget(transfer,near,ProjectionTarget.MAX_RECONSTRUCTION_FRACTION,.01) is AssessmentResult.AcceptedApproximation)
        val bad=assessProjectionTarget(transfer,xy,ProjectionTarget.MAX_RECONSTRUCTION_FRACTION,.01) as AssessmentResult.TryAgain
        assertEquals(.19,bad.normalizedGap!!,1e-10)
    }
    @Test fun equivalentBasesAndNormalSignsCannotInvalidateTheSamePlane() {
        for(b in listOf(xy,PlaneBasis(Vec3.Y,Vec3.X),PlaneBasis(Vec3(.6,.8,0.0),Vec3(-.8,.6,0.0))))
            assertEquals(AssessmentResult.Correct,assessProjectionTarget(box,b,ProjectionTarget.MIN_RETAINED_RATIO,.92))
    }
    @Test fun zeroVarianceIsNotAnAutomaticSuccess() {
        assertEquals(AssessmentResult.NotApplicable,assessProjectionTarget(List(4) { Vec3.ZERO },xy,ProjectionTarget.MIN_RETAINED_RATIO,.92))
    }
    @Test fun invalidThresholdAndDataAreExplicitErrors() {
        for(t in listOf(Double.NaN,-.1,1.1))
            assertTrue(assessProjectionTarget(box,xy,ProjectionTarget.MIN_RETAINED_RATIO,t) is AssessmentResult.InvalidInput)
        assertTrue(assessProjectionTarget(emptyList(),xy,ProjectionTarget.MIN_RETAINED_RATIO,.92) is AssessmentResult.InvalidInput)
    }
}
