package com.lcy.spatiallearning.feature.projection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.spatial.ExperimentPresenter
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.design.PicoTheme
import java.util.Locale
import kotlin.math.abs

fun metric(value: Double): String = if(value!=0.0 && abs(value)<.0001) String.format(Locale.ROOT,"%.2e",value) else String.format(Locale.ROOT,"%.3f",value)
fun percentage(value: Double?): String = value?.let { String.format(Locale.ROOT,"%.2f%%",100*it) } ?: "不适用"
private fun Vec3.label()="(${metric(x)}, ${metric(y)}, ${metric(z)})"
private fun Vec2.label()="(${metric(x)}, ${metric(y)})"

@Composable fun ProjectionTitle(record: Boolean,frame: ProjectionFrame?=null) {
    Column(Modifier.width(640.dp).height(110.dp).background(com.lcy.spatiallearning.ui.theme.LearningPalette.panel, androidx.compose.foundation.shape.RoundedCornerShape(12.dp)).padding(horizontal=16.dp,vertical=6.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
        Text(if(record) "二维记录（u, v）" else "实心原始 · 空心重构",fontSize=28.sp,color=PicoTheme.colorScheme.labelPrimaryLight)
        Text(if(record) frame?.let { "每格 ${metric(.2/it.scale)} 数据单位" } ?: "固定数据比例尺" else "＋为中心 · 细线为残差",fontSize=20.sp,color=PicoTheme.colorScheme.labelPrimaryLight)
    }
}

/** Native Stage readout. All quantities come from one actual ProjectionFrame. */
@Composable fun ProjectionScene(view: LearningView,frame: ProjectionFrame?) {
    if(frame==null) { Spacer(Modifier.width(980.dp).height(330.dp));return }
    val nav=LocalSpatialNavigator.current
    val step=view.service.reducer.step(view.state) ?: return
    val f=frame;val p=f.displayed
    val focus=f.focusedSamples.last();val landing=f.landings.first { focus in it.indices }
    val showMetrics=step.id.substringAfter('.') in setOf("metrics","orientation","transfer","debrief","optional_zero")
    Panel(Modifier.width(980.dp).height(330.dp),bodyKey=view.context?.stepId,footer={
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("投影数据") { nav.openWindowContainer(LearningWindows.PROJECTION_DATA,LearningWindows.TAG) }
            if(step.adjustable) Action(if(f.isPcaPreview) "返回手动结果" else "查看PCA结果",view.enabled && f.pcaProjection!=null) {
                view.act(LearningAction.PreviewPca(!f.isPcaPreview))
            }
        }
    }) {
        Body(if(f.isPcaPreview) "PCA 参考 · 本题仍按手动平面检查" else "手动结果 · ${f.points.size}个原始样本 / ${f.landings.size}个不同投影位置")
        if(f.isPcaPreview) Caption("${f.points.size}个原始样本 / ${f.landings.size}个不同投影位置 · 返回手动结果后再检查")
        if(showMetrics) {
            Body("保留 ${percentage(p.retainedRatio)} · 重构 MSE ${metric(p.reconstructionMse)}")
            Caption("保留方差 ${metric(p.retainedVariance)} + MSE ${metric(p.reconstructionMse)} = 总方差 ${metric(p.totalVariance)}（数据单位²）")
            if(f.isPcaPreview) Caption("手动：${percentage(f.manual.retainedRatio)} / MSE ${metric(f.manual.reconstructionMse)}；PCA：${percentage(f.pcaProjection?.retainedRatio)} / MSE ${metric(f.pcaProjection!!.reconstructionMse)}")
        } else if(step.id=="projection.mean_plane") {
            Body("中心 μ = ${p.mean.label()} · 本组重构 MSE ${metric(p.reconstructionMse)}")
        } else if(step.id=="projection.reconstruction") {
            Body("二维 ${f.points[focus].coordinates.label()} → 重构 ${f.points[focus].reconstructed.label()}")
        }
        Caption(if(landing.indices.size>1) "${landing.indices.size}个样本同一落点：${landing.indices.joinToString("、") { (it+1).toString() }}；原始样本仍完整保留。" else "当前查看样本${focus+1} · 二维 ${f.points[focus].coordinates.label()}")
        if(p.zeroVariance) Caption("总方差为0，保留比例不适用；PCA没有有意义的主平面。")

        if(step.adjustable && !f.isPcaPreview) Caption("查看PCA参考会记录为参考解释，不计独立作答。")
    }
}

@Composable fun ProjectionDataPanel(view: LearningView) {
    val f=remember(view.state) { ExperimentPresenter.present(view.service.reducer.catalog,view.state).projection }
    var expanded by remember(view.state.currentLesson,view.service.reducer.step(view.state)?.id) { mutableStateOf(false) }
    Panel(bodyLabel="投影数据正文",bodyKey=expanded,footer={
        if(f!=null) Action(if(expanded) "收起全部样本" else "展开全部样本") { expanded=!expanded }
    },header={ Heading("投影数据");CloseWindow("关闭投影数据",LearningWindows.PROJECTION_DATA);StorageNotice(view) }) {
        if(f==null) { Body("请先进入投影专题。");return@Panel }
        if(expanded) {
            f.points.forEach { sample -> Caption("${sample.index+1}：x ${sample.original.label()} → y ${sample.coordinates.label()} → x̂ ${sample.reconstructed.label()}") }
            return@Panel
        }
        Body(if(f.isPcaPreview) "正在查看 PCA 参考" else "正在查看手动结果")
        Caption("实心点是原始样本，空心方框是重构；右侧二维记录只保存平面内的两个坐标。")
        Body("查看样本（仅查看，不代替答题选择）")
        f.points.indices.chunked(4).forEach { group -> Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
            group.forEach { i->Action("查看${i+1}",view.enabled) { view.act(LearningAction.InspectSample(i)) } }
        } }
        val point=f.points[view.state.projection.sample.coerceIn(f.points.indices)]
        Body("样本${point.index+1} · 原坐标 x = ${point.original.label()}")
        Body("中心 μ = ${f.displayed.mean.label()}")
        Body("中心化 q = x − μ = ${point.centered.label()}")
        Body("二维坐标 y = (u·q, v·q) = ${point.coordinates.label()}")
        Body("重构 x̂ = μ + u·y₁ + v·y₂ = ${point.reconstructed.label()}")
        Body("残差 x − x̂ = ${point.residual.label()}；长度 ${metric(point.residual.norm())}，平方 ${metric(point.residual.dot(point.residual))}")
        Caption("重构是平面上的代表；仅凭二维记录、中心和方向，不能唯一恢复丢失的法向信息。")
        val p=f.displayed
        Body("当前保留方差 ${metric(p.retainedVariance)} · 总方差 ${metric(p.totalVariance)} · 比例 ${percentage(p.retainedRatio)}")
        Body("当前重构 MSE ${metric(p.reconstructionMse)}（所有样本三维平方误差的平均，不再除以3）")
        Caption("比例描述相对中心的分散量，不是样本比例，也不是分类准确率。")
        Body("手动平面：${percentage(f.manual.retainedRatio)} / MSE ${metric(f.manual.reconstructionMse)}")
        Body("PCA 参考：${percentage(f.pcaProjection?.retainedRatio)}${f.pcaProjection?.let { " / MSE ${metric(it.reconstructionMse)}" } ?: ""}")
        Caption(when {
            f.pca.zeroVariance -> "零方差：没有可保留的变化，比例不适用，主平面没有方向意义。"
            f.pca.nonUniquePrincipalPlane -> "主平面不唯一：当前只显示一个最优代表；其他等价最优平面也成立。"
            f.pca.nonUniqueAxes -> "主轴不唯一：平面内方向可换，但主子空间与最优目标值不变。"
            else -> "PCA在中心化数据上求解保留方差最大的主平面；向量符号不代表不同答案。"
        })
        Caption("当前单位基 u = ${p.basis.u.label()}；v = ${p.basis.v.label()}")

    }
}

@Composable fun ProjectionResultFeedback(view: LearningView,frame: ProjectionFrame) {
    val result=view.state.feedback ?: return
    val step=view.service.reducer.step(view.state)
    val exercise=step?.exerciseId?.let { view.service.reducer.catalog.exercises.getValue(it) }
    val progress=exercise?.let { view.state.lessons.getValue(LessonId.PROJECTION).exercises[it.id] }
    val text=when(result) {
        AssessmentResult.Correct -> "本次检查正确。当前平面或判断符合题设。"
        is AssessmentResult.AcceptedApproximation -> "达到本题容差，近似结果可接受；这不表示误差为0或平面唯一。"
        is AssessmentResult.TryAgain -> if(result.feedback==com.lcy.spatiallearning.core.lesson.Feedback.VARIANCE_LOSS) {
            if(exercise?.kind==ExerciseKind.RECONSTRUCTION_RATIO)
                "当前 MSE / 总方差 = ${percentage(frame.manual.reconstructionMse/frame.manual.totalVariance)}，目标不超过 ${percentage(exercise.threshold)}。请按新数据继续调节。"
            else "当前保留 ${percentage(frame.manual.retainedRatio)}，目标至少 ${percentage(exercise?.threshold)}；还差 ${percentage(result.normalizedGap)}（比例差）。"
        } else when(exercise?.id) {
            "projection.overlap_pair" -> if(progress?.answer!=exercise.correctChoice) "落点相同不代表原始样本相同；法向分量没有被记录。" else "所选两点的二维位置还不相同。可查看坐标，再选择一对。"
            "projection.reconstruction" -> "二维记录只确定平面上的重构点，不能唯一选择原样本位于平面的哪一侧。"
            "projection.retain_variance" -> "本题优化保留方差，分类准确率是另一个目标；请重新选择依据。"
            "projection.transfer_plane" -> "请使用本组数据的结构判断方向，不能每次照搬同一个轴平面。"
            "projection.zero_variance" -> "这里是0/0，保留比例不适用；零误差不等于100%。"
            else -> "当前选择尚未对应题意，请重试或查看提示。"
        }
        is AssessmentResult.InvalidInput -> if(view.state.projection.previewPca) "请返回手动结果后检查自己的平面。" else "请先完成本题所需的点对或选项，再检查。"
        AssessmentResult.NotApplicable -> "总方差为0，保留比例不适用，不能自动记为正确。"
    }
    Body(text)
}

@Composable fun ProjectionCompletionPanel(view: LearningView) {
    val summary=projectionCompletion(view.service.reducer.catalog,view.state)
    Body(if(summary.completed) "本专题自检完成" else "本专题自检记录")
    val names=listOf("信息损失","重构与恢复","保留方差","新数据迁移")
    summary.checks.forEachIndexed { index,item ->
        val p=item.progress
        val status=when {
            p.independentCorrect -> "曾独立正确"
            p.afterExplanationCorrect -> "参考解释后正确"
            p.solved && p.hintsUsed>0 -> "提示后正确"
            p.solved -> "已正确（帮助记录不完整）"
            p.explanationViewed -> "已查看解释，尚未正确作答"
            p.attempts>0 -> "尝试未达标"
            else -> "尚未尝试"
        }
        Caption("${names[index]}：$status · 检查${p.attempts}次 / 提示${p.hintsUsed}次${if(p.explanationViewed) " / 已看解释" else ""}")
    }
    Caption("记录描述学习行为，不代表掌握认证；可跳过自检、档案或声音继续探索。")
}

@Composable fun ProjectionComparisonControls(view: LearningView,f: ProjectionFrame) {
    Body("手动平面与算法参考")
    Body("手动：保留 ${percentage(f.manual.retainedRatio)} · MSE ${metric(f.manual.reconstructionMse)}")
    Body("PCA：保留 ${percentage(f.pcaProjection?.retainedRatio)}${f.pcaProjection?.let { " · MSE ${metric(it.reconstructionMse)}" } ?: ""}")
    Caption("PCA来自当前数据的中心化协方差求解；不改手动参数，也不自动完成自检。查看参考计为参考解释，之后答对不计独立作答。")
    Caption("关闭控制窗口可查看完整空间对照；观察模型不会改变两种结果。")
    Action(if(f.isPcaPreview) "返回手动结果" else "查看PCA结果",view.enabled && f.pcaProjection!=null) {
        view.act(LearningAction.PreviewPca(!f.isPcaPreview))
    }
    val step=view.service.reducer.step(view.state)
    if(step?.adjustable==true && step.datasetId=="PROJ_BOX_B") Action("斜向对照",view.enabled) {
        val parameters=view.state.lessons.getValue(LessonId.PROJECTION).parameters
        view.act(LearningAction.SetParameters(parameters.copy(basis=PlaneBasis(Vec3.X,Vec3(0.0,.8,-.6)))))
    }
    if(f.pca.zeroVariance) Body("零方差：保留比例不适用，没有有意义的主平面。")
    else if(f.pca.nonUniquePrincipalPlane) Body("主平面不唯一；当前只是一个最优代表。")
    else if(f.pca.nonUniqueAxes) Caption("平面内主轴可不唯一，比较子空间与目标值，不比较向量符号。")
    val nav=LocalSpatialNavigator.current
    Action("投影数据") { nav.openWindowContainer(LearningWindows.PROJECTION_DATA,LearningWindows.TAG) }
}
