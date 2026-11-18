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
        Caption(if(landing.indices.size>1) "${landing.indices.size}个样本同一落点：${landing.indices.joinToString("、") { (it+1).toString() }}。" else "当前查看样本${focus+1} · 二维 ${f.points[focus].coordinates.label()}")
        if(p.zeroVariance) Caption("总方差为0，保留比例不适用。所有经过样本点的平面都能精确重构。")

        if(step.adjustable && !f.isPcaPreview) Caption("查看PCA参考后答对，会记为“参考解释后正确”。")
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
        Body("查看样本坐标")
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
        Caption("从原始点垂直走向平面，落脚处就是重构点。两点之间的距离就是残差的长度。")
        val p=f.displayed
        Body("当前保留方差 ${metric(p.retainedVariance)} · 总方差 ${metric(p.totalVariance)} · 比例 ${percentage(p.retainedRatio)}")
        Body("当前重构 MSE ${metric(p.reconstructionMse)}（各样本到重构点的距离平方，再取平均）")
        Caption("保留比例 = 保留方差 ÷ 总方差。")
        Body("手动平面：${percentage(f.manual.retainedRatio)} / MSE ${metric(f.manual.reconstructionMse)}")
        Body("PCA 参考：${percentage(f.pcaProjection?.retainedRatio)}${f.pcaProjection?.let { " / MSE ${metric(it.reconstructionMse)}" } ?: ""}")
        Caption(when {
            f.pca.zeroVariance -> "所有样本重合，总方差为0。经过这个点的每个平面都能精确重构，保留比例没有定义。"
            f.pca.nonUniquePrincipalPlane -> "多个平面都能保留同样多的方差。图中展示了其中一个最优平面。"
            f.pca.nonUniqueAxes -> "平面内两个主轴的方差相同，旋转这对轴仍得到同一个最优平面。"
            else -> "PCA寻找保留方差最大的平面。把基向量反向，得到的仍是同一个平面。"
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
        is AssessmentResult.AcceptedApproximation -> "近似解已达到本题目标。"
        is AssessmentResult.TryAgain -> if(result.feedback==com.lcy.spatiallearning.core.lesson.Feedback.VARIANCE_LOSS) {
            if(exercise?.kind==ExerciseKind.RECONSTRUCTION_RATIO)
                "当前 MSE / 总方差 = ${percentage(frame.manual.reconstructionMse/frame.manual.totalVariance)}，目标不超过 ${percentage(exercise.threshold)}。请按新数据继续调节。"
            else "当前保留 ${percentage(frame.manual.retainedRatio)}，目标至少 ${percentage(exercise?.threshold)}；还差 ${percentage(result.normalizedGap)}（比例差）。"
        } else when(exercise?.id) {
            "projection.overlap_pair" -> if(progress?.answer!=exercise.correctChoice) "这两个坐标记录了平面内的位置。再比较原始样本沿法向的坐标。" else "所选两点的二维位置还不相同。可查看坐标，再选择一对。"
            "projection.reconstruction" -> "平面两侧的样本可以投到同一个重构点。"
            "projection.retain_variance" -> "看看哪个选项描述了投影后保留下来的方差。"
            "projection.transfer_plane" -> "这一组的y坐标恒定。哪个平面能保留x和z的变化？"
            "projection.zero_variance" -> "总方差为0，保留比例是0/0，没有定义。"
            else -> "当前选择尚未对应题意，请重试或查看提示。"
        }
        is AssessmentResult.InvalidInput -> if(view.state.projection.previewPca) "请返回手动结果后检查自己的平面。" else "请先完成本题所需的点对或选项，再检查。"
        AssessmentResult.NotApplicable -> "总方差为0，保留比例没有定义。"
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
            p.solved -> "已答对"
            p.explanationViewed -> "已查看解释，尚未正确作答"
            p.attempts>0 -> "尝试未达标"
            else -> "尚未尝试"
        }
        Caption("${names[index]}：$status · 检查${p.attempts}次 / 提示${p.hintsUsed}次${if(p.explanationViewed) " / 已看解释" else ""}")
    }

}

@Composable fun ProjectionComparisonControls(view: LearningView,f: ProjectionFrame) {
    Body("手动平面与算法参考")
    Body("手动：保留 ${percentage(f.manual.retainedRatio)} · MSE ${metric(f.manual.reconstructionMse)}")
    Body("PCA：保留 ${percentage(f.pcaProjection?.retainedRatio)}${f.pcaProjection?.let { " · MSE ${metric(it.reconstructionMse)}" } ?: ""}")
    Caption("上下两行分别显示你的平面和PCA平面。查看参考后答对，会记为“参考解释后正确”。")
    Caption("关闭控制窗口，可看清空间中的样本和平面。")
    Action(if(f.isPcaPreview) "返回手动结果" else "查看PCA结果",view.enabled && f.pcaProjection!=null) {
        view.act(LearningAction.PreviewPca(!f.isPcaPreview))
    }
    val step=view.service.reducer.step(view.state)
    if(step?.adjustable==true && step.datasetId=="PROJ_BOX_B") Action("斜向对照",view.enabled) {
        val parameters=view.state.lessons.getValue(LessonId.PROJECTION).parameters
        view.act(LearningAction.SetParameters(parameters.copy(basis=PlaneBasis(Vec3.X,Vec3(0.0,.8,-.6)))))
    }
    if(f.pca.zeroVariance) Body("所有点都重合。经过这个点的每个平面都能精确重构。")
    else if(f.pca.nonUniquePrincipalPlane) Body("多个平面同样最优，图中是其中一个。")
    else if(f.pca.nonUniqueAxes) Caption("平面内的两条主轴可以旋转，保留方差始终相同。")
    val nav=LocalSpatialNavigator.current
    Action("投影数据") { nav.openWindowContainer(LearningWindows.PROJECTION_DATA,LearningWindows.TAG) }
}
