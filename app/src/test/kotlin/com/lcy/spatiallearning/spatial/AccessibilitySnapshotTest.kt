package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class AccessibilitySnapshotTest {
    private val catalog = catalog()
    private val reducer = LearningReducer(catalog)
    private val state = reducer.reduce(reducer.initial(), LearningAction.Enter(LessonId.PROJECTION, "projection.orientation"))
    private val step = reducer.step(state)!!
    private val key = InputContext(LessonId.PROJECTION, step.id, 1)
    private val frame = ExperimentPresenter.present(catalog, state)
    private val base = AccessibilitySnapshot(key, step, true, state.observation, step.initial, false, frame)

    @Test fun observationParametersAndPreviewAffectOnlyThePlane() {
        for (next in listOf(base.copy(observation = ObservationState(5.0, 0.0)),
                base.copy(parameters = step.initial.copy(amount = .5)), base.copy(preview = true))) {
            assertTrue(next.planeChanged(base))
            assertFalse(next.sampleChanged(base, 0))
        }
        assertFalse(base.planeChanged(base))
        assertTrue(base.planeChanged(null))
        assertTrue(base.sampleChanged(null, 7))
    }

    @Test fun selectionAndHiddenSlotsUpdateWithoutRepublishingOtherSamples() {
        val focused = base.copy(frame = ExperimentPresenter.present(catalog,
            reducer.reduce(state, LearningAction.InspectSample(1))))
        assertFalse(focused.planeChanged(base))
        assertEquals(listOf(0,1), frame.samples.indices.filter { focused.sampleChanged(base, it) })
        val smaller = base.copy(frame = frame.copy(samples = frame.samples.take(4)))
        assertTrue(smaller.sampleChanged(base, 7))
        assertTrue(base.sampleChanged(smaller, 7))
        assertFalse(smaller.sampleChanged(smaller, 7))
    }

    @Test fun generationAvailabilityAndStepTransitionsRefreshActionsWithoutGeometryChanges() {
        for (next in listOf(base.copy(context = key.copy(generation = 2)), base.copy(enabled = false),
                base.copy(context = null), base.copy(step = null))) {
            assertTrue(next.planeChanged(base))
            assertTrue(frame.samples.indices.all { next.sampleChanged(base, it) })
        }
    }
}
