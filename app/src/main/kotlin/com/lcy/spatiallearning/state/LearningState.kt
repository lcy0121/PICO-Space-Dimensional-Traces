package com.lcy.spatiallearning.state

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.AssessmentResult
import com.lcy.spatiallearning.core.lesson.ArchiveMatchResult

data class ObservationState(val yaw: Double=0.0,val pitch: Double=0.0)
data class ProjectionInspection(val sample: Int=0,val previewPca: Boolean=false)
data class MappingInspection(val sample: Int=0)
data class DistanceInspection(val sample: Int=0, val revealed: Boolean=false)
data class ArchiveInspection(val clueId: String?=null,val matches: Map<String,String> = emptyMap(),val hintsUsed: Int=0,val result: ArchiveMatchResult?=null,val showEnding: Boolean=false,val review: Boolean=false)
data class Settings(val audioEnabled: Boolean=true,val reducedMotion: Boolean=true,
    val musicLevel: Int=1, val cueLevel: Int=2, val musicEnabled: Boolean=true,
    val voiceLevel: Int=3, val autoNarrate: Boolean=false) {
    init { require(musicLevel in 0..4 && cueLevel in 0..4 && voiceLevel in 0..4) }
    val audibleVoice get() = if (audioEnabled) voiceLevel else 0
    val audibleMusic get() = if (audioEnabled && musicEnabled) musicLevel else 0
    val audibleCue get() = if (audioEnabled) cueLevel else 0
}
data class ExerciseProgress(val attempts: Int=0,val hintsUsed: Int=0,val explanationViewed: Boolean=false,val solved: Boolean=false,val independentCorrect: Boolean=false,val afterExplanationCorrect: Boolean=false,val answer: String?=null,val selectedSamples: List<Int> = emptyList())
data class LessonProgress(val stepId: String,val parameters: Parameters,val visited: Set<String> = emptySet(),val exercises: Map<String,ExerciseProgress> = emptyMap())
data class LearningState(val revision: Long=0,val currentLesson: LessonId?=null,val lastLesson: LessonId?=null,val lessons: Map<LessonId,LessonProgress> = emptyMap(),val clues: Map<String,Boolean> = emptyMap(),val settings: Settings=Settings(),val observation: ObservationState=ObservationState(),val feedback: AssessmentResult?=null,val projection: ProjectionInspection=ProjectionInspection(),val mapping: MappingInspection=MappingInspection(),val archive: ArchiveInspection=ArchiveInspection(),val distance: DistanceInspection=DistanceInspection())
sealed interface LearningAction {
    data class Enter(val lesson: LessonId,val stepId: String?=null): LearningAction
    data class Continue(val lesson: LessonId?=null): LearningAction
    data class SetParameters(val value: Parameters): LearningAction
    data class SelectAnswer(val choice: String): LearningAction
    data class SelectSamples(val indices: List<Int>): LearningAction
    data class InspectSample(val index: Int): LearningAction
    data class PreviewPca(val show: Boolean): LearningAction
    data object Check: LearningAction
    data object Retry: LearningAction
    data object Hint: LearningAction
    data object Explain: LearningAction
    data object ResetExperiment: LearningAction
    data object ResetObservation: LearningAction
    data class Observe(val yaw: Double,val pitch: Double): LearningAction
    data class ReviewArchive(val id: String): LearningAction
    data object ReadArchiveEnding: LearningAction
    data class OpenArchiveClue(val id: String?=null): LearningAction
    data class MatchArchive(val id: String,val row: String,val option: String): LearningAction
    data class CheckArchive(val id: String): LearningAction
    data class HintArchive(val id: String): LearningAction
    data class DiscoverClue(val id: String,val viewed: Boolean=false): LearningAction
    data class Configure(val settings: Settings): LearningAction
    data object ReturnHub: LearningAction
    data object ClearAll: LearningAction
}
