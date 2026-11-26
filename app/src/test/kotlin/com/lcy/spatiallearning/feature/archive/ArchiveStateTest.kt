package com.lcy.spatiallearning.feature.archive

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.data.*
import com.lcy.spatiallearning.state.*
import org.junit.Assert.*
import org.junit.Test

class ArchiveStateTest {
    private val c=catalog()
    private val r=LearningReducer(c)
    private val projection="projection.annotation_01"
    private val mapping="mapping.annotation_01"
    private fun apply(s: LearningState,vararg a: LearningAction)=a.fold(s,r::reduce)
    private fun solve(s: LearningState,id: String): LearningState {
        var next=r.reduce(s,LearningAction.OpenArchiveClue(id))
        for(row in c.archive.fragments.getValue(id).rows) next=r.reduce(next,LearningAction.MatchArchive(id,row.id,row.optionId))
        return r.reduce(next,LearningAction.CheckArchive(id))
    }
    @Test fun eitherFragmentOrderUnlocksTheSameEndingWithoutAnyCourseAnswers() {
        for(order in listOf(listOf(projection,mapping),listOf(mapping,projection))) {
            var s=r.initial()
            for(id in order) s=solve(s,id)
            assertTrue(archiveComplete(c.archive.fragments.keys,s.clues.keys))
            assertEquals(setOf(projection,mapping),s.clues.keys)
            assertTrue(s.clues.values.none { it })
            assertTrue(s.lessons.values.all { it.visited.isEmpty() && it.exercises.isEmpty() })
            val revision=s.revision;s=solve(s,order.last());assertEquals(revision,s.revision)
        }
    }
    @Test fun incompleteAndWrongMatchesDoNotCollectButGiveFocusedFeedback() {
        var s=apply(r.initial(),LearningAction.OpenArchiveClue(projection),LearningAction.CheckArchive(projection))
        assertTrue(s.archive.result is ArchiveMatchResult.Incomplete);assertTrue(s.clues.isEmpty())
        val rows=c.archive.fragments.getValue(projection).rows
        for(row in rows) s=r.reduce(s,LearningAction.MatchArchive(projection,row.id,rows.first().optionId))
        s=r.reduce(s,LearningAction.CheckArchive(projection))
        assertTrue(s.archive.result is ArchiveMatchResult.Mismatch);assertTrue(s.clues.isEmpty());assertEquals(0,s.revision)
    }
    @Test fun hintsAndDirectViewingAreAvailableAndNeverGrantMathSuccess() {
        var s=apply(r.initial(),LearningAction.OpenArchiveClue(mapping),LearningAction.HintArchive(mapping))
        assertEquals(1,s.archive.hintsUsed);assertTrue(s.clues.isEmpty())
        s=r.reduce(s,LearningAction.DiscoverClue(mapping,true));assertTrue(s.clues.getValue(mapping))
        val revision=s.revision;s=r.reduce(s,LearningAction.DiscoverClue(mapping,true));assertEquals(revision,s.revision)
        s=solve(s,mapping);assertTrue(s.clues.getValue(mapping)) // Viewing provenance cannot be erased by later solving.
        assertTrue(s.lessons.values.all { it.exercises.isEmpty() })
    }
    @Test fun staleForeignAndBypassActionsCannotCollectOrCorruptSelection() {
        var s=r.reduce(r.initial(),LearningAction.OpenArchiveClue(mapping))
        val a=s.archive
        s=r.reduce(s,LearningAction.MatchArchive(projection,"coordinates","position"));assertEquals(a,s.archive)
        s=r.reduce(s,LearningAction.MatchArchive(mapping,"unknown","unknown"));assertEquals(a,s.archive)
        s=r.reduce(s,LearningAction.CheckArchive(projection));assertTrue(s.clues.isEmpty())
        s=r.reduce(s,LearningAction.DiscoverClue(projection));assertTrue(s.clues.isEmpty())
        s=r.reduce(s,LearningAction.DiscoverClue("unknown",true));assertTrue(s.clues.isEmpty())
    }
    @Test fun resettingSwitchingAndReturningKeepFragmentsAndFreeEntry() {
        var s=solve(r.initial(),projection)
        s=apply(s,LearningAction.Enter(LessonId.MAPPING,"mapping.separate"),LearningAction.ResetExperiment,LearningAction.ReturnHub)
        assertEquals(mapOf(projection to false),s.clues);assertNull(s.archive.clueId)
        s=r.reduce(s,LearningAction.Enter(LessonId.PROJECTION,"projection.debrief"));assertEquals(LessonId.PROJECTION,s.currentLesson)
        s=r.reduce(s,LearningAction.ClearAll);assertTrue(s.clues.isEmpty());assertNull(s.archive.clueId)
    }
    @Test fun schemaTwoRoundTripKeepsFragmentsButDropsTemporaryMatchingAndRoute() {
        val s=apply(solve(r.initial(),projection),LearningAction.OpenArchiveClue(mapping),LearningAction.HintArchive(mapping))
        val codec=ProgressCodec(r);val bytes=codec.encode(SavedProgress.from(s))
        assertTrue(bytes.toString(Charsets.UTF_8).contains("\"schemaVersion\":4"))
        val restored=(codec.decode(bytes) as DecodedProgress.Ready).progress.state
        assertEquals(s.clues,restored.clues);assertNull(restored.archive.clueId);assertNull(restored.currentLesson)
        assertEquals(0,restored.archive.hintsUsed)
    }
    @Test fun invalidArchiveActionsCannotOverwriteMathematicalFeedback() {
        val original=apply(r.initial(),LearningAction.Enter(LessonId.PROJECTION,"projection.overlap"),LearningAction.Check)
        assertNotNull(original.feedback)
        val bad=r.reduce(original,LearningAction.DiscoverClue("foreign",true))
        assertEquals(original.feedback,bad.feedback)
        assertEquals(original.lessons,bad.lessons)
    }
    @Test fun endingNeedsBothFragmentsAndOpeningTheDirectoryClearsItsTransientRoute() {
        var s=r.reduce(r.initial(),LearningAction.ReadArchiveEnding)
        assertFalse(s.archive.showEnding)
        s=apply(solve(solve(s,projection),mapping),LearningAction.ReadArchiveEnding)
        assertTrue(s.archive.showEnding)
        s=r.reduce(s,LearningAction.OpenArchiveClue())
        assertFalse(s.archive.showEnding);assertEquals(2,s.clues.size)
    }
    @Test fun aDelayedDirectViewCannotCollectAnotherFragmentOrUpgradeItsSource() {
        var s=solve(r.initial(),projection)
        s=r.reduce(s,LearningAction.OpenArchiveClue(mapping))
        val before=s
        s=r.reduce(s,LearningAction.DiscoverClue(projection,true))
        assertEquals(before,s)
        s=r.reduce(s,LearningAction.OpenArchiveClue())
        assertEquals(s,r.reduce(s,LearningAction.DiscoverClue(mapping,true)))
        s=r.reduce(s,LearningAction.Enter(LessonId.MAPPING))
        assertEquals(s,r.reduce(s,LearningAction.DiscoverClue(projection,true)))
        assertFalse(s.clues.getValue(projection))
    }
    @Test fun collectedFragmentCanBePracticedAgainWithoutAnotherPersistentCollection() {
        var s=solve(r.initial(),projection);val revision=s.revision
        s=r.reduce(s,LearningAction.ReviewArchive(projection));assertTrue(s.archive.review)
        s=r.reduce(s,LearningAction.CheckArchive(projection));assertFalse(s.archive.review);assertEquals(revision,s.revision)
        s=r.reduce(s,LearningAction.DiscoverClue(projection,true));val viewedRevision=s.revision
        s=apply(s,LearningAction.ReviewArchive(projection),LearningAction.DiscoverClue(projection,true))
        assertFalse(s.archive.review);assertEquals(viewedRevision,s.revision)
    }
    @Test fun bothHintsCanBeRevisitedWithoutPersistingOrCollecting() {
        var s=r.reduce(r.initial(),LearningAction.OpenArchiveClue(projection))
        for(level in listOf(1,2,1,2)) {
            s=r.reduce(s,LearningAction.HintArchive(projection));assertEquals(level,s.archive.hintsUsed)
            assertEquals(0L,s.revision);assertTrue(s.clues.isEmpty())
        }
    }
    @Test fun openingDirectoryOrFragmentAloneDoesNotCollectOrTouchMath() {
        val s=r.reduce(r.initial(),LearningAction.Enter(LessonId.MAPPING,"mapping.transfer"))
        val opened=r.reduce(s,LearningAction.OpenArchiveClue(projection))
        assertEquals(s.revision,opened.revision);assertEquals(s.lessons,opened.lessons);assertEquals(s.observation,opened.observation);assertTrue(opened.clues.isEmpty())
    }
}
