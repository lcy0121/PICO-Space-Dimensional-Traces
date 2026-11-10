package com.lcy.spatiallearning.core.lesson

import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test

class AssessmentTest {
    @Test fun equivalentOptimalPlanesAreCorrect() {
        assertEquals(AssessmentResult.Correct,assessProjection(boxPoints(),XY))
        assertEquals(AssessmentResult.Correct,assessProjection(boxPoints(),PlaneBasis(Vec3.Y,Vec3.X)))
        assertEquals(AssessmentResult.Correct,assessProjection(boxPoints(),XY,AssessmentTolerance(0.0)))
    }
    @Test fun objectiveToleranceIsSeparateFromCalculationTolerance() {
        val xz = PlaneBasis(Vec3.X,Vec3.Z) // keeps10 instead of13; loss=3/13
        val result = assessProjection(boxPoints(),xz) as AssessmentResult.TryAgain
        assertEquals(Feedback.VARIANCE_LOSS,result.feedback)
        near(3.0/13,result.normalizedGap!!)
        assertEquals(AssessmentResult.Correct,assessProjection(boxPoints(),xz,AssessmentTolerance(0.24)))
        assertTrue(assessProjection(boxPoints(1e-6),xz) is AssessmentResult.TryAgain)
    }
    @Test fun degenerateOptimalSubspacesAreNotWronglyRejected() {
        val line = listOf(Vec3.X,Vec3.X * -1.0)
        assertEquals(AssessmentResult.Correct,assessProjection(line,XY))
        assertEquals(AssessmentResult.Correct,assessProjection(line,PlaneBasis(Vec3.X,Vec3.Z)))
    }
    @Test fun zeroVarianceCannotAutomaticallyAwardSuccess() {
        assertEquals(AssessmentResult.NotApplicable,assessProjection(List(4) { Vec3.ZERO },XY))
    }
    @Test fun invalidAnswersProduceInvalidInputInsteadOfHintsOrSuccess() {
        for (result in listOf(
            assessProjection(emptyList(),XY),
            assessProjection(boxPoints(),PlaneBasis(Vec3.X,Vec3.X)),
            assessProjection(boxPoints(),XY,AssessmentTolerance(Double.NaN)),
            assessProjection(boxPoints(),XY,AssessmentTolerance(-0.1)),
            assessProjection(boxPoints(),XY,AssessmentTolerance(1.1)),
            assessMapping(Vec2(Double.NaN,0.0),1.0,2.0,true))) {
            assertTrue(result.toString(),result is AssessmentResult.InvalidInput)
        }
    }
    @Test fun anErasedSmallPcaVarianceCannotAwardSuccess() {
        val points = listOf(-1.0,1.0).flatMap { x -> listOf(-1.0,1.0).map { y -> Vec3(x*1e-160,y*1e150,0.0) } }
        val result = assessProjection(points,XY)
        assertTrue(result.toString(),result is AssessmentResult.InvalidInput)
        assertEquals(MathError.NUMERICAL_RANGE,(result as AssessmentResult.InvalidInput).code)
    }
    @Test fun mappingAssessmentUsesTheSameBoundaryConvention() {
        assertEquals(AssessmentResult.Correct,assessMapping(Vec2(2.0,0.0),0.5,2.0,true))
        assertEquals(AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH),assessMapping(Vec2(2.0,0.0),0.5,2.0,false))
        assertEquals(AssessmentResult.Correct,assessMapping(Vec2(1.0,0.0),0.0,1.0,false))
    }
}
