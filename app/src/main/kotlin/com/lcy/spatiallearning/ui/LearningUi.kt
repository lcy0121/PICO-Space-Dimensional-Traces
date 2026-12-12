package com.lcy.spatiallearning.ui

import com.lcy.spatiallearning.BuildConfig
import com.lcy.spatiallearning.ui.theme.LearningPalette
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.draw.clip
import androidx.annotation.DrawableRes
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.lcy.spatiallearning.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import com.lcy.spatiallearning.ui.theme.StationType
import com.lcy.spatiallearning.platform.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.spatial.*
import com.pico.spatial.ui.design.*
import com.pico.spatial.ui.platform.containers.SpatialNavigator
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

/** Immutable frame of the application-owned state, never a second answer/parameter store. */
data class LearningView(val service: LearningService,val input: InputAdapter,val state: LearningState,
    val storage: LearningStatus,val context: InputContext?,val mode: ManipulationMode) {
    val enabled get()=storage is LearningStatus.Ready
    fun send(intent: InputIntent) { input.submit(intent) }
    fun act(action: LearningAction) { send(InputIntent.Act(action,context)) }
    fun set(control: Control,value: Double) { context?.let { send(InputIntent.Set(control,value,it)) } }
    fun nudge(control: Control,value: Double) { context?.let { send(InputIntent.Nudge(control,value,it)) } }
}

@Composable
internal fun LearningView.rememberExperiment(): ExperimentFrame {
    val catalog = service.reducer.catalog
    val inputs = state.experimentInputs(catalog)
    val math = remember(catalog) { ExperimentMath() }
    return remember(catalog, inputs) { ExperimentPresenter.present(catalog, inputs, math) }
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
            content(LearningView(ready.service,ready.input,state,storage,context,mode))
        }
    }
}

/** The bezel occupies the existing panel margin, clear of the scroll and input regions. */
private fun Modifier.faceplate() = drawWithCache {
    val rim=5.dp.toPx()
    val chamfer=Brush.linearGradient(listOf(LearningPalette.steel,LearningPalette.recess,
        LearningPalette.trim,LearningPalette.recess),Offset.Zero,Offset(size.width,size.height))
    onDrawBehind {
        drawRoundRect(chamfer,Offset(rim,rim),Size(size.width-2*rim,size.height-2*rim),
            CornerRadius(19.dp.toPx()),style=Stroke(2.dp.toPx()))
        for (x in listOf(13.dp.toPx(),size.width-13.dp.toPx())) {
            for (y in listOf(13.dp.toPx(),size.height-13.dp.toPx())) {
                val center=Offset(x,y)
                drawCircle(LearningPalette.recess,4.dp.toPx(),center)
                drawCircle(LearningPalette.steel,3.dp.toPx(),center-Offset(0f,.7.dp.toPx()))
                val slot=Offset(1.7.dp.toPx(),-.8.dp.toPx())
                drawLine(LearningPalette.recess,center-slot,center+slot,1.dp.toPx())
            }
        }
    }
}

private fun Modifier.keycap(radius: androidx.compose.ui.unit.Dp?=null) = drawWithCache {
    val stroke=1.5.dp.toPx()
    val edge=Brush.verticalGradient(listOf(LearningPalette.trim,LearningPalette.steel,LearningPalette.recess))
    onDrawWithContent {
        drawContent()
        drawRoundRect(edge,Offset(stroke,stroke),Size(size.width-2*stroke,size.height-2*stroke),
            CornerRadius(radius?.toPx() ?: (size.height/2)),style=Stroke(stroke))
    }
}

@Composable
fun Panel(modifier: Modifier=Modifier.fillMaxSize(),header: @Composable ColumnScope.()->Unit={},bodyLabel: String?=null,bodyKey: Any?=null,
          footer: @Composable ColumnScope.()->Unit={},content: @Composable ColumnScope.()->Unit) {
    // design-style: opaque-root — Stage attachment has no glass; independent windows disable system glass.
    Column(modifier.clip(RoundedCornerShape(24.dp))
        .background(LearningPalette.panel)
        .faceplate()
        .padding(22.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
        header()
        key(bodyKey) { PanelPages(Modifier.weight(1f),bodyLabel) { content() } }
        footer()
    }
}
@Composable fun Heading(text: String) { Text(text, style=StationType.heading, color=LearningPalette.heading) }
@Composable fun Body(text: String) { Text(text, style=StationType.body, color=PicoTheme.colorScheme.labelPrimaryLight) }
@Composable fun Caption(text: String) { Text(text, style=StationType.caption, color=LearningPalette.caption) }
@Composable fun Reading(text: String) { Text(text, style=StationType.reading, color=PicoTheme.colorScheme.labelPrimaryLight) }

@Composable internal fun HubMasthead() {
    Row(Modifier.fillMaxWidth(), verticalAlignment=Alignment.CenterVertically,
        horizontalArrangement=Arrangement.spacedBy(26.dp)) {
        Text("维迹", style=StationType.wordmark, color=LearningPalette.heading)
        Column {
            Text("环轨观测站 · 从这里开始", style=StationType.control, color=LearningPalette.heading)
            Text("机器学习的几何之旅", style=StationType.body, color=PicoTheme.colorScheme.labelPrimaryLight)
        }
    }
}
/** [icon] is a decorative P10 line icon; the button text stays the accessible name. */
@Composable fun Action(text: String,enabled: Boolean=true,modifier: Modifier=Modifier,@DrawableRes icon: Int?=null,onClick: ()->Unit) {
    val leading: (@Composable ()->Unit)?=if(icon==null) null else {{ Icon(painterResource(icon),contentDescription=null,modifier=Modifier.size(22.dp)) }}
    Button(onClick={
        if (BuildConfig.DEBUG) android.util.Log.i("P06","ui-action=$text")
        onClick()
    },enabled=enabled,modifier=modifier.heightIn(min=54.dp).keycap(),
        colors=ButtonDefaults.buttonColors(LearningPalette.key,LearningPalette.keyLabel),
        leadingIcon=leading) { Text(text,style=StationType.control) }
}
/** A wide, two-line instrument key. The full face remains one SDK button. */
@Composable
fun CourseKey(title: String, action: String, question: String, @DrawableRes icon: Int, enabled: Boolean, onClick: () -> Unit) {
    val corner=12.dp
    Button(onClick=onClick, enabled=enabled,
        modifier=Modifier.fillMaxWidth().heightIn(min=96.dp).keycap(corner).semantics { stateDescription=question },
        shape=RoundedCornerShape(corner), contentPadding=PaddingValues(horizontal=16.dp,vertical=8.dp),
        colors=ButtonDefaults.buttonColors(LearningPalette.key,LearningPalette.keyLabel)) {
        Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically,
            horizontalArrangement=Arrangement.spacedBy(18.dp)) {
            Box(Modifier.size(64.dp).clip(RoundedCornerShape(8.dp))
                .background(Brush.linearGradient(listOf(LearningPalette.routeKey,LearningPalette.recess))),
                contentAlignment=Alignment.Center) {
                Icon(painterResource(icon),contentDescription=null,modifier=Modifier.size(40.dp),
                    tint=LearningPalette.heading)
            }
            Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(2.dp)) {
                Row(Modifier.fillMaxWidth().clearAndSetSemantics {
                    text = AnnotatedString("$title  ·  $action")
                }, verticalAlignment=Alignment.CenterVertically,
                    horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    Text(title, Modifier.weight(1f), style=StationType.title, color=LearningPalette.keyLabel)
                    Text(action, style=StationType.control, color=LearningPalette.heading)
                }
                Text(question,Modifier.clearAndSetSemantics {},style=StationType.caption,color=LearningPalette.caption)
            }
        }
    }
}
/** Only the notice and exit confirmation observe the mailbox, never the native scene. */
@Composable
internal fun LearningView.rememberSaveNotice(): SaveNotice {
    val status = input.status.collectAsState()
    val notice by remember(status) {
        derivedStateOf(structuralEqualityPolicy()) { status.value.toSaveNotice() }
    }
    return notice
}

@Composable
internal fun StorageNotice(view: LearningView, notice: SaveNotice = view.rememberSaveNotice()) {
    val message=when(val s=view.storage) {
        LearningStatus.Loading -> "正在恢复进度…"
        is LearningStatus.Blocked -> s.detail
        is LearningStatus.Ready -> s.saveError ?: notice.error ?: if(s.notices.isNotEmpty() && s.notices.all { it.startsWith("MIGRATED_") }) "已迁移旧版学习进度。" else if(s.notices.isNotEmpty()) "存档已恢复，异常原件已保留；部分记录或参数已调整。" else null
    }
    if(message!=null) Text(message,style=StationType.control,color=PicoTheme.colorScheme.alert)
    if (notice.saving) Caption("正在保存…")
}
object LearningWindows {
    const val ARCHIVE="learning-archive"
    const val INFO="learning-info"
    const val CONTROLS="learning-controls"
    const val SETTINGS="learning-settings"
    const val DISTANCE_DATA="distance-data"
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
