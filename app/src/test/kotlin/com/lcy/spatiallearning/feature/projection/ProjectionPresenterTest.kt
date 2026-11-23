package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test

class ProjectionPresenterTest {
    private val points=catalog().datasets.getValue("PROJ_BOX_B").points3()
    @Test fun eightOriginalsProduceFourLandingsWithoutDeletingSamples() {
        val f=ProjectionPresenter.present(points,basis("XY"),listOf(0,1))
        assertEquals(8,f.points.size);assertEquals(4,f.landings.size)
        assertEquals(listOf(listOf(0,1),listOf(2,3),listOf(4,5),listOf(6,7)),f.landings.map { it.indices })
        assertEquals(listOf(0,1),f.focusedSamples);assertEquals(2,f.residuals.size)
    }
    @Test fun inspectingAnEarlierSelectionMovesTheCursorAndKeepsBothResiduals() {
        val frame=ProjectionPresenter.present(points,basis("XY"),listOf(0,7),inspectedSample=0)
        assertEquals(listOf(0,7),frame.residuals.map { it.sample })
        assertEquals(frame.points[0],frame.inspected)
        assertNotEquals(frame.points[7].recordPosition,frame.inspected.recordPosition)
    }
    @Test fun reconstructsTheMeanPlaneInsteadOfInventingLostCoordinates() {
        val f=ProjectionPresenter.present(points,basis("XY"),listOf(0,1));val a=f.points[0];val b=f.points[1]
        assertEquals(Vec2(-3.0,-2.0),a.coordinates);assertEquals(a.coordinates,b.coordinates)
        assertEquals(Vec3(-1.0,-3.0,3.0),a.reconstructed);assertEquals(a.reconstructed,b.reconstructed)
        assertNotEquals(a.original,b.original);assertEquals(1.0,a.residual.norm(),1e-10)
        assertEquals(Vec3(2.0,-1.0,3.0),f.manual.mean)
    }
    @Test fun changingThePlaneSeparatesFormerLandingsAtOneFixedScale() {
        val xy=ProjectionPresenter.present(points,basis("XY"))
        val tilt=ProjectionPresenter.present(points,PlaneBasis(Vec3.X,Vec3(0.0,.8,-.6)))
        assertEquals(8,tilt.landings.size);assertEquals(xy.scale,tilt.scale,0.0)
        assertEquals(xy.points.map { it.worldOriginal },tilt.points.map { it.worldOriginal })
        assertEquals(52.0/25,tilt.manual.reconstructionMse,1e-10)
        assertEquals(298.0/25,tilt.manual.retainedVariance,1e-10)
    }
    @Test fun separateRecordUsesActualTwoCoordinatesAndSameDataUnits() {
        val f=ProjectionPresenter.present(points,basis("XZ"))
        f.points.forEach { p->
            assertEquals(Vec3(p.coordinates.x*f.scale,p.coordinates.y*f.scale,0.0),p.recordPosition)
            assertEquals((p.original-f.manual.mean)*f.scale,p.worldOriginal)
            assertEquals((p.reconstructed-f.manual.mean)*f.scale,p.worldReconstructed)
        }
    }
    @Test fun residualBoxesJoinTheOriginalAndReconstructedEndpoints() {
        val f=ProjectionPresenter.present(points,PlaneBasis(Vec3.X,Vec3(0.0,.8,-.6)),listOf(0,3))
        for(line in f.residuals) {
            val p=f.points[line.sample];val delta=p.worldOriginal-p.worldReconstructed
            assertEquals((p.worldOriginal+p.worldReconstructed)*.5,line.midpoint)
            assertEquals(delta.norm(),line.length,1e-12)
            val y=Math.toRadians(line.yaw);val a=Math.toRadians(line.pitch)
            val normal=Vec3(kotlin.math.sin(y)*kotlin.math.cos(a),-kotlin.math.sin(a),kotlin.math.cos(y)*kotlin.math.cos(a))
            assertEquals(0.0,(normal*line.length-delta).norm(),1e-10)
        }
    }
    @Test fun equivalentBasesChangeCoordinatesButNotPhysicalReconstructionOrMetrics() {
        val a=ProjectionPresenter.present(points,basis("XY"))
        val b=ProjectionPresenter.present(points,PlaneBasis(Vec3.Y,Vec3.X))
        assertNotEquals(a.points.map { it.coordinates },b.points.map { it.coordinates })
        assertEquals(a.points.map { it.worldReconstructed },b.points.map { it.worldReconstructed })
        assertEquals(a.manual.reconstructionMse,b.manual.reconstructionMse,1e-12)
    }
    @Test fun zeroVarianceCountsCoincidentOriginalsAndHasNoFakePercentage() {
        val f=ProjectionPresenter.present(List(4) { Vec3(2.0,-1.0,3.0) },basis("XY"))
        assertEquals(4,f.points.size);assertEquals(1,f.landings.size);assertNull(f.manual.retainedRatio)
        assertTrue(f.residuals.all { it.length==0.0 });assertTrue(f.scale.isFinite())
    }
    @Test fun focusIsBoundedAndDeduplicatedWithoutMutatingCallerLists() {
        val indices=mutableListOf(0,0,7,-1,20)
        val f=ProjectionPresenter.present(points,basis("XY"),indices);indices.clear()
        assertEquals(listOf(0,7),f.focusedSamples);assertEquals(listOf(0,7),f.residuals.map { it.sample })
    }
}
