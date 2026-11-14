package com.lcy.spatiallearning.core.lesson

import org.junit.Assert.*
import org.junit.Test

class ArchiveRulesTest {
    private val expected=mapOf("coordinates" to "position","basis" to "reconstruction","source" to "comparison")
    @Test fun completeMatchingAcceptsEitherSelectionOrder() {
        assertEquals(ArchiveMatchResult.Matched,assessArchiveMatches(expected,expected))
        assertEquals(ArchiveMatchResult.Matched,assessArchiveMatches(expected,expected.entries.reversed().associate { it.toPair() }))
    }
    @Test fun incompleteAndIncorrectRowsAreIdentifiedRatherThanGranted() {
        val partial=assessArchiveMatches(expected,mapOf("coordinates" to "position")) as ArchiveMatchResult.Incomplete
        assertEquals(setOf("basis","source"),partial.rows)
        val wrong=assessArchiveMatches(expected,mapOf("coordinates" to "reconstruction","basis" to "position","source" to "comparison")) as ArchiveMatchResult.Mismatch
        assertEquals(setOf("coordinates","basis"),wrong.rows)
        assertTrue(assessArchiveMatches(expected,expected.mapValues { "position" }) is ArchiveMatchResult.Mismatch)
    }
    @Test fun foreignRowsUnknownOptionsAndEmptyRulesCannotPass() {
        assertEquals(ArchiveMatchResult.InvalidSelection,assessArchiveMatches(expected,expected+("foreign" to "position")))
        assertEquals(ArchiveMatchResult.InvalidSelection,assessArchiveMatches(expected,expected+("basis" to "unknown")))
        assertEquals(ArchiveMatchResult.InvalidSelection,assessArchiveMatches(emptyMap(),emptyMap()))
    }
    @Test fun returnedFeedbackDoesNotChangeWithCallerSelection() {
        val selected=mutableMapOf("coordinates" to "position")
        val result=assessArchiveMatches(expected,selected) as ArchiveMatchResult.Incomplete
        selected.putAll(expected)
        assertEquals(setOf("basis","source"),result.rows)
    }
    @Test fun endingNeedsEveryNamedFragmentNotJustACountOrCourseScore() {
        val required=setOf("projection.annotation_01","mapping.annotation_01")
        assertFalse(archiveComplete(required,emptySet()))
        assertFalse(archiveComplete(required,setOf("projection.annotation_01","unrelated")))
        assertTrue(archiveComplete(required,required.reversed().toSet()))
        assertFalse(archiveComplete(emptySet(),emptySet()))
    }
}
