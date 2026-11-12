package com.lcy.spatiallearning.feature.mapping
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.data.SavedProgress
import org.junit.Assert.*
import org.junit.Test
class MappingStateTest {
 private val r=LearningReducer(catalog())
 private fun enter()=r.reduce(r.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.separate"))
 @Test fun inspectionUsesTransientSharedStateWithoutAnswerOrSaveChange() { val s=enter();val n=r.reduce(s,LearningAction.InspectSample(7));assertEquals(7,n.mapping.sample);assertEquals(s.lessons,n.lessons);assertEquals(s.revision,n.revision);assertEquals(MappingInspection(),SavedProgress.from(n).state.mapping) }
 @Test fun invalidInspectionCannotChangeFocus() { val s=enter().copy(mapping=MappingInspection(3));val n=r.reduce(s,LearningAction.InspectSample(99));assertEquals(s.mapping,n.mapping) }
 @Test fun resetNavigationAndContinueClearInspectionButPreserveOtherLessonHistory() { for(a in listOf(LearningAction.ResetExperiment,LearningAction.ReturnHub,LearningAction.Continue(),LearningAction.Enter(LessonId.MAPPING,"mapping.transfer"))) { val s=enter().copy(mapping=MappingInspection(7));val n=r.reduce(s,a);assertEquals(MappingInspection(),n.mapping);assertEquals(s.lessons[LessonId.PROJECTION],n.lessons[LessonId.PROJECTION]) } }
 @Test fun parameterChangeObservationAndCheckShareOneClassifierAndHelpHistory() { var s=r.reduce(enter(),LearningAction.SelectAnswer("feature"));s=r.reduce(s,LearningAction.Hint);s=r.reduce(s,LearningAction.SetParameters(Parameters(amount=1.0,height=4.0)));val viewed=r.reduce(s,LearningAction.Observe(20.0,10.0));assertEquals(s.lessons,viewed.lessons);s=r.reduce(viewed,LearningAction.Check);val e=s.lessons.getValue(LessonId.MAPPING).exercises.getValue("mapping.separate");assertTrue(e.solved);assertFalse(e.independentCorrect);assertEquals(1,e.hintsUsed) }
}
