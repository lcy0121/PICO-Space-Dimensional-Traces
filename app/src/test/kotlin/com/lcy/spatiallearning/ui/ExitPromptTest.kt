package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.state.LearningStatus
import com.lcy.spatiallearning.spatial.InputStatus
import org.junit.Assert.*
import org.junit.Test

class ExitPromptTest {
    @Test fun queueDepthOnlyChangesTheNoticeAtBusyBoundariesOrOnError() {
        val storage = LearningStatus.Ready(emptyList())
        val busy = InputStatus(1).toSaveNotice()
        assertEquals(busy, InputStatus(250).toSaveNotice())
        assertFalse(exitPrompt(storage, busy.saving).enabled)
        assertTrue(exitPrompt(storage, InputStatus(0).toSaveNotice().saving).enabled)
        val failure = InputStatus(1, "disk error").toSaveNotice()
        assertNotEquals(busy, failure)
        assertEquals("disk error", failure.error)
        assertNotEquals(failure, InputStatus(0, "disk error").toSaveNotice())
    }

    @Test fun protectedUnknownOrUnreadableProgressDoesNotTrapTheUser() {
        val p=exitPrompt(LearningStatus.Blocked("future or unreadable original"),saving = false)
        assertTrue(p.enabled);assertTrue(p.message.contains("原始存档"))
    }
    @Test fun acknowledgedStateCanLeaveWithoutAnotherWrite() {
        val p=exitPrompt(LearningStatus.Ready(emptyList()),saving = false)
        assertTrue(p.enabled);assertTrue(p.message.contains("已保存在本机"))
    }
    @Test fun pendingCommitMustFinishBeforeLeaving() {
        assertFalse(exitPrompt(LearningStatus.Ready(emptyList()),saving = true).enabled)
    }
    @Test fun failedSaveIsExplainedInsteadOfClaimingEverythingWasSaved() {
        val p=exitPrompt(LearningStatus.Ready(emptyList(),"disk error"),saving = false)
        assertTrue(p.enabled);assertTrue(p.message.contains("保存失败"))
    }
}
