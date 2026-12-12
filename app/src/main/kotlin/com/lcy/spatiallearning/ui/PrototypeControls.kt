package com.lcy.spatiallearning.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import com.lcy.spatiallearning.platform.LearningStartup
import com.lcy.spatiallearning.platform.SpatialApplication
import com.lcy.spatiallearning.state.LearningStatus
import androidx.compose.ui.Modifier
import com.lcy.spatiallearning.ui.theme.LearningPalette
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcy.spatiallearning.spatial.PrototypeController
import com.pico.spatial.ui.design.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

@Composable
fun PrototypeControls(controller: PrototypeController, standalone: Boolean = false) {
    val state = controller.state
    val navigator = LocalSpatialNavigator.current
    Column(Modifier.width(760.dp).height(650.dp).background(LearningPalette.panelTop)
        .verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("维迹 · 空间实验台", color = LearningPalette.heading, fontSize = 30.sp)
        LearningReadiness()
        Text("样本与平面", color = LearningPalette.caption, fontSize = 20.sp)
        Text("${state.pointCount} 个样本 · 平面 ${state.planeYaw.toInt()}° / ${state.planePitch.toInt()}°", color = PicoTheme.colorScheme.labelPrimaryLight, fontSize = 24.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            for (count in listOf(32, 64, 128)) Action("${count}点") { controller.change(state.withCount(count)) }
        }
        Text("调整平面方向（改变实验参数）", color = PicoTheme.colorScheme.labelPrimaryLight, fontSize = 24.sp)
        Slider(value = state.planeYaw.toFloat(), valueRange = -90f..90f,
            onValueChange = { controller.change(controller.state.adjustPlane(it - controller.state.planeYaw, 0.0)) })
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Action("左转5°") { controller.change(controller.state.adjustPlane(-5.0, 0.0)) }
            Action("右转5°") { controller.change(controller.state.adjustPlane(5.0, 0.0)) }
            Action("俯仰+5°") { controller.change(controller.state.adjustPlane(0.0, 5.0)) }
            Action("俯仰−5°") { controller.change(controller.state.adjustPlane(0.0, -5.0)) }
        }
        Row {
            Action("重置平面") { controller.change(controller.state.resetPlane()) }
        }
        Text("观察模型（样本与平面一起转）", color = PicoTheme.colorScheme.labelPrimaryLight, fontSize = 24.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Action("向左看") { controller.change(controller.state.observe(-15.0, 0.0)) }
            Action("向右看") { controller.change(controller.state.observe(15.0, 0.0)) }
            Action("俯视") { controller.change(controller.state.observe(0.0, -10.0)) }
            Action("重置观察") { controller.change(controller.state.resetView()) }
        }
        Text(controller.selection, color = LearningPalette.signalCyan, fontSize = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Action(if (state.reducedMotion) "减少动态：开" else "减少动态：关") {
                controller.change(controller.state.copy(reducedMotion = !controller.state.reducedMotion))
            }
            Action("说明窗口") { navigator.openWindowContainer("p03-info", "single") }
            if (standalone) Action("关闭本窗") { navigator.closeWindowContainer() }
            else Action("控制窗口") { navigator.openWindowContainer("p03-controls", "single") }
        }
        Text("关闭窗口会保留当前参数，重新启动实验台会恢复初始值。", color = LearningPalette.caption, fontSize = 19.sp)
    }
}

@Composable
fun PrototypeExplanation(controller: PrototypeController) {
    val navigator = LocalSpatialNavigator.current
    Column(Modifier.width(700.dp).height(520.dp).background(LearningPalette.panelTop)
        .verticalScroll(rememberScrollState()).padding(32.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("看见方向，区分观察", color = LearningPalette.heading, fontSize = 30.sp)
        Text("蓝色球体是三维样本，半透明矩形表示一个平面。平面两侧的点可用于检查遮挡与深度。", color = PicoTheme.colorScheme.labelPrimaryLight, fontSize = 24.sp)
        Text("拖动平面可以调整它的方向。\n切换到观察模式，可以一起转动平面和样本。", color = PicoTheme.colorScheme.labelPrimaryLight, fontSize = 24.sp)
        Text("当前平面 ${controller.state.planeYaw.toInt()}° / ${controller.state.planePitch.toInt()}°；${controller.state.pointCount}个样本", color = LearningPalette.signalCyan, fontSize = 22.sp)
        Action("关闭说明") { navigator.closeWindowContainer() }
    }
}

@Composable
private fun Action(label: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.heightIn(min = 52.dp)) { Text(label, fontSize = 20.sp) }
}

@Composable
private fun LearningReadiness() {
    val application = LocalContext.current.applicationContext as SpatialApplication
    val startup by application.learning.collectAsState()
    val text = when (val loaded = startup) {
        LearningStartup.Loading -> "正在读取离线内容与进度…"
        is LearningStartup.Failed -> "学习内容无法加载：${loaded.detail}"
        is LearningStartup.Ready -> {
            val status by loaded.service.status.collectAsState()
            when (val storage = status) {
                LearningStatus.Loading -> "正在恢复进度…"
                is LearningStatus.Blocked -> storage.detail
                is LearningStatus.Ready -> storage.saveError ?: if (storage.notices.isEmpty())
                    "离线内容与学习存档已就绪"
                else "存档已恢复，异常原始文件已保留；部分参数或进度已调整。"
            }
        }
    }
    Text(text, color = LearningPalette.signalCyan, fontSize = 19.sp)
}
