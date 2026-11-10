package com.lcy.spatiallearning.core.math

import org.junit.Assert.*
import org.junit.Test

class FeatureMappingTest {
    @Test fun mappingIsContinuousAndKeepsOriginalCoordinates() {
        val points = listOf(Vec2(3.0,4.0),Vec2(-1.0,2.0))
        for (amount in listOf(0.0,0.25,0.5,1.0)) {
            val output = lift(points,amount)
            near(Vec3(3.0,4.0,25*amount),output[0]); near(Vec3(-1.0,2.0,5*amount),output[1])
        }
        assertEquals(emptyList<Vec3>(),lift(emptyList(),0.5))
    }
    @Test fun boundaryPointsArePositiveWithoutAnOperationEpsilon() {
        assertTrue(classify(Vec2(2.0,0.0),0.5,2.0))
        assertFalse(classify(Vec2(2.0-1e-9,0.0),0.5,2.0))
        assertTrue(classify(Vec2(2.0+1e-9,0.0),0.5,2.0))
        assertEquals(Boundary2D.Circle(2.0),boundary(0.5,2.0))
    }
    @Test fun degenerateLevelSetsHaveExplicitMeaning() {
        assertEquals(Boundary2D.WholePlane,boundary(0.0,0.0))
        assertEquals(Boundary2D.None(false),boundary(0.0,1.0))
        assertEquals(Boundary2D.None(true),boundary(0.0,-1.0))
        assertEquals(Boundary2D.None(true),boundary(0.7,-1.0))
        assertEquals(Boundary2D.Circle(0.0),boundary(1.0,0.0))
        assertTrue(classify(Vec2(8.0,9.0),0.0,0.0)); assertFalse(classify(Vec2(8.0,9.0),0.0,1.0))
    }
    @Test fun allOriginalSpaceDecisionsMatchLiftedSpaceExactly() {
        for (x in -8..8) for (y in -8..8) for (amount in listOf(0.0,0.25,0.5,1.0)) for (height in listOf(-1.0,0.0,1.0,4.0,16.0)) {
            val point = Vec2(x/2.0,y/2.0)
            val expected = amount*(point.x*point.x+point.y*point.y) >= height
            assertEquals(expected,classify(point,amount,height))
            assertEquals(expected,lift(listOf(point),amount).single().z >= height)
        }
    }
    @Test fun concentricCirclesSeparateAfterFullMapping() {
        for ((point, expected) in listOf(Vec2(1.0,0.0) to false,Vec2(0.0,-1.0) to false,Vec2(3.0,0.0) to true,Vec2(0.0,3.0) to true))
            assertEquals(expected,classify(point,1.0,4.0))
    }
    @Test fun invalidParametersAndNonFiniteCoordinatesAreRejected() {
        for (amount in listOf(-0.01,1.01)) error(MathError.PARAMETER_OUT_OF_RANGE) { lift(emptyList(),amount) }
        error(MathError.NON_FINITE_INPUT) { boundary(Double.NaN,1.0) }
        error(MathError.NON_FINITE_INPUT) { classify(Vec2(0.0,0.0),0.5,Double.POSITIVE_INFINITY) }
        error(MathError.NON_FINITE_INPUT) { lift(listOf(Vec2(Double.NaN,0.0)),0.0) }
    }
    @Test fun scaledArithmeticAvoidsUnnecessaryIntermediateOverflow() {
        val mapped = lift(listOf(Vec2(1e160,0.0)),1e-20).single()
        near(1e300,mapped.z,0.0)
        near(1e160,(boundary(1e-20,1e300) as Boundary2D.Circle).radius,0.0)
        assertEquals(Vec3(Double.MAX_VALUE,0.0,0.0),lift(listOf(Vec2(Double.MAX_VALUE,0.0)),0.0).single())
    }
    @Test fun unrepresentableMappingAndRadiusAreRangeErrors() {
        error(MathError.NUMERICAL_RANGE) { lift(listOf(Vec2(1e200,0.0)),1.0) }
        error(MathError.NUMERICAL_RANGE) { lift(listOf(Vec2(1e-200,0.0)),1.0) }
        error(MathError.NUMERICAL_RANGE) { boundary(Double.MIN_VALUE,Double.MAX_VALUE) }
    }
}
