package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.spatial.InputStatus
import com.lcy.spatiallearning.state.LearningStatus

internal data class SaveNotice(val saving: Boolean, val error: String?)
internal fun InputStatus.toSaveNotice() = SaveNotice(pending > 0, error)

data class ExitPrompt(val enabled: Boolean,val message: String)
fun exitPrompt(storage: LearningStatus,saving: Boolean): ExitPrompt = ExitPrompt(!saving,when(storage) {
    is LearningStatus.Blocked -> "已保留原始存档。"
    is LearningStatus.Ready -> if(storage.saveError!=null)
        "最近一次修改保存失败。上次保存的进度仍在本机。"
        else "进度已保存在本机。"
    LearningStatus.Loading -> "正在读取本机进度。"
})
