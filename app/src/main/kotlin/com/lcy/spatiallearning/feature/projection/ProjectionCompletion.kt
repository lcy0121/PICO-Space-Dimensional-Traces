package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.content.ContentCatalog
import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.content.immutable
import com.lcy.spatiallearning.state.ExerciseProgress
import com.lcy.spatiallearning.state.LearningState

data class ProjectionCheck(val id: String,val progress: ExerciseProgress)
data class ProjectionCompletion(val checks: List<ProjectionCheck>,val completed: Boolean)
fun projectionCompletion(catalog: ContentCatalog,state: LearningState): ProjectionCompletion {
    val lesson=catalog.lessons.getValue(LessonId.PROJECTION)
    val history=state.lessons.getValue(LessonId.PROJECTION).exercises
    val checks=lesson.steps.filter { !it.optional }.mapNotNull { it.exerciseId }.distinct().map { ProjectionCheck(it,history[it] ?: ExerciseProgress()) }
    return ProjectionCompletion(immutable(checks),checks.isNotEmpty() && checks.all { it.progress.solved })
}
