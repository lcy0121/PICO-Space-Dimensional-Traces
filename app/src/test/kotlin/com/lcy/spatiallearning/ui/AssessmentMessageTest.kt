package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.KnnSettings
import com.lcy.spatiallearning.spatial.ExperimentPresenter
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class AssessmentMessageTest {
    private val reducer = LearningReducer(catalog())

    private fun check(stepId: String, answer: String, vararg actions: LearningAction): Pair<Exercise, String?> {
        val lesson = LessonId.valueOf(stepId.substringBefore('.').uppercase())
        val entered = reducer.reduce(reducer.initial(), LearningAction.Enter(lesson, stepId))
        val state = (actions.toList() + LearningAction.SelectAnswer(answer) + LearningAction.Check)
            .fold(entered, reducer::reduce)
        val exercise = reducer.catalog.exercises.getValue(reducer.step(state)!!.exerciseId!!)
        return exercise to assessmentMessage(exercise, state, ExperimentPresenter.present(reducer.catalog, state))
    }

    @Test fun experimentDiagnosticsDoNotBlameTheSelectedReason() {
        for ((exercise, message) in listOf(
            check("projection.overlap", "lost", LearningAction.SelectSamples(listOf(0, 2))),
            check("projection.orientation", "variance"),
            check("projection.transfer", "xz"),
            check("mapping.separate", "move"),
            check("mapping.transfer", "feature"),
            check("distance.vote", "closest"),
            check("distance.scale", "metric")
        )) {
            assertFalse(message.isNullOrBlank())
            assertNotEquals(exercise.retry, message)
            assertNotEquals(exercise.success, message)
        }
    }

    @Test fun adjustedExperimentDistinguishesIncorrectAndCorrectReasons() {
        val lift = LearningAction.SetParameters(Parameters(amount = 1.0))
        val vote = LearningAction.SetParameters(Parameters(knn = KnnSettings(3, 1.0)))
        for ((exercise, message) in listOf(check("mapping.separate", "move", lift), check("distance.vote", "closest", vote),
            check("projection.overlap", "same", LearningAction.SelectSamples(listOf(0, 1))))) {
            assertEquals(exercise.retry, message)
        }
        for ((exercise, message) in listOf(check("mapping.separate", "feature", lift), check("distance.vote", "twoB", vote),
            check("projection.overlap", "lost", LearningAction.SelectSamples(listOf(0, 1))))) {
            assertEquals(exercise.success, message)
        }
    }
}
