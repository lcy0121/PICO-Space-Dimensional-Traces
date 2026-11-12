package com.lcy.spatiallearning.feature.mapping
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
data class MappingCheck(val id: String,val progress: ExerciseProgress)
data class MappingCompletion(val checks: List<MappingCheck>,val completed: Boolean)
fun mappingCompletion(catalog: ContentCatalog,state: LearningState): MappingCompletion {
    val ids=catalog.lessons.getValue(LessonId.MAPPING).steps.filter { !it.optional }.mapNotNull { it.exerciseId }.distinct()
    val history=state.lessons.getValue(LessonId.MAPPING).exercises
    val checks=ids.map { MappingCheck(it,history[it] ?: ExerciseProgress()) }
    return MappingCompletion(immutable(checks),checks.isNotEmpty() && checks.all { it.progress.solved })
}
