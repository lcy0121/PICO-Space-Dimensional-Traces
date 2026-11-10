package com.lcy.spatiallearning.core.math

import org.junit.Assert.*
import org.junit.Test
import kotlin.math.abs

internal val XY = PlaneBasis(Vec3.X, Vec3.Y)
internal fun boxPoints(scale: Double = 1.0, offset: Vec3 = Vec3(2.0, -1.0, 3.0)) =
    listOf(-1.0, 1.0).flatMap { s -> listOf(-1.0, 1.0).flatMap { t ->
        listOf(-1.0, 1.0).map { r -> offset + Vec3(3*s, 2*t, r) * scale }
    } }
internal fun near(expected: Double, actual: Double, absolute: Double = 1e-9) {
    assertTrue("expected=$expected actual=$actual", actual.isFinite() && abs(actual-expected) <= absolute + 1e-8*abs(expected))
}
internal fun near(expected: Vec3, actual: Vec3) {
    near(expected.x, actual.x); near(expected.y, actual.y); near(expected.z, actual.z)
}
internal fun error(code: MathError, action: () -> Unit) {
    try { action(); fail("Expected $code") } catch (e: MathInputException) { assertEquals(code, e.code) }
}

class ProjectionMathTest {
    @Test fun signedZerosAreTheSameConstantSample() {
        val result = project(listOf(Vec3(0.0,0.0,0.0),Vec3(-0.0,0.0,0.0)),XY)
        assertTrue(result.zeroVariance); assertNull(result.retainedRatio)
    }
    @Test fun translatedPlaneKeepsAllInformation() {
        val points = listOf(Vec3(4.0,-1.0,3.0),Vec3(0.0,-1.0,3.0),Vec3(2.0,0.0,3.0),Vec3(2.0,-2.0,3.0))
        val result = project(points, XY)
        near(Vec3(2.0,-1.0,3.0), result.mean)
        near(2.5, result.totalVariance); near(2.5, result.retainedVariance)
        near(0.0, result.reconstructionMse); near(1.0, result.retainedRatio!!)
        points.zip(result.reconstructed).forEach { (a,b) -> near(a,b) }
        assertEquals(listOf(Vec2(2.0,0.0),Vec2(-2.0,0.0),Vec2(0.0,1.0),Vec2(0.0,-1.0)), result.projected)
    }
    @Test fun coordinatePlanesMatchIndependentAnalyticValues() {
        val choices = listOf(Triple(XY,13.0,1.0),Triple(PlaneBasis(Vec3.X,Vec3.Z),10.0,4.0),Triple(PlaneBasis(Vec3.Y,Vec3.Z),5.0,9.0))
        for ((basis, kept, mse) in choices) {
            val result = project(boxPoints(), basis)
            near(14.0, result.totalVariance); near(kept, result.retainedVariance); near(mse, result.reconstructionMse)
            near(kept/14, result.retainedRatio!!)
            near(9.0,result.covariance.xx); near(4.0,result.covariance.yy); near(1.0,result.covariance.zz)
            near(0.0,result.covariance.xy); near(0.0,result.covariance.xz); near(0.0,result.covariance.yz)
        }
        assertEquals(4, project(boxPoints(), XY).projected.distinct().size)
    }
    @Test fun tiltedPlaneMatchesPerPointNormalReference() {
        val result = project(boxPoints(), PlaneBasis(Vec3.X, Vec3(0.0,0.8,-0.6)))
        near(298.0/25, result.retainedVariance); near(52.0/25, result.reconstructionMse)
        near(149.0/175, result.retainedRatio!!)
        near(Vec3(5.0,-0.2,2.4), result.reconstructed.last())
        near(Vec3(0.0,1.2,1.6), result.residuals.last())
        for ((point,residual) in boxPoints().zip(result.residuals)) {
            val q = point - Vec3(2.0,-1.0,3.0)
            val n = Vec3(0.0,0.6,0.8)
            near(n * n.dot(q), residual)
        }
    }
    @Test fun equivalentBasesPreserveReconstructionAndObjectives() {
        val reference = project(boxPoints(), XY)
        for (basis in listOf(PlaneBasis(Vec3.X,Vec3.Y * -1.0),PlaneBasis(Vec3.Y,Vec3.X),PlaneBasis(Vec3(0.6,0.8,0.0),Vec3(-0.8,0.6,0.0)))) {
            val result = project(boxPoints(), basis)
            near(reference.retainedVariance,result.retainedVariance); near(reference.reconstructionMse,result.reconstructionMse)
            reference.reconstructed.zip(result.reconstructed).forEach { (a,b) -> near(a,b) }
        }
    }
    @Test fun lengthAndSmallDriftAreCorrectedButObliqueBasisIsRejected() {
        val b = orthonormalBasis(PlaneBasis(Vec3(2.0,0.0,0.0),Vec3(1e-10,-3.0,0.0)))
        near(Vec3.X,b.u); near(Vec3.Y * -1.0,b.v)
        error(MathError.INVALID_BASIS) { project(boxPoints(),PlaneBasis(Vec3.X,Vec3(1.0,1.0,0.0))) }
        error(MathError.INVALID_BASIS) { project(boxPoints(),PlaneBasis(Vec3.X,Vec3.X)) }
        error(MathError.INVALID_BASIS) { project(boxPoints(),PlaneBasis(Vec3.ZERO,Vec3.Y)) }
    }
    @Test fun hugeAndSubnormalDirectionLengthsCanBeNormalized() {
        for (scale in listOf(Double.MAX_VALUE, Double.MIN_VALUE)) {
            val result = project(boxPoints(),PlaneBasis(Vec3(scale,0.0,0.0),Vec3(0.0,scale,0.0)))
            near(13.0,result.retainedVariance)
        }
    }
    @Test fun constantAndSingleSamplesHaveNoVarianceRatio() {
        for (n in listOf(1,4)) {
            val p = Vec3(Double.MAX_VALUE,-1.0,3.0)
            val result = project(List(n) { p },XY)
            assertTrue(result.zeroVariance); assertNull(result.retainedRatio)
            near(0.0,result.totalVariance); near(0.0,result.reconstructionMse)
            assertEquals(List(n) { p }, result.reconstructed)
        }
    }
    @Test fun translationAndSmallScaleKeepRatios() {
        val reference = project(boxPoints(),XY)
        val moved = project(boxPoints(offset=Vec3(-100.0,55.0,-9.0)),XY)
        near(reference.retainedVariance,moved.retainedVariance)
        val tiny = project(boxPoints(1e-6),XY)
        assertFalse(tiny.zeroVariance); near(14e-12,tiny.totalVariance,0.0)
        near(1e-12,tiny.reconstructionMse,0.0); near(13.0/14,tiny.retainedRatio!!)
    }
    @Test fun malformedInputsHaveDistinctErrors() {
        error(MathError.EMPTY_INPUT) { project(emptyList(),XY) }
        error(MathError.NON_FINITE_INPUT) { project(listOf(Vec3(Double.NaN,0.0,0.0)),XY) }
        error(MathError.NON_FINITE_INPUT) { project(boxPoints(),PlaneBasis(Vec3.X,Vec3(0.0,Double.POSITIVE_INFINITY,0.0))) }
    }
    @Test fun averagingMustNotEraseSubnormalResidualBeforeSquaring() {
        val points = listOf(Vec3(1e-160,0.0,0.0),Vec3(-1e-160,0.0,0.0),Vec3(1e-160,0.0,0.0),Vec3(-1e-160,0.0,0.0))
        error(MathError.NUMERICAL_RANGE) { project(points,PlaneBasis(Vec3(1.0,0.0,5e-164),Vec3.Y)) }
    }
    @Test fun nonzeroResidualAndRatioUnderflowAreNotReportedAsExactZero() {
        val tiny = listOf(Vec3(1e-160,0.0,0.0),Vec3(-1e-160,0.0,0.0))
        error(MathError.NUMERICAL_RANGE) { project(tiny,PlaneBasis(Vec3(1.0,0.0,1e-160),Vec3.Y)) }
        val mixed = listOf(-1.0,1.0).flatMap { x -> listOf(-1.0,1.0).map { y -> Vec3(x*1e-160,y*1e150,0.0) } }
        error(MathError.NUMERICAL_RANGE) { project(mixed,PlaneBasis(Vec3.X,Vec3.Z)) }
    }
    @Test fun unrepresentableVarianceIsAnErrorRatherThanFalseZero() {
        error(MathError.NUMERICAL_RANGE) { project(listOf(Vec3(1e-200,0.0,0.0),Vec3(-1e-200,0.0,0.0)),XY) }
        error(MathError.NUMERICAL_RANGE) { project(listOf(Vec3(1e200,0.0,0.0),Vec3(-1e200,0.0,0.0)),XY) }
    }
    @Test fun finiteAverageVarianceSurvivesOverflowOfIndividualSquares() {
        val result = project(listOf(Vec3(1e155,0.0,0.0)) + List(999) { Vec3.ZERO },XY)
        near(9.99e306,result.totalVariance,0.0); near(1.0,result.retainedRatio!!)
    }
}
