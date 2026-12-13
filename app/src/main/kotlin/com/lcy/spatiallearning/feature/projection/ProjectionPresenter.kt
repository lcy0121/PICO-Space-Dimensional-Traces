package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.content.immutable
import kotlin.math.*

data class ProjectionPoint(val index: Int,val original: Vec3,val centered: Vec3,val coordinates: Vec2,
    val reconstructed: Vec3,val residual: Vec3,val worldOriginal: Vec3,val worldReconstructed: Vec3,val recordPosition: Vec3)
data class RecordLanding(val indices: List<Int>,val position: Vec3)
data class ResidualSegment(val sample: Int,val midpoint: Vec3,val length: Double,val yaw: Double,val pitch: Double)
data class ProjectionFrame(val manual: ProjectionResult,val displayed: ProjectionResult,val pca: PcaResult,
    val pcaProjection: ProjectionResult?,val scale: Double,val points: List<ProjectionPoint>,val landings: List<RecordLanding>,
    val residuals: List<ResidualSegment>,val focusedSamples: List<Int>,val isPcaPreview: Boolean,val inspected: ProjectionPoint)

internal class ProjectionReference(val points: List<Vec3>) {
    val pca = fitPca(points)
    val projected = pca.principalPlane?.let { project(points, it) }
}

/** Pure math-to-display adapter; neither camera nor SDK types enter projection/PCA. */
object ProjectionPresenter {
    fun present(points: List<Vec3>,manualBasis: PlaneBasis,focus: List<Int> = listOf(0),previewPca: Boolean=false,
                inspectedSample: Int?=null): ProjectionFrame =
        present(ProjectionReference(points), manualBasis, focus, previewPca, inspectedSample)

    internal fun present(reference: ProjectionReference, manualBasis: PlaneBasis, focus: List<Int>,
                         previewPca: Boolean, inspectedSample: Int?): ProjectionFrame {
        val points = reference.points
        val manual = project(points, manualBasis)
        val pca = reference.pca
        val pcaProjection = reference.projected
        val preview=previewPca && pcaProjection!=null
        val displayed=if(preview) pcaProjection!! else manual
        val scale=.72/maxOf(1.0,points.maxOf { (it-manual.mean).norm() })
        val focused=focus.filter { it in points.indices }.distinct().ifEmpty { listOf(0) }
        val samples=points.mapIndexed { index,point ->
            val y=displayed.projected[index]
            ProjectionPoint(index,point,point-displayed.mean,y,displayed.reconstructed[index],displayed.residuals[index],
                (point-displayed.mean)*scale,(displayed.reconstructed[index]-displayed.mean)*scale,Vec3(y.x*scale,y.y*scale,0.0))
        }
        // Numerical coincidence in data units, never a screen-pixel/visual proximity test.
        val groups=mutableListOf<MutableList<Int>>()
        for(i in samples.indices) {
            val y=samples[i].coordinates
            val same=groups.firstOrNull { g -> val a=samples[g.first()].coordinates;hypot(y.x-a.x,y.y-a.y)<=1e-9 }
            if(same==null) groups.add(mutableListOf(i)) else same.add(i)
        }
        val landings=groups.map { RecordLanding(immutable(it),samples[it.first()].recordPosition) }
        val lines=focused.map { index ->
            val sample=samples[index];val delta=sample.worldOriginal-sample.worldReconstructed;val length=delta.norm()
            ResidualSegment(index,(sample.worldOriginal+sample.worldReconstructed)*.5,length,
                if(length==0.0) 0.0 else Math.toDegrees(atan2(delta.x,delta.z)),
                if(length==0.0) 0.0 else Math.toDegrees(-asin((delta.y/length).coerceIn(-1.0,1.0))))
        }
        return ProjectionFrame(manual,displayed,pca,pcaProjection,scale,immutable(samples),immutable(landings),immutable(lines),immutable(focused),preview,
            samples[inspectedSample?.takeIf { it in samples.indices } ?: focused.last()])
    }
}
