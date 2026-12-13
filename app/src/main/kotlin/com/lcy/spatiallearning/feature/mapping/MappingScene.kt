package com.lcy.spatiallearning.feature.mapping

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.feature.projection.metric
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

fun MappingFrame.boundaryText(): String=when(val b=boundary) {
    is Boundary2D.Circle -> if(b.radius==0.0) "等值边界退化为原点；所有位置均判为正类。"
        else "原空间边界 r = ${metric(b.radius)}；圆上及圆外为正类。"+if(circleVisible) "" else " 圆的半径超出图中显示范围（4）。"
    Boundary2D.WholePlane -> "等值集合为整个原空间；所有位置均判为正类。"
    is Boundary2D.None -> "没有等值边界；所有位置均判为${if(b.positiveEverywhere) "正" else "负"}类。"
}
@Composable fun MappingTitle(record: Boolean,frame: MappingFrame?=null) {
    if (record) {
        CoordinateLegend("原空间", "每格 1.111 数据单位", frame?.let {
            val p=it.samples[it.focus]
            ChartCoordinates(p.index+1, "x", metric(p.original.x), "y", metric(p.original.y))
        })
    } else OpticsLegend(projection=false)
}
@Composable fun MappingScene(view: LearningView,f: MappingFrame?) {
    if(f==null) return
    val nav=LocalSpatialNavigator.current
    Panel(Modifier.width(980.dp).height(330.dp),bodyKey=view.context?.stepId,footer={
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("映射数据") { LearningWindows.open(nav,LearningWindows.MAPPING_DATA) }
        }
    }) {
        InstrumentReadings("显式映射 t = ${metric(f.amount)} · 平面 h = ${metric(f.height)}",
            "映射程度 t", metric(f.amount), "分隔高度 h", metric(f.height))
        Reading("预测正类 ${f.truePositive+f.falsePositive} / 负类 ${f.trueNegative+f.falseNegative} · 符合目标 ${f.correct}/${f.samples.size}")
        Caption(f.boundaryText())
        val sample = f.samples[f.focus]
        Caption("样本 ${sample.index+1} · 原坐标 (${metric(sample.original.x)}, ${metric(sample.original.y)}) · 抬升高度 ${metric(sample.lifted.z)}")
        f.probe?.let { Caption("探针（原空间十字、映射空间亮球）：(${metric(it.original.x)}, ${metric(it.original.y)}) → 高度 ${metric(it.lifted.z)}，预测${if(it.positive) "正" else "负"}类") }

    }
}
@Composable fun MappingDataPanel(view: LearningView) {
    val f=view.rememberExperiment().mapping
    var expanded by remember(view.state.currentLesson,view.service.reducer.step(view.state)?.id) { mutableStateOf(false) }
    Panel(bodyLabel="映射数据正文",bodyKey=expanded,footer={
        if(f!=null) Action(if(expanded) "收起全部样本" else "展开全部样本") { expanded=!expanded }
    },header={Heading("映射数据");CloseWindow("关闭映射数据",LearningWindows.MAPPING_DATA);StorageNotice(view)}) {
        if(f==null) { Body("请先进入特征映射专题。");return@Panel }
        if(expanded) {
            f.samples.forEach { Caption("样本${it.index+1}：(${metric(it.original.x)}, ${metric(it.original.y)}) → z=${metric(it.lifted.z)}，目标${if(it.expected) "+" else "−"} / 预测${if(it.positive) "+" else "−"}") }
            return@Panel
        }
        Body("φₜ(x,y) = (x,y,t(x²+y²))；t控制样本抬升的高度。")
        Caption("方块为目标负类、球为目标正类；浅色外框表示预测正类。")
        Body("统一判别：t(x²+y²) ≥ h 为正类，等号包含在内。")
        f.samples.indices.chunked(4).forEach { group->Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            group.forEach { i->Action("查看${i+1}",view.enabled) { view.act(LearningAction.InspectSample(i)) } }
        } }
        val p=f.samples[f.focus]
        Reading("样本${p.index+1} · 原坐标 (${metric(p.original.x)}, ${metric(p.original.y)})")
        Reading("映射坐标 (${metric(p.lifted.x)}, ${metric(p.lifted.y)}, ${metric(p.lifted.z)})")
        Body("目标${if(p.expected) "正" else "负"}类 · 预测${if(p.positive) "正" else "负"}类 · ${if(p.expected==p.positive) "符合目标" else "与目标不同"}")
        Body("目标类别由内外圈决定，预测类别由样本高度和平面高度决定。")
        Body("目标正→预测正 ${f.truePositive}；目标负→预测负 ${f.trueNegative}")
        Body("目标负→预测正 ${f.falsePositive}；目标正→预测负 ${f.falseNegative}")
        Body(f.boundaryText())
        Caption("原空间固定0.18米/数据单位，映射空间固定0.13米/数据单位。图中向上是第三个特征的方向。")
        f.probe?.let { Reading("探针坐标：(${metric(it.original.x)}, ${metric(it.original.y)})，映射高度 ${metric(it.lifted.z)}，平面 ${metric(f.height)}，预测${if(it.positive) "正" else "负"}类。") }

    }
}
@Composable fun MappingComparisonControls(view: LearningView,f: MappingFrame) {
    Body("表示与边界")
    Caption("调节t改变样本高度，调节h移动分隔平面。重置实验可恢复题设。")
    if(view.service.reducer.step(view.state)?.adjustable==true) {
        val p=view.state.lessons.getValue(LessonId.MAPPING).parameters
        Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            for(t in listOf(0.0,.5,1.0)) Action("t=${metric(t)}",view.enabled) { view.act(LearningAction.SetParameters(p.copy(amount=t))) }
        }
        Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            for(h in listOf(-1.0,0.0,1.0,4.0)) Action("h=${metric(h)}",view.enabled) { view.act(LearningAction.SetParameters(p.copy(height=h))) }
        }
    } else Caption("本步参数固定；其他步骤可调t与h。")
    Body(f.boundaryText())
    val nav=LocalSpatialNavigator.current
    Action("映射数据") { LearningWindows.open(nav,LearningWindows.MAPPING_DATA) }
}
@Composable fun MappingCompletionPanel(view: LearningView) {
    val summary=mappingCompletion(view.service.reducer.catalog,view.state)
    Body(if(summary.completed) "本专题自检完成" else "本专题自检记录")
    val steps = view.service.reducer.catalog.lessons.getValue(LessonId.MAPPING).steps
    summary.checks.forEach { check ->
        val step = steps.single { it.exerciseId == check.id }
        Caption("${step.title} · ${check.progress.reviewStatus()}")
    }
}
