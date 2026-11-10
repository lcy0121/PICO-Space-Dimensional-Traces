package com.lcy.spatiallearning.core.math

import kotlin.math.abs
import kotlin.math.max

data class PcaResult(
    val mean: Vec3,
    val covariance: Symmetric3,
    val eigenvalues: List<Double>,
    val eigenvectors: List<Vec3>,
    val principalPlane: PlaneBasis?,
    val zeroVariance: Boolean,
    val nonUniqueAxes: Boolean,
    val nonUniquePrincipalPlane: Boolean,
)
fun fitPca(points: List<Vec3>): PcaResult {
    val data = centeredData(points)
    if (data.zeroVariance) return PcaResult(data.mean,data.covariance,frozen(List(3) { 0.0 }),
        frozen(listOf(Vec3.X,Vec3.Y,Vec3.Z)),null,true,true,true)
    val c = data.covariance
    val rows = arrayOf(doubleArrayOf(c.xx,c.xy,c.xz),doubleArrayOf(c.xy,c.yy,c.yz),doubleArrayOf(c.xz,c.yz,c.zz))
    val scale = rows.maxOf { row -> row.maxOf(::abs) }
    val a = Array(3) { i -> DoubleArray(3) { j ->
        val normalized = rows[i][j]/scale
        if (rows[i][j] != 0.0 && normalized == 0.0)
            fail(MathError.NUMERICAL_RANGE,"Covariance scaling erases a nonzero entry")
        normalized
    } }
    val vectors = Array(3) { i -> DoubleArray(3) { j -> if (i == j) 1.0 else 0.0 } }
    // Largest-pivot symmetric Jacobi: scale the covariance first; rotate both matrix and eigenvector columns.
    var converged = false
    for (iteration in 0 until 64) {
        val (p,q) = listOf(0 to 1,0 to 2,1 to 2).maxBy { (i,j) -> abs(a[i][j]) }
        if (abs(a[p][q]) <= 1e-14) { converged = true; break }
        val off = a[p][q]
        val tau = (a[q][q]-a[p][p])/(2.0*off)
        val t = Math.copySign(1.0/(abs(tau)+Math.hypot(1.0,tau)),tau)
        val cosine = 1.0/Math.hypot(1.0,t)
        val sine = t*cosine
        a[p][p] -= t*off
        a[q][q] += t*off
        a[p][q] = 0.0; a[q][p] = 0.0
        for (k in 0..2) {
            if (k != p && k != q) {
                val kp = a[k][p]; val kq = a[k][q]
                a[k][p] = cosine*kp-sine*kq; a[p][k] = a[k][p]
                a[k][q] = sine*kp+cosine*kq; a[q][k] = a[k][q]
            }
            val vp = vectors[k][p]; val vq = vectors[k][q]
            vectors[k][p] = cosine*vp-sine*vq
            vectors[k][q] = sine*vp+cosine*vq
        }
    }
    if (!converged) fail(MathError.NO_CONVERGENCE,"Symmetric eigensolver did not converge")
    val order = (0..2).sortedByDescending { a[it][it] }
    val eigenvalues = order.map {
        if (a[it][it] < -1e-12) fail(MathError.NUMERICAL_RANGE,"Covariance has a negative eigenvalue beyond roundoff")
        finite(max(0.0,a[it][it])*scale)
    }
    val eigenvectors = order.map { unit(Vec3(vectors[0][it],vectors[1][it],vectors[2][it])) }
    val largest = eigenvalues[0]
    if (largest == 0.0) fail(MathError.NUMERICAL_RANGE,"Nonzero covariance collapsed in eigensolver")
    fun tied(i: Int, j: Int) = abs(eigenvalues[i]/largest-eigenvalues[j]/largest) <= 1e-8
    return PcaResult(data.mean,c,frozen(eigenvalues),frozen(eigenvectors),
        orthonormalBasis(PlaneBasis(eigenvectors[0],eigenvectors[1])),false,
        tied(0,1) || tied(1,2),tied(1,2))
}
/** Sine of the angle between plane normals, insensitive to sign and in-plane basis changes. */
fun subspaceDistance(a: PlaneBasis, b: PlaneBasis): Double {
    val aa = orthonormalBasis(a); val bb = orthonormalBasis(b)
    return aa.u.cross(aa.v).cross(bb.u.cross(bb.v)).norm().coerceIn(0.0,1.0)
}
