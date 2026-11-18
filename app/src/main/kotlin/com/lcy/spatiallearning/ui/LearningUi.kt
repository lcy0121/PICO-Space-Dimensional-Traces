package com.lcy.spatiallearning.ui

import androidx.compose.foundation.border
import com.lcy.spatiallearning.ui.theme.LearningPalette
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.annotation.DrawableRes
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.lcy.spatiallearning.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcy.spatiallearning.platform.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.spatial.*
import com.pico.spatial.ui.design.*
import com.pico.spatial.ui.platform.containers.SpatialNavigator
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

/** Immutable frame of the application-owned state, never a second answer/parameter store. */
data class LearningView(val service: LearningService,val input: InputAdapter,val state: LearningState,
    val storage: LearningStatus,val context: InputContext?,val mode: ManipulationMode,val inputStatus: InputStatus) {
    val enabled get()=storage is LearningStatus.Ready
    fun send(intent: InputIntent) { input.submit(intent) }
    fun act(action: LearningAction) { send(InputIntent.Act(action,context)) }
    fun set(control: Control,value: Double) { context?.let { send(InputIntent.Set(control,value,it)) } }
    fun nudge(control: Control,value: Double) { context?.let { send(InputIntent.Nudge(control,value,it)) } }
}

@Composable
fun LearningAccess(content: @Composable (LearningView)->Unit) {
    val app=LocalContext.current.applicationContext as SpatialApplication
    val startup by app.learning.collectAsState()
    when(val ready=startup) {
        LearningStartup.Loading -> Panel(Modifier.width(620.dp).height(300.dp)) { Heading("维迹");Body("正在读取离线内容与本机进度…") }
        is LearningStartup.Failed -> Panel(Modifier.width(620.dp).height(350.dp)) { Heading("暂时无法进入");Body(ready.detail) }
        is LearningStartup.Ready -> {
            val state by ready.service.state.collectAsState()
            val storage by ready.service.status.collectAsState()
            val context by ready.input.context.collectAsState()
            val mode by ready.input.mode.collectAsState()
            val status by ready.input.status.collectAsState()
            content(LearningView(ready.service,ready.input,state,storage,context,mode,status))
        }
    }
}

@Composable
fun Panel(modifier: Modifier=Modifier.fillMaxSize(),header: @Composable ColumnScope.()->Unit={},bodyLabel: String?=null,bodyKey: Any?=null,
          footer: @Composable ColumnScope.()->Unit={},content: @Composable ColumnScope.()->Unit) {
    // design-style: opaque-root — Stage attachment has no glass; independent windows disable system glass.
    Column(modifier.clip(RoundedCornerShape(24.dp))
        .background(LearningPalette.panel)
        .border(1.dp,LearningPalette.trim,RoundedCornerShape(24.dp))
        .padding(28.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
        header()
        key(bodyKey) { PanelPages(Modifier.weight(1f),bodyLabel) { content() } }
        footer()
    }
}
@Composable fun Heading(text: String) { Text(text,fontSize=34.sp,color=LearningPalette.heading) }
@Composable fun Body(text: String) { Text(text,fontSize=22.sp,color=PicoTheme.colorScheme.labelPrimaryLight) }
@Composable fun Caption(text: String) { Text(text,fontSize=19.sp,color=LearningPalette.caption) }
/** [icon] is a decorative P10 line icon; the button text stays the accessible name. */
@Composable fun Action(text: String,enabled: Boolean=true,modifier: Modifier=Modifier,@DrawableRes icon: Int?=null,onClick: ()->Unit) {
    val leading: (@Composable ()->Unit)?=if(icon==null) null else {{ Icon(painterResource(icon),contentDescription=null,modifier=Modifier.size(22.dp)) }}
    Button(onClick={android.util.Log.i("P06","ui-action=$text");onClick()},enabled=enabled,modifier=modifier.heightIn(min=54.dp),leadingIcon=leading) { Text(text,fontSize=20.sp) }
}
@Composable fun StorageNotice(view: LearningView) {
    val message=when(val s=view.storage) {
        LearningStatus.Loading -> "正在恢复进度…"
        is LearningStatus.Blocked -> s.detail
        is LearningStatus.Ready -> s.saveError ?: view.inputStatus.error ?: if(s.notices.isNotEmpty() && s.notices.all { it.startsWith("MIGRATED_") }) "已读取旧版进度，声音设置已就绪。" else if(s.notices.isNotEmpty()) "存档已恢复，异常原件已保留；部分记录或参数已调整。" else null
    }
    if(message!=null) Text(message,fontSize=20.sp,color=PicoTheme.colorScheme.alert)
    if (view.inputStatus.pending > 0) Caption("正在保存…")
}
object LearningWindows {
    const val ARCHIVE="learning-archive"
    const val INFO="learning-info"
    const val CONTROLS="learning-controls"
    const val SETTINGS="learning-settings"
    const val MAPPING_DATA="mapping-data"
    const val PROJECTION_DATA="learning-projection-data"
    const val TAG="single"

    private val displayed = mutableStateMapOf<Any, String>()
    private var requested: String? = null
    val hasWindow: Boolean get() = displayed.isNotEmpty()

    @Composable
    fun Content(id: String, content: @Composable () -> Unit) {
        DisposableEffect(id) {
            val instance = Any()
            displayed[instance] = id
            onDispose { displayed.remove(instance) }
        }
        content()
    }

    fun open(navigator: SpatialNavigator, id: String) {
        val previous = (displayed.values + listOfNotNull(requested)).toSet() - id
        requested = id
        navigator.openWindowContainer(id, TAG)
        previous.forEach { navigator.closeWindowContainer(it, TAG) }
    }

}
@Composable fun CloseWindow(text: String,id: String) {
    val navigator=LocalSpatialNavigator.current
    Action(text,icon=R.drawable.ic_close) { navigator.closeWindowContainer(id,LearningWindows.TAG) }
}
