package com.lcy.spatiallearning.feature.distance

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.AssessmentResult
import com.lcy.spatiallearning.core.math.KnnSettings
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.spatial.traceLegs
import com.lcy.spatiallearning.spatial.ExperimentPresenter
import com.lcy.spatiallearning.state.*
import kotlinx.serialization.json.*
import org.junit.Assert.*
import org.junit.Test

class DistanceStateTest {
    private val reducer=LearningReducer(catalog())
    private val codec=ProgressCodec(reducer)
    private fun enter(step: String) = reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.DISTANCE,"distance.$step"))
    private fun frame(s: LearningState) = ExperimentPresenter.present(reducer.catalog,s).distance!!

    @Test fun instrumentTraceHonorsBlindPredictionAndUsesActualMetricNeighbors() {
        var state = enter("entry")
        fun traces() = ExperimentPresenter.present(reducer.catalog,state).traceLegs()
        assertTrue(traces().isEmpty())
        state = reducer.reduce(state,LearningAction.SelectAnswer("A"))
        assertTrue(traces().isEmpty())
        state = enter("scale")
        val p = state.lessons.getValue(LessonId.DISTANCE).parameters
        state = reducer.reduce(state,LearningAction.SetParameters(p.copy(knn=KnnSettings(3,.5))))
        val f = frame(state)
        assertEquals("与原尺度相比：A2、A3 入选，B1、B2 退出。", f.scaleComparison())
        assertEquals(f.result.neighbors.map { f.metricPoint(it.beacon.position).x }, traces().map { it.to.x })
        val original = traces()
        state = reducer.reduce(state,LearningAction.Observe(25.0,10.0))
        assertEquals(original,traces())
        assertNull(f.copy(revealed=false).scaleComparison())
    }

    @Test fun unseenQueryRequiresSubmittedPredictionAndRecordsAssistance() {
        var s=enter("transfer")
        assertFalse(frame(s).revealed)
        s=reducer.reduce(s,LearningAction.Check)
        assertFalse(frame(s).revealed)
        s=reducer.reduce(s,LearningAction.SelectAnswer("B"))
        assertFalse(frame(s).revealed)
        s=reducer.reduce(s,LearningAction.Check)
        assertTrue(frame(s).revealed)
        s=reducer.reduce(s,LearningAction.Retry)
        assertFalse(frame(s).revealed)
        s=reducer.reduce(s,LearningAction.SelectAnswer("A"))
        s=reducer.reduce(s,LearningAction.Check)
        val result=s.lessons.getValue(LessonId.DISTANCE).exercises.getValue("distance.new_query")
        assertTrue(result.afterExplanationCorrect); assertFalse(result.independentCorrect)
    }

    @Test fun observationCannotChangeVotesAndScaleExerciseRequiresTheOperation() {
        var s=enter("scale")
        s=reducer.reduce(s,LearningAction.SelectAnswer("metric"))
        s=reducer.reduce(s,LearningAction.Check)
        assertTrue(s.feedback is AssessmentResult.TryAgain)
        val parameters=s.lessons.getValue(LessonId.DISTANCE).parameters
        val invalid=reducer.reduce(s,LearningAction.SetParameters(parameters.copy(knn=KnnSettings(2,1.0))))
        assertEquals(s.lessons,invalid.lessons)
        s=reducer.reduce(s,LearningAction.SetParameters(parameters.copy(knn=KnnSettings(3,.5))))
        val observed=reducer.reduce(s,LearningAction.Observe(-50.0,20.0))
        assertEquals(frame(s).result.neighbors,frame(observed).result.neighbors)
        assertEquals(s.revision,observed.revision)
        s=reducer.reduce(observed,LearningAction.Check)
        assertEquals(AssessmentResult.Correct,s.feedback)
        val restored=codec.decode(codec.encode(SavedProgress.from(s))) as DecodedProgress.Ready
        assertEquals(s.lessons,restored.progress.state.lessons)
        assertEquals("A",frame(reducer.reduce(restored.progress.state,LearningAction.Continue())).result.prediction)
    }

    @Test fun actualTwoLessonV3LayoutMigratesWithoutDamageNotice() {
        val s=reducer.reduce(reducer.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.transfer"))
        val current=Json.parseToJsonElement(codec.encode(SavedProgress.from(s)).decodeToString()).jsonObject
        val old=JsonObject(current + mapOf("schemaVersion" to JsonPrimitive(3),
            "settings" to JsonObject(current.getValue("settings").jsonObject - "musicEnabled" - "autoNarrate" +
                ("levels" to JsonArray(listOf(1,2,3).map(::JsonPrimitive)))),
            "lessons" to JsonObject(current.getValue("lessons").jsonObject - "DISTANCE")))
        val restored=codec.decode(old.toString().encodeToByteArray()) as DecodedProgress.Ready
        assertEquals(listOf("MIGRATED_V3"),restored.notices)
        assertEquals(s.lessons,restored.progress.state.lessons)
        assertEquals(LessonId.MAPPING,restored.progress.state.lastLesson)
    }
}
