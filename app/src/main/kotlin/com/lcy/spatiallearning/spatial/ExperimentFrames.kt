package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.ContentCatalog
import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.state.*

/**
 * One immutable calculation shared by the Stage, controls and data windows.
 * Camera motion only changes the parent transform. Never retain a history of drag frames.
 */
class ExperimentFrames(private val catalog: ContentCatalog) {
    private data class Inputs(
        val lesson: LessonId?, val progress: LessonProgress?,
        val projection: ProjectionInspection, val mapping: MappingInspection, val distance: DistanceInspection
    )

    private var inputs: Inputs? = null
    private var frame: ExperimentFrame? = null

    @Synchronized
    fun forState(state: LearningState): ExperimentFrame {
        val id = state.currentLesson
        val next = Inputs(id, state.lessons[id], state.projection, state.mapping, state.distance)
        val cached = frame
        val result = when {
            cached == null || inputs != next -> ExperimentPresenter.present(catalog, state)
            cached.observation != state.observation -> cached.copy(observation=state.observation)
            else -> cached
        }
        inputs = next
        frame = result
        return result
    }
}
