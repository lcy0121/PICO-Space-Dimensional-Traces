package com.lcy.spatiallearning.feature.mapping
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test
class MappingCompletionTest {
 private val c=catalog();private val r=LearningReducer(c)
 @Test fun emptyOrBrowsedOnlyDoesNotCompleteCoreChecks() { val s=r.reduce(r.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.debrief"));val f=mappingCompletion(c,s);assertEquals(4,f.checks.size);assertFalse(f.completed) }
 @Test fun actualSolvedCoreChecksPreserveTheirHelpProvenance() { val s=r.initial();val old=s.lessons.getValue(LessonId.MAPPING);val history=c.lessons.getValue(LessonId.MAPPING).steps.mapNotNull { it.exerciseId }.associateWith { ExerciseProgress(solved=true,hintsUsed=1) };val f=mappingCompletion(c,s.copy(lessons=s.lessons+(LessonId.MAPPING to old.copy(exercises=history))));assertTrue(f.completed);assertEquals(4,f.checks.size);assertTrue(f.checks.all { it.progress.hintsUsed==1 && !it.progress.independentCorrect }) }
 @Test fun explanationAndOptionalArchiveCannotReplaceAnUnsolvedCoreQuestion() { val s=r.initial();val p=s.lessons.getValue(LessonId.MAPPING);val h=mapOf("mapping.representation" to ExerciseProgress(explanationViewed=true));val f=mappingCompletion(c,s.copy(lessons=s.lessons+(LessonId.MAPPING to p.copy(exercises=h)),clues=mapOf("mapping.annotation_01" to true)));assertFalse(f.completed) }
}
