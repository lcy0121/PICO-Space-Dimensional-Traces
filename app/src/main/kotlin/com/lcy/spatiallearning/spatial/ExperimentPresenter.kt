package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.feature.projection.*
import kotlin.math.*
import com.lcy.spatiallearning.feature.distance.*
import com.lcy.spatiallearning.feature.mapping.*

data class SceneSample(val index: Int, val position: Vec3, val positive: Boolean, val selected: Boolean)
data class PlanePose(val position: Vec3, val yaw: Double, val pitch: Double)
data class ExperimentFrame(val lesson: LessonId?,val stepId: String?,val samples: List<SceneSample>,val plane: PlanePose?,val retainedRatio: Double?=null,val mse: Double?=null,val projection: ProjectionFrame?=null,val mapping: MappingFrame?=null,val distance: DistanceFrame?=null)

/** Only these inputs can change local geometry. The view transform lives on its parent. */
internal data class ExperimentInputs(
    val lesson: LessonId, val step: Step, val parameters: Parameters, val selected: List<Int>,
    val projection: ProjectionInspection, val mapping: MappingInspection, val distance: DistanceInspection
)

internal fun LearningState.experimentInputs(catalog: ContentCatalog): ExperimentInputs? {
    val lesson = currentLesson ?: return null
    val progress = lessons.getValue(lesson)
    val step = catalog.lessons.getValue(lesson).steps.first { it.id == progress.stepId }
    val selected = progress.exercises[step.exerciseId]?.selectedSamples.orEmpty()
    return ExperimentInputs(lesson, step, progress.parameters, selected, projection, mapping, distance)
}

/** One entry per calculation per view. Slider positions are never accumulated. */
internal class ExperimentMath {
    private var projection: Pair<Dataset, ProjectionReference>? = null
    private var distance: DistanceRanking? = null

    fun reference(data: Dataset): ProjectionReference {
        projection?.let { if (it.first == data) return it.second }
        return ProjectionReference(data.points3()).also { projection = data to it }
    }

    fun ranking(data: Dataset, query: Vec2, settings: KnnSettings): DistanceRanking {
        distance?.let { if (it.data == data && it.query == query && it.settings == settings) return it }
        return DistanceRanking(data, query, settings).also { distance = it }
    }
}

object ExperimentPresenter {
    fun present(catalog: ContentCatalog, state: LearningState) = present(catalog, state.experimentInputs(catalog))

    internal fun present(catalog: ContentCatalog, input: ExperimentInputs?, math: ExperimentMath = ExperimentMath()): ExperimentFrame {
        if (input == null) return ExperimentFrame(null, null, emptyList(), null)
        val (id, step, p, selected) = input
        val data = catalog.datasets.getValue(step.datasetId)
        return if(id==LessonId.PROJECTION) {
            val focus=if(selected.isNotEmpty() && input.projection.sample in selected) selected
                else if(step.id=="projection.reconstruction" && input.projection.sample==0) listOf(0,1) else listOf(input.projection.sample)
            val f=ProjectionPresenter.present(math.reference(data),p.basis,focus,input.projection.previewPca,input.projection.sample)
            val a=angles(f.displayed.basis)
            ExperimentFrame(id,step.id,f.points.map { SceneSample(it.index,it.worldOriginal,false,it.index in f.focusedSamples) },
                PlanePose(Vec3.ZERO,a.first,a.second),f.manual.retainedRatio,f.manual.reconstructionMse,f)
        } else if(id==LessonId.DISTANCE) {
            val blind = catalog.exercises[step.exerciseId]?.kind == ExerciseKind.KNN_PREDICTION
            val f = math.ranking(data, requireNotNull(step.query), p.knn).frame(input.distance, blind)
            val samples = f.beacons.mapIndexed { i, beacon ->
                val point = f.metricPoint(beacon.position)
                SceneSample(i,Vec3(point.x,point.y,.04),beacon.classB,i==f.focus)
            }
            ExperimentFrame(id,step.id,samples,PlanePose(Vec3.ZERO,0.0,0.0),distance=f)
        } else {
            val exercise=step.exerciseId?.let { catalog.exercises.getValue(it) }
            val f=MappingPresenter.present(data.points2(),data.labels,p.amount,p.height,input.mapping.sample,exercise?.probe)
            ExperimentFrame(id,step.id,f.samples.map { SceneSample(it.index,it.world,it.expected,it.index==f.focus) },
                PlanePose(Vec3(0.0,p.height*.13-.65,0.0),0.0,-90.0),mapping=f)
        }
    }
    /** SDK extrinsic ZXY with roll=0: normal=(sin(yaw)cos(pitch),-sin(pitch),cos(yaw)cos(pitch)). */
    fun angles(basis: PlaneBasis): Pair<Double,Double> {
        val b=orthonormalBasis(basis);val n=b.u.cross(b.v)
        return Math.toDegrees(atan2(n.x,n.z)) to Math.toDegrees(-asin(n.y.coerceIn(-1.0,1.0)))
    }
    fun plane(yaw: Double,pitch: Double): PlaneBasis {
        require(yaw.isFinite() && pitch.isFinite())
        val y=Math.toRadians(yaw);val p=Math.toRadians(pitch)
        return PlaneBasis(Vec3(cos(y),0.0,-sin(y)),Vec3(sin(y)*sin(p),cos(p),cos(y)*sin(p)))
    }
}
