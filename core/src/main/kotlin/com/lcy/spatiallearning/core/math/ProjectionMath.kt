package com.lcy.spatiallearning.core.math

import kotlin.math.sqrt

data class ProjectionResult(
    val mean: Vec3,
    val basis: PlaneBasis,
    val projected: List<Vec2>,
    val reconstructed: List<Vec3>,
    val residuals: List<Vec3>,
    val covariance: Symmetric3,
    val totalVariance: Double,
    val retainedVariance: Double,
    val reconstructionMse: Double,
    val retainedRatio: Double?,
    val zeroVariance: Boolean,
)
fun project(points: List<Vec3>, basis: PlaneBasis): ProjectionResult {
    val actualBasis = orthonormalBasis(basis)
    val data = centeredData(points)
    val projected = data.centered.map { Vec2(finite(actualBasis.u.dot(it)), finite(actualBasis.v.dot(it))) }
    val deltas = projected.map { actualBasis.u * it.x + actualBasis.v * it.y }
    val reconstructed = deltas.map { (data.mean + it).also { v ->
        if (!v.isFinite()) fail(MathError.NUMERICAL_RANGE, "Reconstruction is outside Double range")
    } }
    // Use centered residuals directly, not totalVariance-retainedVariance or rounded world positions.
    val residuals = data.centered.zip(deltas) { q, delta -> q - delta }
    val kept = meanSquaredNorm(projected.map { Vec3(it.x,it.y,0.0) })
    val mse = meanSquaredNorm(residuals)
    val ratio = if (data.zeroVariance) null else finite(kept / data.covariance.trace).also {
        if ((kept > 0.0 && it == 0.0) || it > 1.0 + 1e-8 || it < 0.0) fail(MathError.NUMERICAL_RANGE, "Invalid retained variance ratio")
    }.coerceIn(0.0,1.0)
    return ProjectionResult(data.mean,actualBasis,frozen(projected),frozen(reconstructed),frozen(residuals),data.covariance,
        data.covariance.trace,kept,mse,ratio,data.zeroVariance)
}

internal data class CenteredData(val mean: Vec3, val centered: List<Vec3>, val covariance: Symmetric3, val zeroVariance: Boolean)

/** Compensated accumulation; division precedes products so an average may fit even when x*x does not. */
internal class Sum {
    private var sum = 0.0
    private var correction = 0.0
    fun add(value: Double) {
        val adjusted = finite(value) - correction
        val next = finite(sum + adjusted)
        correction = (next - sum) - adjusted
        sum = next
    }
    val value get() = sum
}

internal fun centeredData(points: List<Vec3>): CenteredData {
    if (points.isEmpty()) fail(MathError.EMPTY_INPUT, "At least one sample is required")
    points.forEach(::requireFinite)
    val first = points.first()
    fun coordinateMean(select: (Vec3) -> Double): Double {
        val anchor = select(first)
        val sum = Sum()
        points.forEach { sum.add(finite(select(it) - anchor) / points.size) }
        return finite(anchor + sum.value)
    }
    val mean = Vec3(coordinateMean { it.x },coordinateMean { it.y },coordinateMean { it.z })
    val centered = points.map { it - mean }
    val zeroVariance = points.all { it.x == first.x && it.y == first.y && it.z == first.z }
    val divisor = sqrt(points.size.toDouble())
    val sums = List(6) { Sum() }
    for (q in centered) {
        if (!q.isFinite()) fail(MathError.NUMERICAL_RANGE, "Centering is outside Double range")
        val x = q.x/divisor; val y = q.y/divisor; val z = q.z/divisor
        for ((raw, scaled) in listOf(q.x to x,q.y to y,q.z to z)) {
            if (raw != 0.0 && (scaled == 0.0 || scaled*scaled == 0.0))
                fail(MathError.NUMERICAL_RANGE, "Nonzero sample variance underflows Double")
        }
        listOf(x*x,x*y,x*z,y*y,y*z,z*z).forEachIndexed { i, value -> sums[i].add(value) }
    }
    val c = Symmetric3(sums[0].value,sums[1].value,sums[2].value,sums[3].value,sums[4].value,sums[5].value)
    finite(c.trace)
    if (!zeroVariance && c.trace == 0.0) fail(MathError.NUMERICAL_RANGE, "Nonconstant samples collapsed to zero variance")
    return CenteredData(mean,centered,c,zeroVariance)
}

internal fun meanSquaredNorm(values: List<Vec3>): Double {
    val divisor = sqrt(values.size.toDouble())
    val sum = Sum()
    values.forEach { v ->
        val norm = Math.hypot(Math.hypot(v.x/divisor,v.y/divisor),v.z/divisor)
        if (norm == 0.0 && (v.x != 0.0 || v.y != 0.0 || v.z != 0.0))
            fail(MathError.NUMERICAL_RANGE,"Averaging erases a nonzero residual")
        val squared = finite(norm*norm)
        if (norm > 0.0 && squared == 0.0) fail(MathError.NUMERICAL_RANGE,"Nonzero squared norm underflows Double")
        sum.add(squared)
    }
    return sum.value
}
