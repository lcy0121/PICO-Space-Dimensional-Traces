package com.lcy.spatiallearning.core.math

import kotlin.math.sqrt

/** Equality locus t*(x*x+y*y)=height, including degenerate loci; not a trained classifier. */
sealed interface Boundary2D {
    data class Circle(val radius: Double) : Boundary2D
    data object WholePlane : Boundary2D
    data class None(val positiveEverywhere: Boolean) : Boundary2D
}
fun lift(points: List<Vec2>, amount: Double): List<Vec3> {
    validAmount(amount)
    return frozen(points.map { Vec3(it.x,it.y,mappedHeight(it,amount)) })
}
fun classify(point: Vec2, amount: Double, height: Double): Boolean {
    validAmount(amount); validHeight(height)
    return mappedHeight(point,amount) >= height
}
fun boundary(amount: Double, height: Double): Boundary2D {
    validAmount(amount); validHeight(height)
    if (amount == 0.0) return if (height == 0.0) Boundary2D.WholePlane else Boundary2D.None(height < 0.0)
    if (height < 0.0) return Boundary2D.None(true)
    val quotient = height/amount
    val radius = if (quotient.isFinite() && (quotient > 0.0 || height == 0.0)) sqrt(quotient)
        else sqrt(height)/sqrt(amount)
    return Boundary2D.Circle(finite(radius))
}

private fun validAmount(amount: Double) {
    if (!amount.isFinite()) fail(MathError.NON_FINITE_INPUT,"Mapping amount must be finite")
    if (amount !in 0.0..1.0) fail(MathError.PARAMETER_OUT_OF_RANGE,"Mapping amount must be in [0,1]")
}
private fun validHeight(height: Double) {
    if (!height.isFinite()) fail(MathError.NON_FINITE_INPUT,"Separation height must be finite")
}
private fun mappedHeight(point: Vec2, amount: Double): Double {
    requireFinite(Vec3(point.x,point.y,0.0))
    if (amount == 0.0 || (point.x == 0.0 && point.y == 0.0)) return 0.0
    val radiusSquared = point.x*point.x + point.y*point.y
    // Ordinary arithmetic preserves the stated >= convention on exactly representable boundaries.
    // Scale before squaring only when the intermediate radius would overflow.
    val value = if (radiusSquared.isFinite()) amount*radiusSquared else {
        val rootAmount = sqrt(amount)
        val radius = Math.hypot(point.x*rootAmount,point.y*rootAmount)
        radius*radius
    }
    if (finite(value) == 0.0) fail(MathError.NUMERICAL_RANGE,"Nonzero mapping height underflows Double")
    return value
}
