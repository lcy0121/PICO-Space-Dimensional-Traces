package com.lcy.spatiallearning.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.audio.Narration
import com.lcy.spatiallearning.platform.SpatialApplication

/** A lesson keeps playing while the learner looks at the experiment or closes the directory. */
@Composable
internal fun NarrationControls(view: LearningView, step: String, compact: Boolean = false) {
    val audio = (LocalContext.current.applicationContext as SpatialApplication).audio
    val state = audio.narration
    val canPlay = view.enabled && view.state.settings.audibleVoice > 0
    val label = when (state) {
        Narration.PREPARING -> "准备中"
        Narration.PLAYING -> if (compact) "暂停讲解" else "暂停播放"
        Narration.PAUSED -> if (compact) "继续讲解" else "继续播放"
        Narration.FAILED -> "重试讲解"
        Narration.IDLE -> if (!canPlay) "讲解静音" else if (compact) "播放讲解" else "播放本步"
    }
    Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
        Action(label,canPlay && state != Narration.PREPARING) { audio.toggle(step) }
        if (!compact) {
            Action("从头播放",canPlay && state != Narration.PREPARING) { audio.narrate(step) }
            Action("停止讲解",state == Narration.PLAYING || state == Narration.PAUSED ||
                state == Narration.PREPARING) { audio.stopNarration(step) }
        }
    }
    if (!compact && !canPlay) Caption("在设置中打开声音，并调高讲解音量。")
}
