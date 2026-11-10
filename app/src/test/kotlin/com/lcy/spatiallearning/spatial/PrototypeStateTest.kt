package com.lcy.spatiallearning.spatial

import org.junit.Assert.*
import org.junit.Test

class PrototypeStateTest {
    @Test fun observationDoesNotChangeExperiment() {
        val start = PrototypeState(planeYaw = 30.0, planePitch = -20.0)
        val moved = start.observe(25.0, -15.0)
        assertEquals(25.0, moved.viewYaw, 0.0)
        assertEquals(start.planeYaw, moved.planeYaw, 0.0)
        assertEquals(start.planePitch, moved.planePitch, 0.0)
        assertEquals(start.pointCount, moved.pointCount)
    }
    @Test fun planeIsBoundedAndRejectsNonFiniteInput() {
        val moved = PrototypeState().adjustPlane(400.0, -300.0)
        assertEquals(90.0, moved.planeYaw, 0.0)
        assertEquals(-75.0, moved.planePitch, 0.0)
        assertEquals(moved, moved.adjustPlane(Double.NaN, 0.0))
        assertEquals(moved, moved.observe(0.0, Double.POSITIVE_INFINITY))
    }
    @Test fun independentResetsPreserveOtherControls() {
        val start = PrototypeState(pointCount = 128, planeYaw = 30.0, viewYaw = 25.0, reducedMotion = true)
        assertEquals(25.0, start.resetPlane().viewYaw, 0.0)
        assertEquals(0.0, start.resetPlane().planeYaw, 0.0)
        assertEquals(30.0, start.resetView().planeYaw, 0.0)
        assertEquals(0.0, start.resetView().viewYaw, 0.0)
        assertEquals(128, start.resetPlane().pointCount)
        assertTrue(start.resetView().reducedMotion)
    }
    @Test fun configurationRejectsUnsupportedPointCounts() {
        assertEquals(64, PrototypeState().withCount(64).pointCount)
        assertEquals(32, PrototypeState().withCount(33).pointCount)
    }
    @Test fun observationHasComfortBounds() {
        val state = PrototypeState().observe(1000.0, -1000.0)
        assertEquals(60.0, state.viewYaw, 0.0)
        assertEquals(-35.0, state.viewPitch, 0.0)
    }
}
