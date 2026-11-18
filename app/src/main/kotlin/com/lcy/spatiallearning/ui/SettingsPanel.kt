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
    Panel(bodyLabel="设置正文",footer={
        if(confirmClear) {
            Body("清空全部学习进度、线索和设置？此操作无法撤销。")
            Row(horizontalArrangement=Arrangement.spacedBy(14.dp)) {
                Action("取消清空") { confirmClear=false }
                Action("确认清空全部",view.enabled) { view.send(InputIntent.Act(LearningAction.ClearAll));confirmClear=false }
            }
        } else Action("清空全部进度",view.enabled) { confirmClear=true }
        Caption("重置当前实验只复位参数；清空全部会移除所有专题记录。")
    },header={Heading("设置与进度");CloseWindow("关闭设置",LearningWindows.SETTINGS);StorageNotice(view)}) {
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
            Body("减少动态")
            SettingSwitch("减少动态开关",view.state.settings.reducedMotion,view.enabled) { view.send(InputIntent.Configure(reducedMotion=it)) }
        }
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
            Body("声音")
            SettingSwitch("声音开关",view.state.settings.audioEnabled,view.enabled) { view.send(InputIntent.Configure(audio=it)) }
        }
        val mix=view.state.settings
        val active=view.enabled && mix.audioEnabled
        VolumeRow("环境音",mix.ambientLevel,active) { view.send(InputIntent.Configure(ambient=it)) }
        VolumeRow("反馈音",mix.cueLevel,active) { view.send(InputIntent.Configure(cue=it)) }
        VolumeRow("讲解旁白",mix.voiceLevel,active) { view.send(InputIntent.Configure(voice=it)) }
        Caption("音量为零时静音。在讲解窗口可朗读或重播当前文字。")
        Body("本机学习记录")
        view.service.reducer.catalog.lessons.values.filter { it.available }.forEach { lesson ->
            val p=view.state.lessons.getValue(lesson.id)
            Caption("${lesson.title}：浏览 ${p.visited.size} 步，通过 ${p.exercises.values.count { it.solved }} 道自检")
        }

    }
}

@Composable private fun VolumeRow(label: String,level: Int,enabled: Boolean,change: (Int)->Unit) {
    Row(horizontalArrangement=Arrangement.spacedBy(12.dp),verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
        Body("$label  ${level*25}%")
        Action("调低$label",enabled && level>0) { change(level-1) }
        Action("调高$label",enabled && level<4) { change(level+1) }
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
