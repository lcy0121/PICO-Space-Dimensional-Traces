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
        assertEquals(a.samples,b.samples);assertEquals(a.plane,b.plane);assertEquals(a.mse,b.mse);assertEquals(a,b)
    }
    @Test fun allStepsKeepTheirGeometryInputsWhenOnlyTheViewTurns() {
        for ((id, lesson) in c.lessons) for (step in lesson.steps) {
            val start = r.reduce(r.initial(), LearningAction.Enter(id, step.id))
            val input = start.experimentInputs(c)
            assertEquals(step, input?.step)
            val frame = ExperimentPresenter.present(c, start)
            for ((yaw, pitch) in listOf(15.0 to 0.0, -60.0 to -35.0, 60.0 to 35.0)) {
                val turned = r.reduce(start, LearningAction.Observe(yaw, pitch))
                assertNotEquals(start.observation, turned.observation)
                assertEquals(input, turned.experimentInputs(c))
                assertEquals(frame.traceLegs(), ExperimentPresenter.present(c, turned).traceLegs())
            }
        }
    }

    @Test fun geometryInputsTrackSelectionReferenceAndBlindReveals() {
        val projection = r.reduce(r.initial(), LearningAction.Enter(LessonId.PROJECTION,"projection.orientation"))
        val p = projection.experimentInputs(c)
        assertNotEquals(p, r.reduce(projection, LearningAction.InspectSample(1)).experimentInputs(c))
        assertNotEquals(p, r.reduce(projection, LearningAction.PreviewPca(true)).experimentInputs(c))
        val blind = r.reduce(r.initial(), LearningAction.Enter(LessonId.DISTANCE))
        assertNotEquals(blind.experimentInputs(c), r.reduce(blind, LearningAction.Explain).experimentInputs(c))
    }

    @Test fun pcaReferenceSurvivesInspectionAndPlaneChangesButTracksTheDataset() {
        val math = ExperimentMath()
        val initial = r.reduce(r.initial(), LearningAction.Enter(LessonId.PROJECTION,"projection.orientation")).experimentInputs(c)!!
        fun frame(input: ExperimentInputs) = ExperimentPresenter.present(c, input, math).projection!!
        val base = frame(initial)
        val next = frame(initial.copy(parameters = Parameters(basis("YZ")),
            projection = initial.projection.copy(sample = 1, previewPca = true)))
        assertSame(base.pca, next.pca)
        assertSame(base.pcaProjection, next.displayed)
        assertNotEquals(base.manual, next.manual)
        assertEquals(1, next.inspected.index)
        val other = c.lessons.getValue(initial.lesson).steps.first { it.datasetId != initial.step.datasetId }
        val changed = frame(initial.copy(step = other))
        assertNotSame(base.pca, changed.pca)
        assertEquals(fitPca(c.datasets.getValue(other.datasetId).points3()), changed.pca)
    }

    @Test fun distanceRankingTracksDataQueryAndSettingsIndependentlyOfFocusOrReveal() {
        val math = ExperimentMath()
        val start = r.reduce(r.initial(), LearningAction.Enter(LessonId.DISTANCE)).experimentInputs(c)!!
        fun frame(input: ExperimentInputs) = ExperimentPresenter.present(c, input, math).distance!!
        val a = frame(start)
        val b = frame(start.copy(distance = start.distance.copy(sample = 1, revealed = true)))
        assertSame(a.result, b.result)
        assertTrue(b.revealed)
        assertEquals(1, b.focus)
        val data = c.datasets.getValue(start.step.datasetId)
        val other = data.copy(labels = data.labels.map { !it })
        val query = Vec2(a.query.x + .1, a.query.y + .2)
        val settings = KnnSettings(3, .75)
        for ((dataset, q, params) in listOf(Triple(data, query, a.settings), Triple(data, query, settings),
                Triple(other, query, settings), Triple(other, query, settings.copy(k = 5)),
                Triple(other, query, KnnSettings(5, 1.5)))) {
            val ranking = math.ranking(dataset, q, params)
            assertEquals(classifyNeighbors(dataset.beacons(), q, params), ranking.result)
            assertSame(ranking, math.ranking(dataset, q, params))
        }
    }

    @Test fun mappingHeightIsActuallyLinkedToTheFeature() {
        var s=r.reduce(r.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.separate"))
        s=r.reduce(s,LearningAction.SetParameters(Parameters(amount=1.0,height=4.0)))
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
