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
data class ExperimentFrame(val lesson: LessonId?,val stepId: String?,val samples: List<SceneSample>,val plane: PlanePose?,val observation: ObservationState,val retainedRatio: Double?=null,val mse: Double?=null,val projection: ProjectionFrame?=null,val mapping: MappingFrame?=null,val distance: DistanceFrame?=null)

/** Explicit experiment→world adaptation. Observation is a parent transform, never applied to math. */
object ExperimentPresenter {
    fun present(catalog: ContentCatalog,state: LearningState): ExperimentFrame {
        val id=state.currentLesson ?: return ExperimentFrame(null,null,emptyList(),null,state.observation)
        val progress=state.lessons.getValue(id)
        val step=catalog.lessons.getValue(id).steps.first { it.id==progress.stepId }
        val data=catalog.datasets.getValue(step.datasetId)
        val selected=step.exerciseId?.let { progress.exercises[it]?.selectedSamples }.orEmpty()
        val p=progress.parameters
        return if(id==LessonId.PROJECTION) {
            val focus=if(selected.isNotEmpty() && state.projection.sample in selected) selected
                else if(step.id=="projection.reconstruction" && state.projection.sample==0) listOf(0,1) else listOf(state.projection.sample)
            val f=ProjectionPresenter.present(data.points3(),p.basis,focus,state.projection.previewPca,state.projection.sample)
            val a=angles(f.displayed.basis)
            ExperimentFrame(id,step.id,f.points.map { SceneSample(it.index,it.worldOriginal,false,it.index in f.focusedSamples) },
                PlanePose(Vec3.ZERO,a.first,a.second),state.observation,f.manual.retainedRatio,f.manual.reconstructionMse,f)
        } else if(id==LessonId.DISTANCE) {
            val blind = catalog.exercises[step.exerciseId]?.kind == ExerciseKind.KNN_PREDICTION
            val f = distanceFrame(data,step,p,state.distance,blind)
            val samples = f.beacons.mapIndexed { i, beacon ->
                val point = f.metricPoint(beacon.position)
                SceneSample(i,Vec3(point.x,point.y,.04),beacon.classB,i==f.focus)
            }
            ExperimentFrame(id,step.id,samples,PlanePose(Vec3.ZERO,0.0,0.0),state.observation,distance=f)
        } else {
            val exercise=step.exerciseId?.let { catalog.exercises.getValue(it) }
            val f=MappingPresenter.present(data.points2(),data.labels,p.amount,p.height,state.mapping.sample,exercise?.probe)
            ExperimentFrame(id,step.id,f.samples.map { SceneSample(it.index,it.world,it.expected,it.index==f.focus) },
                PlanePose(Vec3(0.0,p.height*.13-.65,0.0),0.0,-90.0),state.observation,mapping=f)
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
