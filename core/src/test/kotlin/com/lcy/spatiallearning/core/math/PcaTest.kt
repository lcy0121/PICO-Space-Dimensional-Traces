package com.lcy.spatiallearning.core.math

import org.junit.Assert.*
import org.junit.Test
import kotlin.math.abs

class PcaTest {
    @Test fun isotropicDataHasNoPreferredPlaneButRankTwoDataDoes() {
        val isotropic = fitPca(boxPoints().map { Vec3(it.x/3.0,it.y/2.0,it.z) })
        assertTrue(isotropic.nonUniquePrincipalPlane)
        val rankTwo = fitPca(boxPoints().map { Vec3(it.x,it.y,0.0) })
        assertFalse(rankTwo.nonUniquePrincipalPlane)
        near(0.0,project(boxPoints().map { Vec3(it.x,it.y,0.0) },rankTwo.principalPlane!!).reconstructionMse)
    }
    @Test fun analyticSpectrumAndBestProjection() {
        val result = fitPca(boxPoints())
        near(Vec3(2.0,-1.0,3.0),result.mean)
        listOf(9.0,4.0,1.0).zip(result.eigenvalues).forEach { (a,b) -> near(a,b) }
        val projection = project(boxPoints(),result.principalPlane!!)
        near(13.0,projection.retainedVariance); near(1.0,projection.reconstructionMse)
        near(13.0/14,projection.retainedRatio!!)
        assertFalse(result.zeroVariance); assertFalse(result.nonUniquePrincipalPlane)
        near(0.0,subspaceDistance(XY,result.principalPlane))
    }
    @Test fun repeatedTopEigenvaluesDoNotMakeThePlaneAmbiguous() {
        val points = boxPoints().map { Vec3(it.x*2.0/3,it.y,it.z) }
        val result = fitPca(points)
        assertTrue(result.nonUniqueAxes); assertFalse(result.nonUniquePrincipalPlane)
        near(0.0,subspaceDistance(XY,result.principalPlane!!))
    }
    @Test fun cutoffTieAndRankOneHaveNoUniquePlane() {
        for (points in listOf(boxPoints().map { Vec3(it.x,it.y,it.z*2) },listOf(Vec3.X,Vec3.X * -1.0))) {
            val result = fitPca(points)
            assertTrue(result.nonUniquePrincipalPlane)
            assertNotNull(result.principalPlane) // representative optimum, explicitly marked nonunique
            val projection = project(points,result.principalPlane!!)
            near(result.eigenvalues[0]+result.eigenvalues[1],projection.retainedVariance)
        }
    }
    @Test fun zeroVarianceHasNoMeaningfulPrincipalPlane() {
        val result = fitPca(List(4) { Vec3(2.0,-1.0,3.0) })
        assertTrue(result.zeroVariance); assertTrue(result.nonUniquePrincipalPlane)
        assertNull(result.principalPlane); assertEquals(listOf(0.0,0.0,0.0),result.eigenvalues)
    }
    @Test fun translationAndScalePreservePrincipalSubspace() {
        val a = fitPca(boxPoints())
        val b = fitPca(boxPoints(1e-6,Vec3(77.0,-19.0,40.0)))
        near(0.0,subspaceDistance(a.principalPlane!!,b.principalPlane!!))
        near(9e-12,b.eigenvalues[0],0.0)
        assertFalse(b.zeroVariance); assertFalse(b.nonUniquePrincipalPlane)
    }
    @Test fun subspacesTreatNormalSignAndRotatedBasisAsEquivalent() {
        near(0.0,subspaceDistance(XY,PlaneBasis(Vec3.Y,Vec3.X)))
        near(0.0,subspaceDistance(XY,PlaneBasis(Vec3(0.6,0.8,0.0),Vec3(-0.8,0.6,0.0))))
        near(1.0,subspaceDistance(XY,PlaneBasis(Vec3.X,Vec3.Z)))
    }
    @Test fun independentNumpyFixturesMatchEigenpairsAndSubspace() {
        val lines = javaClass.getResourceAsStream("/pca-reference.tsv")!!.bufferedReader().use { it.readLines() }
        var cases = 0
        for (line in lines.filterNot { it.startsWith("#") || it.isBlank() }) {
            val fields = line.split('|')
            fun values(s: String) = s.split(',').map(String::toDouble)
            val points = fields[1].split(';').map { values(it).let { v -> Vec3(v[0],v[1],v[2]) } }
            val expectedCov = values(fields[2]); val expectedEig = values(fields[3]); val expectedProjector = values(fields[4])
            val result = fitPca(points)
            val c = result.covariance
            val scale = expectedEig[0]
            listOf(c.xx,c.xy,c.xz,c.yy,c.yz,c.zz).zip(expectedCov).forEach { (a,b) -> assertTrue(fields[0],abs(a-b) <= scale*1e-8) }
            result.eigenvalues.zip(expectedEig).forEach { (a,b) -> assertTrue(fields[0],abs(a-b) <= scale*1e-8) }
            for (i in 0..2) {
                val v = result.eigenvectors[i]
                near(1.0,v.norm())
                assertTrue("${fields[0]} residual",(c*v-v*result.eigenvalues[i]).norm() <= scale*1e-8)
                for (j in 0 until i) near(0.0,v.dot(result.eigenvectors[j]))
            }
            val p = result.principalPlane!!
            for ((column, axis) in listOf(Vec3.X,Vec3.Y,Vec3.Z).withIndex()) {
                val projectedAxis = p.u*p.u.dot(axis)+p.v*p.v.dot(axis)
                near(Vec3(expectedProjector[column],expectedProjector[3+column],expectedProjector[6+column]),projectedAxis)
            }
            val projection = project(points,p)
            assertTrue(abs(projection.retainedVariance-expectedEig[0]-expectedEig[1]) <= scale*1e-8)
            assertTrue(abs(projection.reconstructionMse-expectedEig[2]) <= scale*1e-8)
            cases++
        }
        assertEquals(36,cases)
    }
    @Test fun scalingMustNotSilentlyEraseRepresentableSmallVariance() {
        val points = listOf(-1.0,1.0).flatMap { x -> listOf(-1.0,1.0).map { y -> Vec3(x*1e-160,y*1e150,0.0) } }
        error(MathError.NUMERICAL_RANGE) { fitPca(points) }
    }
    @Test fun invalidDataCannotReachAnEigenvalueSolver() {
        error(MathError.EMPTY_INPUT) { fitPca(emptyList()) }
        error(MathError.NON_FINITE_INPUT) { fitPca(listOf(Vec3(0.0,Double.NEGATIVE_INFINITY,1.0))) }
        error(MathError.NUMERICAL_RANGE) { fitPca(listOf(Vec3(1e200,0.0,0.0),Vec3.ZERO)) }
    }
}
