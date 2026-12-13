package com.lcy.spatiallearning.content

import com.lcy.spatiallearning.core.math.*

enum class LessonId { PROJECTION, MAPPING, DISTANCE }
enum class ExerciseKind { CHOICE, PROJECTION_PAIR, PROJECTION_RATIO, RECONSTRUCTION_RATIO, MAPPING_PREDICTION, MAPPING_SEPARATION, KNN_PREDICTION, KNN_VOTE, KNN_SCALE }
data class Parameters(val basis: PlaneBasis = basis("XY"), val amount: Double = 0.0, val height: Double = 4.0, val knn: KnnSettings = KnnSettings())
fun basis(id: String): PlaneBasis = when(id) { "XY" -> PlaneBasis(Vec3.X,Vec3.Y); "XZ" -> PlaneBasis(Vec3.X,Vec3.Z); "YZ" -> PlaneBasis(Vec3.Y,Vec3.Z); else -> throw ContentException("basis","Unknown basis $id") }
data class Dataset(val id: String, val dimension: Int, val generation: String, val points: List<List<Double>>, val labels: List<Boolean>, val sampleIds: List<String> = emptyList()) {
    fun beacons() = points2().mapIndexed { i, p -> Beacon(sampleIds[i], p, labels[i]) }
    fun points3() = points.map { Vec3(it[0],it[1],it[2]) }
    fun points2() = points.map { Vec2(it[0],it[1]) }
}
data class Choice(val id: String,val text: String)
data class Exercise(val id: String,val lesson: LessonId,val datasetId: String,val kind: ExerciseKind,val prompt: String,val choices: List<Choice>,val correctChoice: String,val hints: List<String>,val explanation: String,val success: String,val retry: String,val threshold: Double?,val probe: Vec2?)
data class Step(val id: String,val title: String,val datasetId: String,val text: String,val adjustable: Boolean,val initial: Parameters,val optional: Boolean,val exerciseId: String?,val clueId: String?,val query: Vec2? = null)
data class Lesson(val id: LessonId,val title: String,val question: String,val available: Boolean,val steps: List<Step>)
data class ContentCatalog(val lessons: Map<LessonId,Lesson>,val datasets: Map<String,Dataset>,val exercises: Map<String,Exercise>,val clues: Map<String,String>,val archive: ArchiveContent)
class ContentException(val path: String,detail: String): IllegalArgumentException("$path: $detail")
internal fun <T> immutable(values: List<T>): List<T> = java.util.Collections.unmodifiableList(ArrayList(values))
internal fun <K,V> immutable(values: Map<K,V>): Map<K,V> = java.util.Collections.unmodifiableMap(LinkedHashMap(values))
