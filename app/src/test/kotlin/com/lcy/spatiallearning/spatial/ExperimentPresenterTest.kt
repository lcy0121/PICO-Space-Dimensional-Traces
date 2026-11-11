package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test

class ExperimentPresenterTest {
    private val c=catalog();private val r=LearningReducer(c)
    @Test fun hubHasNoExperimentObjects() {
        val f=ExperimentPresenter.present(c,r.initial());assertTrue(f.samples.isEmpty());assertNull(f.plane)
    }
    @Test fun nativeFrameUsesCurrentDatasetAndActualPlane() {
        val s=r.reduce(r.initial(),LearningAction.Enter(LessonId.PROJECTION,"projection.orientation"))
        val f=ExperimentPresenter.present(c,s)
        assertEquals(8,f.samples.size);assertEquals(10.0/14.0,f.retainedRatio!!,1e-10);assertEquals(4.0,f.mse!!,1e-10)
        assertEquals(90.0,f.plane!!.pitch,1e-9)
        assertTrue(f.samples.all { it.position.norm()<1.5 })
    }
    @Test fun observingChangesOnlyTheDisplayRoot() {
        val s=r.reduce(r.initial(),LearningAction.Enter(LessonId.PROJECTION,"projection.orientation"))
        val a=ExperimentPresenter.present(c,s);val b=ExperimentPresenter.present(c,r.reduce(s,LearningAction.Observe(30.0,20.0)))
        assertEquals(a.samples,b.samples);assertEquals(a.plane,b.plane);assertEquals(a.mse,b.mse);assertNotEquals(a.observation,b.observation)
    }
    @Test fun mappingHeightIsActuallyLinkedToTheFeature() {
        var s=r.reduce(r.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.separate"))
        val lifted=ExperimentPresenter.present(c,s)
        s=r.reduce(s,LearningAction.SetParameters(Parameters(amount=0.0,height=12.0)))
        val flat=ExperimentPresenter.present(c,s)
        assertEquals(2,lifted.samples.map { it.position.y }.distinct().size)
        assertEquals(1,flat.samples.map { it.position.y }.distinct().size)
        assertTrue(flat.samples.all { it.position.isFinite() });assertTrue(flat.plane!!.position.norm()<2.0)
    }
    @Test fun planeAnglesRoundTripForObliqueAndAxisNormals() {
        for(yaw in listOf(-180.0,-47.0,0.0,73.0,180.0)) for(pitch in listOf(-90.0,-31.0,0.0,42.0,90.0)) {
            val b=ExperimentPresenter.plane(yaw,pitch);val a=ExperimentPresenter.angles(b)
            val copy=ExperimentPresenter.plane(a.first,a.second)
            assertEquals(1.0,kotlin.math.abs(b.u.cross(b.v).dot(copy.u.cross(copy.v))),1e-10)
        }
    }
}
