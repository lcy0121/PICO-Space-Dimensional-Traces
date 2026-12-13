package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.ContentCatalog
import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.state.*

/**
 * One immutable calculation shared by the Stage, controls and data windows.
 * Camera motion only changes the parent transform. Never retain a history of drag frames.
 */
class ExperimentFrames(private val catalog: ContentCatalog) {
    private val math = ExperimentMath()
    private var inputs: ExperimentInputs? = null
    private var frame: ExperimentFrame? = null

    @Synchronized
    fun forState(state: LearningState): ExperimentFrame {
        val next = state.experimentInputs(catalog)
        frame?.let { if (inputs == next) return it }
        return ExperimentPresenter.present(catalog, next, math).also {
            inputs = next
            frame = it
        }
    }
}
