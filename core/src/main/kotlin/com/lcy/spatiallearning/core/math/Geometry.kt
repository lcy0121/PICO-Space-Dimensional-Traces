package com.lcy.spatiallearning.core.math

import kotlin.math.abs

/** Experiment coordinates only; these types have no world/camera or SDK dependency. */
data class Vec2(val x: Double, val y: Double)
data class Vec3(val x: Double, val y: Double, val z: Double) {
    operator fun plus(v: Vec3) = Vec3(x + v.x, y + v.y, z + v.z)
    operator fun minus(v: Vec3) = Vec3(x - v.x, y - v.y, z - v.z)
    operator fun times(s: Double) = Vec3(x * s, y * s, z * s)
    fun dot(v: Vec3) = x * v.x + y * v.y + z * v.z
    fun cross(v: Vec3) = Vec3(y*v.z-z*v.y, z*v.x-x*v.z, x*v.y-y*v.x)
    fun norm() = Math.hypot(Math.hypot(x, y), z)
    fun isFinite() = x.isFinite() && y.isFinite() && z.isFinite()
    companion object {
        val ZERO = Vec3(0.0, 0.0, 0.0)
        val X = Vec3(1.0, 0.0, 0.0)
        val Y = Vec3(0.0, 1.0, 0.0)
        val Z = Vec3(0.0, 0.0, 1.0)
    }
}
data class PlaneBasis(val u: Vec3, val v: Vec3)

enum class MathError { EMPTY_INPUT, NON_FINITE_INPUT, INVALID_BASIS, PARAMETER_OUT_OF_RANGE, NUMERICAL_RANGE, NO_CONVERGENCE }
class MathInputException(val code: MathError, message: String) : IllegalArgumentException(message)

/** Population covariance, symmetric by construction; no exposed mutable arrays. */
data class Symmetric3(val xx: Double, val xy: Double, val xz: Double, val yy: Double, val yz: Double, val zz: Double) {
    val trace get() = xx + yy + zz
    operator fun times(v: Vec3) = Vec3(xx*v.x+xy*v.y+xz*v.z, xy*v.x+yy*v.y+yz*v.z, xz*v.x+yz*v.y+zz*v.z)
}
internal fun fail(code: MathError, message: String): Nothing = throw MathInputException(code, message)
internal fun finite(value: Double): Double = if (value.isFinite()) value else fail(MathError.NUMERICAL_RANGE, "Arithmetic exceeds finite Double range")
internal fun requireFinite(v: Vec3) {
    if (!v.isFinite()) fail(MathError.NON_FINITE_INPUT, "Point or direction contains a non-finite coordinate")
}
internal fun unit(v: Vec3): Vec3 {
    requireFinite(v)
    val scale = maxOf(abs(v.x), abs(v.y), abs(v.z))
    if (scale == 0.0) fail(MathError.INVALID_BASIS, "Zero direction")
    val scaled = Vec3(v.x / scale, v.y / scale, v.z / scale)
    return scaled * (1.0 / scaled.norm())
}
/** Accept length changes and tiny drift only; never repair an intentionally oblique answer. */
fun orthonormalBasis(basis: PlaneBasis): PlaneBasis {
    val u = unit(basis.u)
    val v = unit(basis.v)
    val dot = u.dot(v)
    if (abs(dot) > 1e-8) fail(MathError.INVALID_BASIS, "Directions must be orthogonal within 1e-8")
    return PlaneBasis(u, unit(v - u * dot))
}

/** Defensive snapshot: factory outputs also reject Java List.set, not just Kotlin writes. */
internal fun <T> frozen(values: List<T>): List<T> = java.util.Collections.unmodifiableList(ArrayList(values))
