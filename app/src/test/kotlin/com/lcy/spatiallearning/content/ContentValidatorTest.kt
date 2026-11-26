package com.lcy.spatiallearning.content

import org.junit.Assert.*
import org.junit.Test
import java.io.File

fun catalog() = ContentRepository { File(System.getProperty("content.dir"),it).readText() }.loadCatalog()
class ContentValidatorTest {
    private fun rejected(name: String,transform: (String)->String) {
        try { ContentRepository { file -> File(System.getProperty("content.dir"),file).readText().let { if(file==name) transform(it) else it } }.loadCatalog(); fail("Bad content accepted") }
        catch(e: ContentException) { assertTrue(e.message!!.isNotBlank()) }
    }
    @Test fun actualAssetsFormAClosedThreeLessonCatalog() {
        val c=catalog(); assertEquals(3,c.lessons.values.count { it.available });assertTrue(c.lessons.getValue(LessonId.DISTANCE).available)
        assertEquals(10,c.lessons.getValue(LessonId.PROJECTION).steps.size);assertEquals(7,c.lessons.getValue(LessonId.MAPPING).steps.size)
        assertEquals(6,c.lessons.getValue(LessonId.DISTANCE).steps.size);assertEquals(13,c.exercises.size);assertEquals(8,c.datasets.getValue("PROJ_BOX_B").points.size)
    }
    @Test fun invalidOptionalLabelsAreRejected() = rejected("datasets.json") { it.replace("\"dimension\": 3", "\"labels\": true, \"dimension\": 3") }
    @Test fun predictionMustUseLockedParametersAndMatchingAnswer() {
        rejected("exercises.json") { it.replace("\"correctChoice\": \"positive\"", "\"correctChoice\": \"negative\"") }
    }
    @Test fun duplicateIdsAreRejected() = rejected("datasets.json") { it.replace("PROJ_PLANE_A","PROJ_BOX_B") }
    @Test fun missingReferencesAreRejected() = rejected("lessons.json") { it.replace("PROJ_BOX_B","missing") }
    @Test fun unknownExerciseTypeIsRejected() = rejected("exercises.json") { it.replace("CHOICE","UNKNOWN") }
    @Test fun illegalRangesAreRejected() = rejected("lessons.json") { it.replace("\"amount\": 0,","\"amount\": 9,") }
    @Test fun damagedJsonIsRejected() = rejected("datasets.json") { it.dropLast(12) }
    @Test fun unknownFieldsAndVersionsAreRejected() {
        rejected("datasets.json") { it.replace("\"schemaVersion\": 1","\"schemaVersion\": 2") }
        rejected("datasets.json") { it.replace("\"schemaVersion\": 1","\"schemaVersion\": 1, \"extra\": true") }
    }
    @Test fun wrongDimensionsAndChoiceReferencesAreRejected() {
        rejected("datasets.json") { it.replace("\"dimension\": 3","\"dimension\": 2") }
        rejected("exercises.json") { it.replace("\"correctChoice\": \"lost\"","\"correctChoice\": \"missing\"") }
    }
}
