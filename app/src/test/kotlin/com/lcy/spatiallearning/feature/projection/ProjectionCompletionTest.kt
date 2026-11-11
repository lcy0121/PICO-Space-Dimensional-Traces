package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class ProjectionCompletionTest {
    private val c=catalog();private val r=LearningReducer(c)
    @Test fun browsingAndReadingExplanationsNeverCompleteAnyCoreCheck() {
        var s=r.initial()
        for(step in c.lessons.getValue(LessonId.PROJECTION).steps) {
            s=r.reduce(s,LearningAction.Enter(LessonId.PROJECTION,step.id))
            if(step.exerciseId!=null) s=r.reduce(s,LearningAction.Explain)
        }
        val summary=projectionCompletion(c,s)
        assertEquals(4,summary.checks.size);assertFalse(summary.completed)
        assertTrue(summary.checks.all { !it.progress.solved && it.progress.explanationViewed })
    }
    @Test fun optionalAnswerDoesNotReplaceTheFourCoreChecks() {
        var s=r.reduce(r.initial(),LearningAction.Enter(LessonId.PROJECTION,"projection.optional_zero"))
        s=r.reduce(s,LearningAction.SelectAnswer("undefined"));s=r.reduce(s,LearningAction.Check)
        assertTrue(s.lessons.getValue(LessonId.PROJECTION).exercises.getValue("projection.zero_variance").solved)
        val summary=projectionCompletion(c,s);assertFalse(summary.completed)
        assertFalse(summary.checks.any { it.id=="projection.zero_variance" })
    }
    @Test fun completionKeepsIndependentHintedAndExplanationHistoryWithoutClaimingMastery() {
        val core=c.lessons.getValue(LessonId.PROJECTION).steps.filter { !it.optional }.mapNotNull { it.exerciseId }
        val history=core.mapIndexed { i,id-> id to ExerciseProgress(solved=true,attempts=i+1,hintsUsed=if(i==1) 1 else 0,
            explanationViewed=i==2,independentCorrect=i==0,afterExplanationCorrect=i==2) }.toMap()
        val s=r.initial();val old=s.lessons.getValue(LessonId.PROJECTION)
        val summary=projectionCompletion(c,s.copy(lessons=s.lessons+(LessonId.PROJECTION to old.copy(exercises=history))))
        assertTrue(summary.completed);assertEquals(core,summary.checks.map { it.id })
        assertTrue(summary.checks[0].progress.independentCorrect);assertEquals(1,summary.checks[1].progress.hintsUsed)
        assertTrue(summary.checks[2].progress.afterExplanationCorrect)
    }
}
