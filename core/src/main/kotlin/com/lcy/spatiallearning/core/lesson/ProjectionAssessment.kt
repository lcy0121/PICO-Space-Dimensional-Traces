package com.lcy.spatiallearning.core.lesson

import com.lcy.spatiallearning.core.math.*

enum class ProjectionTarget { MIN_RETAINED_RATIO, MAX_RECONSTRUCTION_FRACTION }
fun assessProjectionTarget(points: List<Vec3>,basis: PlaneBasis,target: ProjectionTarget,threshold: Double): AssessmentResult = try {
    if(!threshold.isFinite()) throw MathInputException(MathError.NON_FINITE_INPUT,"Target threshold must be finite")
    if(threshold !in 0.0..1.0) throw MathInputException(MathError.PARAMETER_OUT_OF_RANGE,"Target threshold must be in [0,1]")
    val result=project(points,basis)
    if(result.zeroVariance) AssessmentResult.NotApplicable else {
        val loss=result.reconstructionMse/result.totalVariance
        val gap=when(target) {
            ProjectionTarget.MIN_RETAINED_RATIO -> threshold-result.retainedRatio!!
            ProjectionTarget.MAX_RECONSTRUCTION_FRACTION -> loss-threshold
        }
        if(gap>1e-10) AssessmentResult.TryAgain(Feedback.VARIANCE_LOSS,gap)
        else {
            val optimum=fitPca(points).let { (it.eigenvalues[0]+it.eigenvalues[1])/result.totalVariance }
            val optimumGap=(optimum-result.retainedRatio!!).coerceAtLeast(0.0)
            val remaining=if(target==ProjectionTarget.MAX_RECONSTRUCTION_FRACTION) loss else optimumGap
            if(remaining<=1e-10) AssessmentResult.Correct else AssessmentResult.AcceptedApproximation(remaining)
        }
    }
} catch(e: MathInputException) { AssessmentResult.InvalidInput(e.code,e.message.orEmpty()) }

val AssessmentResult.isSuccessful: Boolean get() = this==AssessmentResult.Correct || this is AssessmentResult.AcceptedApproximation
