package com.lcy.spatiallearning.data

import com.lcy.spatiallearning.state.*

data class SavedProgress(val state: LearningState) {
    val revision get()=state.revision
    companion object { fun from(state: LearningState)=SavedProgress(state.copy(currentLesson=null,observation=ObservationState(),projection=ProjectionInspection(),mapping=MappingInspection(),distance=DistanceInspection(),archive=ArchiveInspection(),feedback=null)) }
}
sealed interface DecodedProgress {
    data class Ready(val progress: SavedProgress,val notices: List<String> = emptyList()): DecodedProgress
    data class Unsupported(val version: Int): DecodedProgress
    data class Corrupt(val detail: String): DecodedProgress
}
sealed interface LoadResult {
    data class First(val progress: SavedProgress): LoadResult
    data class Restored(val progress: SavedProgress): LoadResult
    data class Recovered(val progress: SavedProgress,val notices: List<String>): LoadResult
    data class UnsupportedVersion(val version: Int): LoadResult
    data class Failed(val detail: String): LoadResult
}
