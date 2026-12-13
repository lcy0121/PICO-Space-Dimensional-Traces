package com.lcy.spatiallearning.state

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.core.math.*

internal val ExerciseKind.requiredNeighbors: KnnSettings?
    get() = when (this) {
        ExerciseKind.KNN_VOTE -> KnnSettings(3, 1.0)
        ExerciseKind.KNN_SCALE -> KnnSettings(3, .5)
        else -> null
    }

/** One domain state for all future views. Observation never enters experiment parameters or grading. */
class LearningReducer(val catalog: ContentCatalog) {
    fun initial(): LearningState = LearningState(lessons=immutable(catalog.lessons.filterValues { it.available }.mapValues { (_,l)->
        l.steps.first().let { LessonProgress(it.id,it.initial) }
    }))
    fun step(s: LearningState): Step? = s.currentLesson?.let { id -> catalog.lessons.getValue(id).steps.first { it.id==s.lessons.getValue(id).stepId } }
    fun reduce(s: LearningState,action: LearningAction): LearningState {
        fun invalid(message: String)=s.copy(feedback=AssessmentResult.InvalidInput(MathError.PARAMETER_OUT_OF_RANGE,message))
        fun commit(next: LearningState)=if(next==s) s else next.copy(revision=Math.addExact(s.revision,1))
        fun archiveInvalid()=s
        fun update(progress: LessonProgress)=s.copy(lessons=immutable(s.lessons+(s.currentLesson!! to progress)),feedback=null)
        val current=step(s)
        val progress=s.currentLesson?.let { s.lessons.getValue(it) }
        val exercise=current?.exerciseId?.let { catalog.exercises.getValue(it) }
        fun changeExercise(transform: (ExerciseProgress)->ExerciseProgress): LearningState {
            if(exercise==null || progress==null) return invalid("This step has no exercise")
            return commit(update(progress.copy(exercises=immutable(progress.exercises+(exercise.id to transform(progress.exercises[exercise.id] ?: ExerciseProgress()))))))
        }
        return try { when(action) {
            is LearningAction.InspectSample -> {
                val data=current?.let { catalog.datasets.getValue(it.datasetId) }
                if(s.currentLesson == null || data==null || action.index !in data.points.indices) invalid("Invalid sample")
                else if(s.currentLesson==LessonId.PROJECTION) s.copy(projection=s.projection.copy(sample=action.index))
                else if(s.currentLesson==LessonId.DISTANCE) s.copy(distance=s.distance.copy(sample=action.index))
                else s.copy(mapping=MappingInspection(action.index))
            }
            is LearningAction.PreviewPca -> {
                if(s.currentLesson!=LessonId.PROJECTION || current==null) return invalid("PCA reference requires projection data")
                val meaningful=fitPca(catalog.datasets.getValue(current.datasetId).points3()).principalPlane!=null
                val shown=action.show && meaningful
                // Algorithm reference reveals an answer. Reuse the existing explanation provenance/schema.
                val next=if(shown && exercise!=null) changeExercise { it.copy(explanationViewed=true) } else s
                next.copy(projection=s.projection.copy(previewPca=shown),feedback=null)
            }
            is LearningAction.Enter -> {
                val l=catalog.lessons[action.lesson]?.takeIf { it.available } ?: return invalid("Topic unavailable")
                val st=if(action.stepId==null) l.steps.first() else l.steps.firstOrNull { it.id==action.stepId } ?: return invalid("Unknown step")
                val old=s.lessons.getValue(l.id)
                val visited=java.util.Collections.unmodifiableSet(old.visited+st.id)
                commit(s.copy(currentLesson=l.id,lastLesson=l.id,observation=ObservationState(),projection=ProjectionInspection(),mapping=MappingInspection(),distance=DistanceInspection(),archive=ArchiveInspection(),feedback=null,
                    lessons=immutable(s.lessons+(l.id to old.copy(stepId=st.id,parameters=st.initial,visited=visited)))))
            }
            is LearningAction.Continue -> {
                val id=action.lesson ?: s.lastLesson ?: return s
                if(catalog.lessons[id]?.available!=true) return invalid("Topic unavailable")
                commit(s.copy(currentLesson=id,lastLesson=id,observation=ObservationState(),projection=ProjectionInspection(),mapping=MappingInspection(),distance=DistanceInspection(),archive=ArchiveInspection(),feedback=null))
            }
            is LearningAction.Observe -> if(action.yaw.isFinite() && action.pitch.isFinite())
                s.copy(observation=ObservationState(action.yaw.coerceIn(-60.0,60.0),action.pitch.coerceIn(-35.0,35.0))) else invalid("Invalid observation")
            LearningAction.ResetObservation -> s.copy(observation=ObservationState())
            is LearningAction.SetParameters -> {
                if(current==null || progress==null || !current.adjustable) return invalid("Parameters locked in this step")
                val p=action.value
                if(!p.knn.valid() || (s.currentLesson!=LessonId.DISTANCE && p.knn!=KnnSettings())) return invalid("近邻数或尺度超出范围")
                if(!p.amount.isFinite() || p.amount !in 0.0..1.0 || !p.height.isFinite() || p.height !in -1.0..12.0) return invalid("Parameters outside limits")
                val normalized=p.copy(basis=orthonormalBasis(p.basis))
                commit(update(progress.copy(parameters=normalized)).copy(projection=s.projection.copy(previewPca=false)))
            }
            is LearningAction.SelectAnswer -> {
                if(exercise==null || action.choice !in exercise.choices.map { it.id }) return invalid("Unknown choice")
                changeExercise { it.copy(answer=action.choice) }
            }
            is LearningAction.SelectSamples -> {
                if(exercise?.kind!=ExerciseKind.PROJECTION_PAIR) return invalid("This question does not select samples")
                val count=catalog.datasets.getValue(exercise.datasetId).points.size
                if(action.indices.size>2 || action.indices.distinct().size!=action.indices.size || action.indices.any { it !in 0 until count }) return invalid("Invalid sample selection")
                changeExercise { it.copy(selectedSamples=immutable(action.indices)) }.copy(
                    projection=s.projection.copy(sample=action.indices.lastOrNull() ?: s.projection.sample))
            }
            LearningAction.Check -> {
                if(s.currentLesson==LessonId.PROJECTION && s.projection.previewPca) return invalid("请先返回手动结果，再检查自己的平面。")
                if(exercise==null || progress==null) return invalid("No exercise")
                val old=progress.exercises[exercise.id] ?: ExerciseProgress()
                val feedback=grade(current,exercise,progress.parameters,old.answer,old.selectedSamples)
                val correct=feedback.isSuccessful
                val reveal = exercise.kind==ExerciseKind.KNN_PREDICTION && old.answer!=null
                val marked=old.copy(explanationViewed=old.explanationViewed || (reveal && !correct), attempts=(old.attempts+1).coerceAtMost(1_000_000),solved=old.solved||correct,
                    independentCorrect=old.independentCorrect||(correct && old.hintsUsed==0 && !old.explanationViewed),
                    afterExplanationCorrect=old.afterExplanationCorrect||(correct && old.explanationViewed))
                commit(update(progress.copy(exercises=immutable(progress.exercises+(exercise.id to marked)))).copy(feedback=feedback,distance=s.distance.copy(revealed=reveal)))
            }
            LearningAction.Retry -> changeExercise { it.copy(answer=null,selectedSamples=emptyList()) }.copy(distance=s.distance.copy(revealed=false))
            LearningAction.Hint -> changeExercise { it.copy(hintsUsed=(it.hintsUsed+1).coerceAtMost(exercise!!.hints.size)) }
            LearningAction.Explain -> changeExercise { it.copy(explanationViewed=true) }.copy(distance=s.distance.copy(revealed=exercise?.kind==ExerciseKind.KNN_PREDICTION))
            LearningAction.ResetExperiment -> if(current==null || progress==null) s else commit(update(progress.copy(parameters=current.initial)).copy(projection=ProjectionInspection(),mapping=MappingInspection(),distance=DistanceInspection()))
            LearningAction.ReturnHub -> commit(s.copy(currentLesson=null,observation=ObservationState(),projection=ProjectionInspection(),mapping=MappingInspection(),distance=DistanceInspection(),archive=ArchiveInspection(),feedback=null))
            is LearningAction.ReviewArchive -> if(s.archive.clueId==action.id && action.id in s.clues)
                s.copy(archive=s.archive.copy(review=true,result=null)) else s
            LearningAction.ReadArchiveEnding -> if(archiveComplete(catalog.archive.fragments.keys,s.clues.keys)) s.copy(archive=ArchiveInspection(showEnding=true)) else s
            is LearningAction.OpenArchiveClue -> if(action.id!=null && action.id !in catalog.archive.fragments) archiveInvalid()
                else s.copy(archive=ArchiveInspection(action.id))
            is LearningAction.MatchArchive -> {
                val f=catalog.archive.fragments[action.id]
                if(s.archive.clueId!=action.id || f==null || f.rows.none { it.id==action.row } || f.choices.none { it.id==action.option }) archiveInvalid()
                else s.copy(archive=s.archive.copy(matches=immutable(s.archive.matches+(action.row to action.option)),result=null))
            }
            is LearningAction.CheckArchive -> {
                val f=catalog.archive.fragments[action.id]
                if(s.archive.clueId!=action.id || f==null) archiveInvalid() else {
                    val result=assessArchiveMatches(f.rows.associate { it.id to it.optionId },s.archive.matches)
                    val next=s.copy(archive=s.archive.copy(result=result,review=if(result==ArchiveMatchResult.Matched) false else s.archive.review))
                    if(result==ArchiveMatchResult.Matched && action.id !in s.clues) commit(next.copy(clues=immutable(s.clues+(action.id to false)))) else next
                }
            }
            is LearningAction.HintArchive -> {
                val f=catalog.archive.fragments[action.id]
                if(s.archive.clueId!=action.id || f==null) archiveInvalid()
                else s.copy(archive=s.archive.copy(hintsUsed=(s.archive.hintsUsed%f.hints.size)+1))
            }
            is LearningAction.DiscoverClue -> if(action.id !in catalog.clues || !action.viewed || s.archive.clueId!=action.id) archiveInvalid()
                else {
                    val next=s.copy(archive=s.archive.copy(review=false))
                    if(s.clues[action.id]==true) next else commit(next.copy(clues=immutable(s.clues+(action.id to true))))
                }
            is LearningAction.Configure -> commit(s.copy(settings=action.settings))
            LearningAction.ClearAll -> initial().copy(revision=Math.addExact(s.revision,1))
        } } catch(e: MathInputException) { s.copy(feedback=AssessmentResult.InvalidInput(e.code,e.message.orEmpty())) }
    }
    private fun grade(step: Step,e: Exercise,p: Parameters,answer: String?,selected: List<Int>): AssessmentResult {
        if(answer==null) return AssessmentResult.InvalidInput(MathError.PARAMETER_OUT_OF_RANGE,"Choose an answer first")
        val d=catalog.datasets.getValue(e.datasetId)
        if(e.kind==ExerciseKind.MAPPING_PREDICTION) return assessMapping(e.probe!!,p.amount,p.height,answer=="positive")
        if(e.lesson == LessonId.DISTANCE) {
            val result = classifyNeighbors(d.beacons(),step.query!!,p.knn)
            val matches = when(e.kind) {
                ExerciseKind.KNN_PREDICTION -> answer == result.prediction
                ExerciseKind.KNN_VOTE -> p.knn == e.kind.requiredNeighbors && result.votesB == 2 && answer == e.correctChoice
                ExerciseKind.KNN_SCALE -> p.knn == e.kind.requiredNeighbors && result.votesA == 3 && answer == e.correctChoice
                else -> false
            }
            return if(matches) AssessmentResult.Correct else AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH)
        }
        if(answer!=e.correctChoice) return AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH)
        return when(e.kind) {
            ExerciseKind.CHOICE -> AssessmentResult.Correct
            ExerciseKind.PROJECTION_PAIR -> {
                if(selected.size!=2) AssessmentResult.InvalidInput(MathError.PARAMETER_OUT_OF_RANGE,"Select two original samples")
                else {
                    val projected=project(d.points3(),p.basis).projected
                    val a=projected[selected[0]];val b=projected[selected[1]]
                    if(d.points[selected[0]]!=d.points[selected[1]] && Math.hypot(a.x-b.x,a.y-b.y)<=1e-9)
                        AssessmentResult.Correct else AssessmentResult.TryAgain(Feedback.PREDICTION_MISMATCH)
                }
            }
            ExerciseKind.PROJECTION_RATIO,ExerciseKind.RECONSTRUCTION_RATIO -> {
                assessProjectionTarget(d.points3(),p.basis,
                    if(e.kind==ExerciseKind.PROJECTION_RATIO) ProjectionTarget.MIN_RETAINED_RATIO else ProjectionTarget.MAX_RECONSTRUCTION_FRACTION,e.threshold!!)
            }
            ExerciseKind.MAPPING_SEPARATION -> assessMappingSeparation(d.points2(),d.labels,p.amount,p.height)
            else -> error("Handled above")
        }
    }
}
