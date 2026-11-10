package com.lcy.spatiallearning.core.math

import org.junit.Assert.fail
import org.junit.Test

class ResultOwnershipTest {
    private fun <T> frozen(values: List<T>, replacement: T) {
        try {
            (values as MutableList<T>)[0] = replacement
            fail("Factory result can be mutated through Java/Kotlin mutable-list access")
        } catch (_: UnsupportedOperationException) { }
    }
    @Test fun pcaResultsCannotBeChangedAfterCalculation() {
        val result = fitPca(boxPoints())
        frozen(result.eigenvalues,-999.0)
        frozen(result.eigenvectors,Vec3.ZERO)
        frozen(fitPca(listOf(Vec3.ZERO)).eigenvalues,-999.0)
    }
    @Test fun projectionAndMappingResultsOwnTheirOutputLists() {
        val result = project(boxPoints(),XY)
        frozen(result.projected,Vec2(999.0,999.0))
        frozen(result.reconstructed,Vec3.ZERO)
        frozen(result.residuals,Vec3.ZERO)
        frozen(lift(listOf(Vec2(1.0,1.0)),1.0),Vec3.ZERO)
    }
}
