package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class ExperimentFramesTest {
    private val catalog = catalog()
    private val reducer = LearningReducer(catalog)
    private val frames = ExperimentFrames(catalog)

    private fun compareWithFreshCalculation(state: LearningState) {
        val expected = ExperimentPresenter.present(catalog,state)
        val actual = frames.forState(state)
        // KnnResult owns frozen lists and uses reference identity. Compare its inputs by value.
        val distance = expected.distance
        if (distance == null) assertEquals(expected,actual) else {
            val result = requireNotNull(actual.distance).result
            assertEquals(distance.result.ranking,result.ranking)
            assertEquals(distance.result.k,result.k)
            assertEquals(expected.copy(distance=distance.copy(result=result)),actual)
        }
    }

    @Test fun sharedFramesKeepCameraAndMusicOutOfAllThreeCalculations() {
        for (id in LessonId.entries) {
            val state = reducer.reduce(reducer.initial(), LearningAction.Enter(id))
            val first = frames.forState(state)
            assertSame(first, frames.forState(state.copy(settings=Settings(musicEnabled=false))))
            val moved = reducer.reduce(state, LearningAction.Observe(25.0, -10.0))
            val observed = frames.forState(moved)
            assertSame(first.samples, observed.samples)
            compareWithFreshCalculation(moved)
            val next = reducer.reduce(moved, LearningAction.InspectSample(1))
            compareWithFreshCalculation(next)
            assertNotSame(first.samples, frames.forState(next).samples)
        }
    }

    @Test fun hiddenAnswersNeverLeakBackIntoTheNextKnnAttempt() {
        val blind = reducer.reduce(reducer.initial(), LearningAction.Enter(LessonId.DISTANCE))
        val explained = reducer.reduce(blind, LearningAction.Explain)
        val retry = reducer.reduce(explained, LearningAction.Retry)
        assertFalse(frames.forState(blind).distance!!.revealed)
        assertTrue(frames.forState(explained).distance!!.revealed)
        assertFalse(frames.forState(retry).distance!!.revealed)
        compareWithFreshCalculation(retry)
    }
}
