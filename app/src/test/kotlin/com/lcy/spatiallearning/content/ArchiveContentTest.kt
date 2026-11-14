package com.lcy.spatiallearning.content

import org.junit.Assert.*
import org.junit.Test
import java.io.File

class ArchiveContentTest {
    private fun rejected(transform: (String)->String) {
        try {
            ContentRepository { name -> File(System.getProperty("content.dir"),name).readText().let { if(name=="archive.json") transform(it) else it } }.loadCatalog()
            fail("Invalid archive accepted")
        } catch(e: ContentException) { assertTrue(e.message!!.isNotBlank()) }
    }
    @Test fun shippedArchiveHasExactlyTheExistingCluesAndOptionalOwners() {
        val c=catalog();assertEquals(c.clues.keys,c.archive.fragments.keys)
        assertEquals(setOf(LessonId.PROJECTION,LessonId.MAPPING),c.archive.fragments.values.map { it.lesson }.toSet())
        assertTrue(c.archive.fragments.values.all { it.rows.size==3 && it.choices.size==3 && it.hints.size==2 })
    }
    @Test fun wrongVersionUnknownFieldsAndMissingFragmentsFailClosed() {
        rejected { it.replace("\"schemaVersion\": 1","\"schemaVersion\": 9") }
        rejected { it.replace("\"schemaVersion\": 1","\"schemaVersion\": 1, \"unexpected\": true") }
        rejected { it.replace("projection.annotation_01","foreign.annotation_01") }
    }
    @Test fun duplicateRowsUnknownSolutionsAndWrongLessonAreRejected() {
        rejected { it.replace("\"id\": \"basis\"","\"id\": \"coordinates\"") }
        rejected { it.replace("\"optionId\": \"position\"","\"optionId\": \"unknown\"") }
        rejected { it.replace("\"lesson\": \"PROJECTION\"","\"lesson\": \"MAPPING\"") }
    }
}
