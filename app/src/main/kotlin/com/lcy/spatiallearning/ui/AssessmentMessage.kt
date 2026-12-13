package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.content.Exercise
import com.lcy.spatiallearning.content.ExerciseKind
import com.lcy.spatiallearning.core.lesson.AssessmentResult
import com.lcy.spatiallearning.core.lesson.Feedback
import com.lcy.spatiallearning.feature.projection.percentage
import com.lcy.spatiallearning.spatial.ExperimentFrame
import com.lcy.spatiallearning.state.LearningState
import com.lcy.spatiallearning.state.requiredNeighbors

/** Keep actionable experiment diagnostics separate from feedback on the chosen explanation. */
internal fun assessmentMessage(exercise: Exercise, state: LearningState, frame: ExperimentFrame): String? {
    val progress = state.lessons.getValue(exercise.lesson)
    val answer = progress.exercises[exercise.id]?.answer
    return when (val result = state.feedback) {
        null -> null
        AssessmentResult.Correct -> exercise.success
        is AssessmentResult.AcceptedApproximation -> "近似解已达到本题目标。" + exercise.success
        is AssessmentResult.InvalidInput -> when {
            state.projection.previewPca -> "请先返回手动结果，再核对自己的平面。"
            exercise.kind == ExerciseKind.PROJECTION_PAIR -> "请先选两个样本和一条理由，再核对判断。"
            else -> "请先选择一项，再核对判断。"
        }
        AssessmentResult.NotApplicable -> "总方差为 0，保留比例没有定义。"
        is AssessmentResult.TryAgain -> {
            val manual = frame.projection?.manual
            val mapping = frame.mapping
            val target = exercise.kind.requiredNeighbors
            when {
                result.feedback == Feedback.VARIANCE_LOSS && manual != null ->
                    if (exercise.kind == ExerciseKind.RECONSTRUCTION_RATIO)
                        "当前 MSE / 总方差 = ${percentage(manual.reconstructionMse / manual.totalVariance)}，目标不超过 ${percentage(exercise.threshold)}。请按新数据继续调节。"
                    else "当前保留 ${percentage(manual.retainedRatio)}，目标至少 ${percentage(exercise.threshold)}，还差 ${percentage(result.normalizedGap)}（比例差）。"
                exercise.kind == ExerciseKind.PROJECTION_PAIR && answer == exercise.correctChoice ->
                    "所选两点的二维位置还不相同。可查看坐标，再选择一对。"
                exercise.kind == ExerciseKind.MAPPING_SEPARATION && mapping != null && mapping.correct < mapping.samples.size ->
                    "当前仍有${mapping.samples.size - mapping.correct}个样本与目标不同。请依据本组映射高度调整 t 与 h，再解释原因。"
                target != null && progress.parameters.knn != target ->
                    if (exercise.kind == ExerciseKind.KNN_VOTE)
                        "先将 K 调到 3，横轴尺度调回 1，再核对哪一类票数过半。"
                    else "先将 K 调到 3，横轴尺度调到 0.5，再看哪些信标进入前三。"
                else -> exercise.retry
            }
        }
    }
}
