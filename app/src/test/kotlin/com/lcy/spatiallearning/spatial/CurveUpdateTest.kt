package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.KnnSettings
import com.lcy.spatiallearning.feature.distance.contour
import com.lcy.spatiallearning.feature.mapping.drawnRadius
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class CurveUpdateTest {
    private val reducer = LearningReducer(catalog())
    private fun frame(state: LearningState) = ExperimentPresenter.present(reducer.catalog, state)

    @Test fun mappingSeparatesFocusFromRadiusAndHandlesZeroAndClipping() {
        val entered = reducer.reduce(reducer.initial(), LearningAction.Enter(LessonId.MAPPING, "mapping.separate"))
        val start = reducer.reduce(entered, LearningAction.SetParameters(Parameters(amount=1.0, height=4.0)))
        fun radius(t: Double, h: Double) = frame(reducer.reduce(start,
            LearningAction.SetParameters(Parameters(amount=t, height=h)))).mapping!!.drawnRadius
        assertEquals(2.0, frame(reducer.reduce(start, LearningAction.InspectSample(3))).mapping!!.drawnRadius)
        assertEquals(radius(1.0, 4.0), radius(.5, 2.0))
        assertEquals(4.0, radius(.25, 4.0))
        assertEquals(0.0, radius(1.0, 0.0))
        assertNull(radius(.1, 4.0))
        assertNull(radius(0.0, 0.0))
        assertNull(radius(1.0, -1.0))
    }

    @Test fun distanceContourDependsOnRevealCenterRadiusAndHorizontalScale() {
        val blind = reducer.reduce(reducer.initial(), LearningAction.Enter(LessonId.DISTANCE))
        assertNull(frame(blind).distance!!.contour)
        val shown = frame(reducer.reduce(blind, LearningAction.Explain)).distance!!
        val curve = requireNotNull(shown.contour)
        assertEquals(curve, shown.copy(focus=2).contour)
        assertNotEquals(curve, shown.copy(query=shown.query.copy(y=-.85)).contour)
        assertNotEquals(curve, shown.copy(settings=KnnSettings(1,.5)).contour)
        val third = frame(reducer.reduce(blind, LearningAction.Enter(LessonId.DISTANCE,"distance.scale"))).distance!!
        assertNotEquals(curve, third.contour)
    }
}
