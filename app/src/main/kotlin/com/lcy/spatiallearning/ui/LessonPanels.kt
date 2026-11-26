package com.lcy.spatiallearning.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import com.lcy.spatiallearning.ui.theme.StationType
import com.pico.spatial.ui.design.SegmentControl
import com.pico.spatial.ui.design.SegmentItem
import com.pico.spatial.ui.design.Text
import androidx.compose.ui.Modifier
import com.lcy.spatiallearning.R
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.spatial.*
import com.lcy.spatiallearning.feature.projection.*
import com.lcy.spatiallearning.feature.mapping.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator
import com.lcy.spatiallearning.feature.distance.*
import java.util.Locale

fun stepTitle(id: String): String = when(id.substringAfter('.')) {
    "ranking"->"读懂距离排序";"vote"->"改变邻居数";"scale"->"改变度量尺度"
    "entry"->"开始观察";"overlap"->"同一个落点";"mean_plane"->"中心与平面";"reconstruction"->"记录与重构"
    "metrics"->"保留与丢失";"orientation"->"寻找方向";"transfer"->"换一组数据";"debrief"->"回顾与自由探索"
    "optional_zero"->"没有变化的样本";"optional_annotation"->"可选记录附注";"lift"->"改变特征表示";"separate"->"寻找分隔平面";"boundary"->"边界上的样本";else->id
}
fun number(value: Double)=String.format(Locale.ROOT,"%.2f",value)

@Composable fun LessonSummary(view: LearningView) {
    val nav=LocalSpatialNavigator.current
    val id=view.state.currentLesson ?: return
    val lesson=view.service.reducer.catalog.lessons.getValue(id)
    val p=view.state.lessons.getValue(id);val step=lesson.steps.first { it.id==p.stepId };val index=lesson.steps.indexOf(step)
    Panel(Modifier.width(620.dp).height(510.dp),bodyKey=step.id,footer={
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("讲解与目录") { LearningWindows.open(nav,LearningWindows.INFO) }
            Action("实验控制") { LearningWindows.open(nav,LearningWindows.CONTROLS) }
            Action("中枢档案",view.enabled,icon=R.drawable.ic_archive) { view.act(LearningAction.OpenArchiveClue(step.clueId));LearningWindows.open(nav,LearningWindows.ARCHIVE) }
        }
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            Action("上一步",view.enabled && index>0) { view.context?.let { view.send(InputIntent.Step(lesson.steps[index-1].id,it)) } }
            Action("下一步",view.enabled && index<lesson.steps.lastIndex) { view.context?.let { view.send(InputIntent.Step(lesson.steps[index+1].id,it)) } }
            Spacer(Modifier.weight(1f))
            Action("返回中枢",view.enabled,icon=R.drawable.ic_hub) { view.act(LearningAction.ReturnHub) }
            Action("设置") { LearningWindows.open(nav,LearningWindows.SETTINGS) }
        }
    }) {
        Column(verticalArrangement=Arrangement.spacedBy(4.dp)) {
            Heading(lesson.title)
            Reading("${index+1} / ${lesson.steps.size} · ${stepTitle(step.id)}")
        }
        Body(step.text)
        StorageNotice(view)

        Caption("已浏览 ${p.visited.size} 步 · 已通过 ${p.exercises.values.count { it.solved }} 道自检")
        if(step.id=="distance.debrief") DistanceReview(view)
        if(id==LessonId.PROJECTION && step.id=="projection.debrief") ProjectionCompletionPanel(view)
        if(id==LessonId.MAPPING && step.id=="mapping.debrief") MappingCompletionPanel(view)
    }
}

@Composable fun ExplanationPanel(view: LearningView) {
    val archiveNavigator=LocalSpatialNavigator.current
    Panel(bodyLabel="讲解正文",header={ Heading("讲解与目录");CloseWindow("关闭讲解",LearningWindows.INFO) }) {
        val id=view.state.currentLesson
        if(id==null) Body("已返回中枢，请先进入一个专题。") else {
            val lesson=view.service.reducer.catalog.lessons.getValue(id);val p=view.state.lessons.getValue(id)
            val step=lesson.steps.first { it.id==p.stepId }
            Body(stepTitle(step.id));Body(step.text)
            val app=androidx.compose.ui.platform.LocalContext.current.applicationContext as com.lcy.spatiallearning.platform.SpatialApplication
            DisposableEffect(step.id) { onDispose { app.audio.stopVoice() } }
            Action("朗读／重播本步讲解",view.enabled && view.state.settings.audioEnabled && view.state.settings.voiceLevel>0) { app.audio.narrate(step.id) }
            val archive=view.service.reducer.catalog.archive.fragments.values.singleOrNull { it.lesson==id }
            if(archive!=null && (step.id.endsWith(".entry") || step.id.endsWith(".debrief"))) {
                Caption("虚构档案 · 可选")
                Body(if(step.id.endsWith(".entry")) archive.opening else archive.closing)
            }
            step.clueId?.let { key ->
                Action("打开本题记录附注",view.enabled) {
                    view.act(LearningAction.OpenArchiveClue(key))
                    LearningWindows.open(archiveNavigator,LearningWindows.ARCHIVE)
                }
            }
            step.exerciseId?.let { key ->
                val e=view.service.reducer.catalog.exercises.getValue(key);val progress=p.exercises[key]
                Body(e.prompt)
                if(progress?.explanationViewed==true) Body(e.explanation)
                else Action("查看本题解释",view.enabled) { view.act(LearningAction.Explain) }
            }
            Caption("可任意跳转；进入该步时加载题设初始参数。")
            lesson.steps.withIndex().chunked(2).forEach { pair ->
                Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    pair.forEach { (i,entry) ->
                        Action("${i+1}. ${stepTitle(entry.id)}${if(entry.optional) "（可选）" else ""}",view.enabled,Modifier.weight(1f)) {
                            view.context?.let { view.send(InputIntent.Step(entry.id,it)) }
                        }
                    }
                    if(pair.size==1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable fun ExperimentControls(view: LearningView) {
    val frame=remember(view.state) { ExperimentPresenter.present(view.service.reducer.catalog,view.state) }
    val projection=frame.projection;val mapping=frame.mapping
    val id=view.state.currentLesson
    val key=view.context
    val activeStep=view.service.reducer.step(view.state)
    var section by remember(activeStep?.id) { mutableStateOf(if(activeStep?.exerciseId!=null) 2 else 0) }
    Panel(bodyLabel="实验控制正文",bodyKey=Pair(activeStep?.id,section),header={
        Heading("实验控制");CloseWindow("关闭控制",LearningWindows.CONTROLS)
        StorageNotice(view)
        if(projection!=null) ProjectionResultFeedback(view,projection) else if(mapping!=null) MappingFeedback(view,mapping) else Feedback(view.state.feedback)
        if(key!=null) {
            SegmentControl {
                listOf("观察","参数","自检","对照").forEachIndexed { index,label ->
                    SegmentItem(selected=section==index,title={Text(label,style=StationType.control)},onClick={
                        section=index
                        if(view.enabled) view.send(InputIntent.Mode(if(index==1 && activeStep?.adjustable==true) ManipulationMode.PARAMETERS else ManipulationMode.OBSERVE,key))
                    })
                }
            }
        }
    }) {
        if(id==null || key==null || activeStep==null) Body("已返回中枢，请先进入一个专题。") else {
            val p=view.state.lessons.getValue(id);val step=activeStep
            Body(stepTitle(step.id))
            if(section!=2) Caption("拖动模式：${if(view.mode==ManipulationMode.OBSERVE) "观察模型" else "调整实验参数"}")
            when(section) {
                0 -> {
            Body("观察角度 ${number(view.state.observation.yaw)}° / ${number(view.state.observation.pitch)}°")
            Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                Action("向左看",view.enabled) { view.nudge(Control.VIEW_YAW,-15.0) }
                Action("向右看",view.enabled) { view.nudge(Control.VIEW_YAW,15.0) }
                Action("俯视",view.enabled) { view.nudge(Control.VIEW_PITCH,-10.0) }
                Action("仰视",view.enabled) { view.nudge(Control.VIEW_PITCH,10.0) }
                Action("重置观察",view.enabled,icon=R.drawable.ic_reset) { view.act(LearningAction.ResetObservation) }
            }
                }
                1 -> {
            if(step.adjustable) {
                if(id==LessonId.PROJECTION) {
                    val angles=ExperimentPresenter.angles(p.parameters.basis)
                    Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                        for(plane in listOf("XY","XZ","YZ")) Action("${plane}平面",view.enabled) { view.act(LearningAction.SetParameters(p.parameters.copy(basis=basis(plane)))) }
                    }
                    Parameter(view,"平面偏航",Control.PLANE_YAW,angles.first,-180f..180f,5.0)
                    Parameter(view,"平面俯仰",Control.PLANE_PITCH,angles.second,-90f..90f,5.0)
                } else if(frame.distance!=null) DistanceParameters(view,frame.distance) else {
                    Parameter(view,"抬升 t",Control.AMOUNT,p.parameters.amount,0f..1f,0.1)
                    Parameter(view,"平面 h",Control.HEIGHT,p.parameters.height,-1f..12f,0.25)
                }
                Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    Action("重置实验",view.enabled,icon=R.drawable.ic_reset) { view.act(LearningAction.ResetExperiment) }
                    Action("停止调整",view.enabled) { view.send(InputIntent.Cancel(key)) }
                }
                Caption("停止调整保留已确认参数；重置实验恢复题设。")
            } else Caption("本步题设参数固定；可观察、点选或切换步骤。")
                }
                2 -> {
            if(view.state.projection.previewPca && id==LessonId.PROJECTION) {
                Caption("正在查看算法参考；返回手动结果后再检查自己的题设。")
                Action("返回手动结果",view.enabled) { view.act(LearningAction.PreviewPca(false)) }
            }
            step.exerciseId?.let { exerciseId ->
                val e=view.service.reducer.catalog.exercises.getValue(exerciseId);val progress=p.exercises[exerciseId] ?: ExerciseProgress()
                Body(e.prompt)
                if(e.kind==ExerciseKind.PROJECTION_PAIR) {
                    Caption("选择两个样本：${progress.selectedSamples.joinToString { (it+1).toString() }.ifEmpty { "尚未选择" }}")
                    val size=view.service.reducer.catalog.datasets.getValue(e.datasetId).points.size
                    (0 until size).chunked(4).forEach { group->Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                        group.forEach { i->Action("${if(i in progress.selectedSamples) "✓ " else ""}样本${i+1}",view.enabled) { view.send(InputIntent.ToggleSample(i,key)) } }
                    } }
                }
                e.choices.forEach { choice -> Action((if(progress.answer==choice.id) "✓ " else "")+choice.text,view.enabled,Modifier.fillMaxWidth()) { view.act(LearningAction.SelectAnswer(choice.id)) } }
                Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    Action("检查",view.enabled && !(id==LessonId.PROJECTION && view.state.projection.previewPca)) { view.act(LearningAction.Check) }
                    Action("重试",view.enabled) { view.act(LearningAction.Retry) }
                    Action("提示",view.enabled && progress.hintsUsed<e.hints.size) { view.act(LearningAction.Hint) }
                }
                for(hint in e.hints.take(progress.hintsUsed)) Body(hint)
                if(progress.explanationViewed) Body(e.explanation)
                else Action("查看解释",view.enabled) { view.act(LearningAction.Explain) }
                Caption("已检查 ${progress.attempts} 次 · 提示 ${progress.hintsUsed}/${e.hints.size}${if(progress.independentCorrect) " · 曾独立正确" else ""}${if(progress.afterExplanationCorrect) " · 解释后正确" else ""}")
            }
                    if(step.exerciseId==null) Caption("本步没有自检，可以继续观察或切换步骤。")
                }
                else -> if(projection!=null) ProjectionComparisonControls(view,projection) else if(mapping!=null) MappingComparisonControls(view,mapping) else if(frame.distance!=null) {
                    val nav=LocalSpatialNavigator.current
                    Body("对照左侧的加权坐标与右侧的原坐标，查看每个训练样本的距离。")
                    Action("距离排序") { LearningWindows.open(nav,LearningWindows.DISTANCE_DATA) }
                }
            }
        }
    }
}
@Composable internal fun Parameter(view: LearningView,label: String,control: Control,value: Double,range: ClosedFloatingPointRange<Float>,step: Double) {
    Body("$label ${number(value)}")
    com.pico.spatial.ui.design.Slider(value=value.toFloat(),onValueChange={view.set(control,it.toDouble())},valueRange=range,enabled=view.enabled)
    Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
        Action("$label −",view.enabled) { view.nudge(control,-step) }
        Action("$label +",view.enabled) { view.nudge(control,step) }
    }
}
@Composable private fun Feedback(result: AssessmentResult?) {
    val text=when(result) {
        AssessmentResult.Correct->"本次检查正确。可以继续探索或查看解释。"
        is AssessmentResult.AcceptedApproximation->"近似解已达到本题目标。"
        is AssessmentResult.TryAgain->"尚未达到本题目标，请检查选择与当前参数；可重试或查看提示。"
        is AssessmentResult.InvalidInput->"请先完成本题选择，再检查。"
        AssessmentResult.NotApplicable->"当前比例没有定义。"
        null->null
    }
    if(text!=null) Body(text)
}
