package com.lcy.spatiallearning.feature.mapping

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.feature.projection.metric
import com.lcy.spatiallearning.spatial.ExperimentPresenter
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

fun MappingFrame.boundaryText(): String=when(val b=boundary) {
    is Boundary2D.Circle -> if(b.radius==0.0) "等值边界退化为原点；所有位置均判为正类。"
        else "原空间边界 r = ${metric(b.radius)}；圆上及圆外为正类。"+if(circleVisible) "" else " 超出显示半径4，不缩小或伪造圆。"
    Boundary2D.WholePlane -> "等值集合为整个原空间；所有位置均判为正类。"
    is Boundary2D.None -> "没有等值边界；所有位置均判为${if(b.positiveEverywhere) "正" else "负"}类。"
}
@Composable fun MappingTitle(record: Boolean) {
    Column(Modifier.width(640.dp).height(110.dp).background(com.lcy.spatiallearning.ui.theme.LearningPalette.panel, androidx.compose.foundation.shape.RoundedCornerShape(12.dp)).padding(horizontal=16.dp,vertical=6.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
        Text(if(record) "原空间（x, y）" else "映射空间 · 第三特征向上",fontSize=28.sp,color=PicoTheme.colorScheme.labelPrimaryLight)
        Text(if(record) "每格 1.111 数据单位 · 样本位置固定" else "φₜ(x,y) = (x,y,t(x²+y²))",fontSize=20.sp,color=PicoTheme.colorScheme.labelPrimaryLight)
    }
}
@Composable fun MappingScene(view: LearningView,f: MappingFrame?) {
    if(f==null) return
    val nav=LocalSpatialNavigator.current
    Panel(Modifier.width(980.dp).height(330.dp),bodyKey=view.context?.stepId,footer={
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("映射数据") { nav.openWindowContainer(LearningWindows.MAPPING_DATA,LearningWindows.TAG) }
        }
    }) {
        Body("显式映射 t = ${metric(f.amount)} · 平面 h = ${metric(f.height)}")
        Body("预测正类 ${f.truePositive+f.falsePositive} / 负类 ${f.trueNegative+f.falseNegative} · 符合目标 ${f.correct}/${f.samples.size}")
        Caption(f.boundaryText())
        Caption("原空间：方块为目标负类、球为目标正类；浅色外框表示预测正类。观察不改判定。")
        f.probe?.let { Caption("原空间十字／映射亮球探针（不计入样本）：(${metric(it.original.x)}, ${metric(it.original.y)}) → 高度 ${metric(it.lifted.z)}，预测${if(it.positive) "正" else "负"}类（≥含等号）") }

    }
}
@Composable fun MappingDataPanel(view: LearningView) {
    val f=remember(view.state) { ExperimentPresenter.present(view.service.reducer.catalog,view.state).mapping }
    var expanded by remember(view.state.currentLesson,view.service.reducer.step(view.state)?.id) { mutableStateOf(false) }
    Panel(bodyLabel="映射数据正文",bodyKey=expanded,footer={
        if(f!=null) Action(if(expanded) "收起全部样本" else "展开全部样本") { expanded=!expanded }
    },header={Heading("映射数据");CloseWindow("关闭映射数据",LearningWindows.MAPPING_DATA);StorageNotice(view)}) {
        if(f==null) { Body("请先进入特征映射专题。");return@Panel }
        if(expanded) {
            f.samples.forEach { Caption("样本${it.index+1}：(${metric(it.original.x)}, ${metric(it.original.y)}) → z=${metric(it.lifted.z)}，目标${if(it.expected) "+" else "−"} / 预测${if(it.positive) "+" else "−"}") }
            return@Panel
        }
        Body("φₜ(x,y) = (x,y,t(x²+y²))；t是表示程度，不是训练进度。")
        Body("统一判别：t(x²+y²) ≥ h 为正类，等号包含在内。")
        f.samples.indices.chunked(4).forEach { group->Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            group.forEach { i->Action("查看${i+1}",view.enabled) { view.act(LearningAction.InspectSample(i)) } }
        } }
        val p=f.samples[f.focus]
        Body("样本${p.index+1} · 原坐标 (${metric(p.original.x)}, ${metric(p.original.y)})")
        Body("映射坐标 (${metric(p.lifted.x)}, ${metric(p.lifted.y)}, ${metric(p.lifted.z)})")
        Body("目标${if(p.expected) "正" else "负"}类 · 预测${if(p.positive) "正" else "负"}类 · ${if(p.expected==p.positive) "符合目标" else "与目标不同"}")
        Body("内外圈标签是题设；变换与阈值只改变表示和预测，不改变原标签。")
        Body("目标正→预测正 ${f.truePositive}；目标负→预测负 ${f.trueNegative}")
        Body("目标负→预测正 ${f.falsePositive}；目标正→预测负 ${f.falseNegative}")
        Body(f.boundaryText())
        Caption("原空间固定0.18米/数据单位，映射空间固定0.13米/数据单位；不通过自动缩放夸大分离。三维采用(x,z,−y)显示，第三特征向上。")
        f.probe?.let { Body("十字探针不是新增训练样本：(${metric(it.original.x)}, ${metric(it.original.y)})，映射高度 ${metric(it.lifted.z)}，平面 ${metric(f.height)}，预测${if(it.positive) "正" else "负"}类。") }
        Caption("这演示显式特征映射与解析判别，不是自动训练SVM，也不保证当前映射能分开所有数据。")

    }
}
@Composable fun MappingFeedback(view: LearningView,f: MappingFrame) {
    val result=view.state.feedback ?: return
    val e=view.service.reducer.step(view.state)?.exerciseId?.let { view.service.reducer.catalog.exercises.getValue(it) }
    Body(when(result) {
        AssessmentResult.Correct -> "本次检查正确。表示、判别与当前题设一致。"
        is AssessmentResult.TryAgain -> when(e?.kind) {
            ExerciseKind.MAPPING_SEPARATION -> if(f.correct<f.samples.size) "当前仍有${f.samples.size-f.correct}个样本与目标不同；请依据本组映射高度调整t与h，再解释原因。" else "样本已分开，请再核对原因：改变的是表示与阈值，观察位置不改变类别。"
            ExerciseKind.MAPPING_PREDICTION -> "探针高度等于平面时，≥规则将边界计入正类；请核对实际高度。"
            else -> "高度来自新特征t(x²+y²)，t描述表示变化，不是训练完成度。"
        }
        is AssessmentResult.InvalidInput -> "请先选择本题依据，再主动检查。"
        is AssessmentResult.AcceptedApproximation -> "达到本题要求。"
        AssessmentResult.NotApplicable -> "当前规则不适用，请核对题设。"
    })
}
@Composable fun MappingComparisonControls(view: LearningView,f: MappingFrame) {
    Body("表示与边界")
    Caption("连续调节t使用实际映射坐标；重置恢复当前题设，观察不会改变t、h或判定。")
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
    Action("映射数据") { nav.openWindowContainer(LearningWindows.MAPPING_DATA,LearningWindows.TAG) }
}
@Composable fun MappingCompletionPanel(view: LearningView) {
    val summary=mappingCompletion(view.service.reducer.catalog,view.state)
    Body(if(summary.completed) "本专题自检完成" else "本专题自检记录")
    summary.checks.forEach { check->val p=check.progress
        Caption("${view.service.reducer.catalog.exercises.getValue(check.id).prompt}：${when { p.independentCorrect->"曾独立正确";p.afterExplanationCorrect->"参考解释后正确";p.solved->"提示后正确";else->"尚未正确作答" }}") }
    Caption("记录描述学习行为，不代表掌握认证；档案与声音可跳过。")
}
