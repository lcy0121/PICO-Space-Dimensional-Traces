package com.lcy.spatiallearning.feature.mapping

import com.lcy.spatiallearning.content.catalog
import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test

class MappingPresenterTest {
    private val data=catalog().datasets.getValue("MAP_RINGS")
    private fun frame(t: Double,h: Double)=MappingPresenter.present(data.points2(),data.labels,t,h,6,Vec2(2.0,0.0))
    @Test fun continuousActualLiftKeepsOriginalIdentityAndFixedScale() {
        for(t in listOf(0.0,.25,.5,1.0)) {
            val f=frame(t,4.0);assertEquals(8,f.samples.size)
            f.samples.forEach { p->assertEquals(data.points2()[p.index],p.original);assertEquals(lift(listOf(p.original),t).single(),p.lifted)
                assertEquals(Vec3(p.original.x*.18,p.original.y*.18,0.0),p.record)
                assertEquals(Vec3(p.original.x*.13,p.lifted.z*.13-.65,-p.original.y*.13),p.world) }
            assertEquals(6,f.focus)
        }
    }
    @Test fun predictedSidesAndCountsMatchActualRuleForEverySampleAndIntermediateState() {
        for(t in listOf(0.0,.25,.5,1.0)) for(h in listOf(-1.0,0.0,1.0,2.0,4.0,12.0)) {
            val f=frame(t,h);assertEquals(8,f.truePositive+f.trueNegative+f.falsePositive+f.falseNegative)
            assertEquals(f.samples.count { it.expected==classify(it.original,t,h) },f.correct)
            assertEquals(boundary(t,h),f.boundary);f.samples.forEach { assertEquals(classify(it.original,t,h),it.positive) }
        }
        assertEquals(8,frame(1.0,4.0).correct);assertEquals(4,frame(0.0,4.0).correct)
    }
    @Test fun degenerateAndOffBoardLociNeverBecomeFakeClampedCircles() {
        assertEquals(Boundary2D.WholePlane,frame(0.0,0.0).boundary)
        assertEquals(Boundary2D.None(false),frame(0.0,4.0).boundary)
        assertEquals(Boundary2D.None(true),frame(.5,-1.0).boundary)
        assertEquals(Boundary2D.Circle(0.0),frame(1.0,0.0).boundary)
        assertFalse(frame(.01,12.0).circleVisible);assertTrue(frame(1.0,4.0).circleVisible)
    }
    @Test fun boundaryProbeIsActualAndNotAnExtraTrainingSample() {
        val f=frame(.5,2.0);assertEquals(8,f.samples.size);assertEquals(Vec3(2.0,0.0,2.0),f.probe!!.lifted);assertTrue(f.probe.positive)
    }
    @Test fun transferUsesCurrentRadiiAndSnapshotIsDefensive() {
        val d=catalog().datasets.getValue("MAP_TRANSFER");val f=MappingPresenter.present(d.points2(),d.labels,1.0,1.0)
        assertEquals(4,f.correct);assertEquals(2,MappingPresenter.present(d.points2(),d.labels,1.0,4.0).correct)
        try { (f.samples as MutableList).clear();fail("Mutable result") } catch(_:UnsupportedOperationException) {}
    }
}
