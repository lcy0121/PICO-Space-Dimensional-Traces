package com.lcy.spatiallearning.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.*
import androidx.compose.ui.state.ToggleableState
import com.lcy.spatiallearning.spatial.InputIntent
import com.lcy.spatiallearning.state.LearningAction
import com.pico.spatial.ui.design.Switch

@Composable fun SettingsPanel(view: LearningView) {
    var confirmClear by remember { mutableStateOf(false) }
    Panel(header={Heading("设置与进度");CloseWindow("关闭设置",LearningWindows.SETTINGS);StorageNotice(view)}) {
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
            Body("减少动态")
            SettingSwitch("减少动态开关",view.state.settings.reducedMotion,view.enabled) { view.send(InputIntent.Configure(reducedMotion=it)) }
        }
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
            Body("声音")
            SettingSwitch("声音开关",view.state.settings.audioEnabled,view.enabled) { view.send(InputIntent.Configure(audio=it)) }
        }
        Caption("设置自动保存在本机。当前没有自动镜头或动画，音频内容尚未开放。关闭声音不会隐藏讲解。")
        Body("本机学习记录")
        view.service.reducer.catalog.lessons.values.filter { it.available }.forEach { lesson ->
            val p=view.state.lessons.getValue(lesson.id)
            Caption("${lesson.title}：浏览 ${p.visited.size} 步，通过 ${p.exercises.values.count { it.solved }} 道自检")
        }
        if(confirmClear) {
            Body("清空全部学习进度、线索和设置？此操作无法撤销。")
            Row(horizontalArrangement=Arrangement.spacedBy(14.dp)) {
                Action("取消清空") { confirmClear=false }
                Action("确认清空全部",view.enabled) { view.send(InputIntent.Act(LearningAction.ClearAll));confirmClear=false }
            }
        } else Action("清空全部进度",view.enabled) { confirmClear=true }
        Caption("重置当前实验只复位参数；清空全部会移除所有专题记录。")
    }
}

@Composable private fun SettingSwitch(label: String,checked: Boolean,enabled: Boolean,onChanged: (Boolean)->Unit) {
    // Native Switch owns pointer/hover/haptics; the wrapper exposes a stable labelled accessibility node.
    Box(Modifier.clearAndSetSemantics {
        role=Role.Switch;contentDescription=label
        toggleableState=if(checked) ToggleableState.On else ToggleableState.Off
        if(!enabled) disabled()
        onClick { if(enabled) { onChanged(!checked);true } else false }
    }) {
        Switch(modifier=Modifier.heightIn(min=54.dp),checked=checked,onCheckedChange=onChanged,enabled=enabled)
    }
}
