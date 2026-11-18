package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.state.LearningStatus
import org.junit.Assert.*
import org.junit.Test

class ExitPromptTest {
    @Test fun protectedUnknownOrUnreadableProgressDoesNotTrapTheUser() {
        val p=exitPrompt(LearningStatus.Blocked("future or unreadable original"),0)
        assertTrue(p.enabled);assertTrue(p.message.contains("原始存档"))
    }
    @Test fun acknowledgedStateCanLeaveWithoutAnotherWrite() {
        val p=exitPrompt(LearningStatus.Ready(emptyList()),0)
        assertTrue(p.enabled);assertTrue(p.message.contains("已保存在本机"))
    }
    @Test fun pendingCommitMustFinishBeforeLeaving() {
        assertFalse(exitPrompt(LearningStatus.Ready(emptyList()),1).enabled)
    }
    @Test fun failedSaveIsExplainedInsteadOfClaimingEverythingWasSaved() {
        val p=exitPrompt(LearningStatus.Ready(emptyList(),"disk error"),0)
        assertTrue(p.enabled);assertTrue(p.message.contains("保存失败"))
    }
}
