package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.state.LearningStatus

data class ExitPrompt(val enabled: Boolean,val message: String)
fun exitPrompt(storage: LearningStatus,pending: Int): ExitPrompt = ExitPrompt(pending==0,when(storage) {
    is LearningStatus.Blocked -> "原始存档将保持不变。离开学习空间？"
    is LearningStatus.Ready -> if(storage.saveError!=null)
        "最近一次修改未确认保存，此前进度仍保留。仍要离开学习空间？"
        else "已确认的进度保留在本机。离开学习空间？"
    LearningStatus.Loading -> "进度仍在读取，尚未确认新的保存。离开后可重新进入。"
})
