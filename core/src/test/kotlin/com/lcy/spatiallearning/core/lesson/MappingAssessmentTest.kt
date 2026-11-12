package com.lcy.spatiallearning.core.lesson
import com.lcy.spatiallearning.core.math.*
import org.junit.Assert.*
import org.junit.Test
class MappingAssessmentTest {
 private val points=listOf(Vec2(1.0,0.0),Vec2(3.0,0.0));private val labels=listOf(false,true)
 @Test fun separatesActualSamplesAndReportsMismatchFraction() { assertEquals(AssessmentResult.Correct,assessMappingSeparation(points,labels,1.0,4.0));assertEquals(.5,(assessMappingSeparation(points,labels,0.0,4.0) as AssessmentResult.TryAgain).normalizedGap!!,0.0) }
 @Test fun exactEqualityIsPositiveAndNoToleranceChangesClass() { assertEquals(AssessmentResult.Correct,assessMappingSeparation(points,labels,1.0,9.0));assertTrue(assessMappingSeparation(points,labels,1.0,9.0000000001) is AssessmentResult.TryAgain);assertTrue(assessMappingSeparation(points,labels,1.0,1.0) is AssessmentResult.TryAgain) }
 @Test fun transferCannotReuseOldHeight() { val p=listOf(Vec2(.5,0.0),Vec2(1.5,0.0));assertEquals(AssessmentResult.Correct,assessMappingSeparation(p,labels,1.0,1.0));assertTrue(assessMappingSeparation(p,labels,1.0,4.0) is AssessmentResult.TryAgain) }
 @Test fun degeneratePlaneDoesNotAutomaticallyPassMixedLabels() { for(h in listOf(-1.0,0.0,4.0)) assertTrue(assessMappingSeparation(points,labels,0.0,h) is AssessmentResult.TryAgain) }
 @Test fun badShapesAndParametersAreExplicitInvalidInput() { for(r in listOf(assessMappingSeparation(emptyList(),emptyList(),1.0,1.0),assessMappingSeparation(points,listOf(true),1.0,1.0),assessMappingSeparation(points,labels,Double.NaN,1.0))) assertTrue(r is AssessmentResult.InvalidInput) }
}
