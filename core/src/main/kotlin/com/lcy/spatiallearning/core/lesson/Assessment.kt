package com.lcy.spatiallearning.core.lesson

import com.lcy.spatiallearning.core.math.*

/** User operation tolerance, independent of numerical/basis roundoff tolerances. */
data class AssessmentTolerance(val maxVarianceLossFraction: Double = 0.02)
enum class Feedback { VARIANCE_LOSS, PREDICTION_MISMATCH }
sealed interface AssessmentResult {
    data object Correct : AssessmentResult
    data class AcceptedApproximation(val normalizedGap: Double) : AssessmentResult
    data class TryAgain(val feedback: Feedback, val normalizedGap: Double? = null) : AssessmentResult
    data class InvalidInput(val code: MathError, val detail: String) : AssessmentResult
    data object NotApplicable : AssessmentResult
}
fun assessProjection(points: List<Vec3>, basis: PlaneBasis, tolerance: AssessmentTolerance = AssessmentTolerance()): AssessmentResult = guarded {
    val allowedLoss = tolerance.maxVarianceLossFraction
    if (!allowedLoss.isFinite()) throw MathInputException(MathError.NON_FINITE_INPUT,"Assessment tolerance must be finite")
    if (allowedLoss !in 0.0..1.0) throw MathInputException(MathError.PARAMETER_OUT_OF_RANGE,"Variance loss tolerance must be in [0,1]")
    val projection = project(points,basis)
    val pca = fitPca(points)
    if (pca.zeroVariance) return@guarded AssessmentResult.NotApplicable
    val optimum = finite(pca.eigenvalues[0]+pca.eigenvalues[1])
    val loss = (1.0-projection.retainedVariance/optimum).coerceAtLeast(0.0)
    // A relative numerical allowance is independent of the user's permissible angular/objective error.
    if (loss <= allowedLoss + 1e-10) AssessmentResult.Correct
    else AssessmentResult.TryAgain(Feedback.VARIANCE_LOSS,loss)
}
fun assessMapping(point: Vec2, amount: Double, height: Double, predictedPositive: Boolean): AssessmentResult = guarded {
    if (classify(point,amount,height) == predictedPositive) AssessmentResult.Correct
    else AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH)
}
private inline fun guarded(block: () -> AssessmentResult): AssessmentResult =
    try { block() } catch (e: MathInputException) { AssessmentResult.InvalidInput(e.code,e.message.orEmpty()) }
