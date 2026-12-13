package com.lcy.spatiallearning.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.*
import androidx.compose.ui.state.ToggleableState
import com.lcy.spatiallearning.spatial.InputIntent
import com.lcy.spatiallearning.state.LearningAction
import com.lcy.spatiallearning.state.LearningStatus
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
        val mix=view.state.settings
        val active=view.enabled && mix.audioEnabled
        Option("声音",mix.audioEnabled,view.enabled) { view.send(InputIntent.Configure(audio=it)) }
        Option("背景音乐",mix.musicEnabled,active) { view.send(InputIntent.Configure(music=it)) }
        VolumeRow("音乐",mix.musicLevel,active && mix.musicEnabled) { view.send(InputIntent.Configure(musicDelta=it)) }
        VolumeRow("反馈音",mix.cueLevel,active) { view.send(InputIntent.Configure(cueDelta=it)) }
        VolumeRow("讲解",mix.voiceLevel,active) { view.send(InputIntent.Configure(voiceDelta=it)) }
        Option("自动讲解",mix.autoNarrate,active && mix.voiceLevel>0) { view.send(InputIntent.Configure(autoNarrate=it)) }
        Option("减少动态",mix.reducedMotion,view.enabled) { view.send(InputIntent.Configure(reducedMotion=it)) }
        Caption("开启自动讲解后，进入新步骤时播放男声旁白。讲解时《静轨》会自动降低音量。")
        Body("本机学习记录")
        val notices=(view.storage as? LearningStatus.Ready)?.notices.orEmpty()
        if (notices.isNotEmpty() && notices.all { it.startsWith("MIGRATED_") }) {
            Caption("已迁移旧版学习进度。")
        }
        view.service.reducer.catalog.lessons.values.filter { it.available }.forEach { lesson ->
            val p=view.state.lessons.getValue(lesson.id)
            Caption("${lesson.title}：浏览 ${p.visited.size} 步，通过 ${p.exercises.values.count { it.solved }} 道自检")
        }

    }
}

@Composable private fun Option(label: String,checked: Boolean,enabled: Boolean,change: (Boolean)->Unit) {
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,
        verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
        Body(label)
        SettingSwitch(label+"开关",checked,enabled,change)
    }
}

@Composable private fun VolumeRow(label: String,level: Int,enabled: Boolean,change: (Int)->Unit) {
    Row(horizontalArrangement=Arrangement.spacedBy(12.dp),verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
        Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(5.dp)) {
            Reading("$label  ${level*25}%")
            ScaleMarks(4,level,enabled=enabled)
        }
        Action("调低$label",enabled && level>0) { change(-1) }
        Action("调高$label",enabled && level<4) { change(1) }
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
