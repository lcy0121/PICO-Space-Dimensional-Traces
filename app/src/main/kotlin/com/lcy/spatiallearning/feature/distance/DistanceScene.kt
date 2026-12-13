package com.lcy.spatiallearning.feature.distance

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.spatial.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

@Composable internal fun DistanceTitle(record: Boolean, f: DistanceFrame?) {
    if(record) CoordinateLegend("原坐标", "1 单位/格 · 金色等距线",f?.let {
        val p=it.inspected.position
        ChartCoordinates(it.focus+1,"x",number(p.x),"y",number(p.y),it.inspected.id)
    }) else OpticsLegend(false,"近邻观测台","十字查询点 · 方 A / 圆 B")
}

@Composable internal fun DistanceScene(view: LearningView,f: DistanceFrame?) {
    if(f==null) return
    val nav=LocalSpatialNavigator.current
    Panel(Modifier.width(980.dp).height(330.dp),bodyKey=view.context?.stepId,footer={
        Action("距离排序") { LearningWindows.open(nav,LearningWindows.DISTANCE_DATA) }
    }) {
        InstrumentReadings("欧氏距离 · 横坐标差先乘尺度", "近邻数 K",f.settings.k.toString(),
            "横轴尺度",number(f.settings.xScale))
        if(f.revealed) {
            Reading("A 类 ${f.result.votesA} 票 · B 类 ${f.result.votesB} 票 · 预测 ${f.result.prediction}")
            val change = if (view.context?.stepId == "distance.scale") {
                remember(f.beacons, f.query, f.settings) { f.scaleComparison() }
            } else null
            Caption(change ?: ("入选信标  "+f.result.neighbors.joinToString("、") { it.beacon.id }))
        } else Reading("先到「实验控制 → 自检」提交预测，再看邻居与票数。")
        Caption("查询点 (${number(f.query.x)}, ${number(f.query.y)}) · 当前查看 ${f.inspected.id}")
    }
}

@Composable internal fun DistanceDataPanel(view: LearningView) {
    val f=view.rememberExperiment().distance
    Panel(bodyLabel="距离排序正文",header={ Heading("距离排序");CloseWindow("关闭距离排序",LearningWindows.DISTANCE_DATA) }) {
        if(f==null) { Body("请先进入距离与 KNN。"); return@Panel }
        val p=f.inspected
        Body("查询点 (${number(f.query.x)}, ${number(f.query.y)}) · 横轴尺度 ${number(f.settings.xScale)}")
        Caption("距离 = √[(尺度 × 横坐标差)² + 纵坐标差²]。同距按信标编号排序。")
        Reading("查看 ${p.id}  ·  原坐标 (${number(p.position.x)}, ${number(p.position.y)})")
        if(f.revealed) f.result.ranking.forEachIndexed { i,row ->
            Action("${i+1}  ${row.beacon.id}  距离 ${number(row.distance)}  ${if(i<f.settings.k) "入选" else "候选"}",view.enabled) {
                view.act(LearningAction.InspectSample(f.beacons.indexOf(row.beacon)))
            }
        } else {
            Body("提交前按编号查看训练信标。")
            f.beacons.forEachIndexed { i,beacon -> Action("查看 ${beacon.id}",view.enabled) { view.act(LearningAction.InspectSample(i)) } }
        }
    }
}

@Composable internal fun DistanceParameters(view: LearningView,f: DistanceFrame) {
    Reading("近邻数 K = ${f.settings.k}")
    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
        listOf(1,3,5).forEach { k -> Action("K=$k",view.enabled) { view.set(Control.KNN_K,k.toDouble()) } }
    }
    Reading("横轴尺度 ×${number(f.settings.xScale)}")
    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
        listOf(.5,1.0,1.5).forEach { scale -> Action("尺度 ×${number(scale)}",view.enabled) { view.set(Control.X_SCALE,scale) } }
    }
    Parameter(view,"横轴尺度",Control.X_SCALE,f.settings.xScale,.5f..1.5f,.05)
}

@Composable internal fun DistanceReview(view: LearningView) {
    val lesson=view.service.reducer.catalog.lessons.getValue(LessonId.DISTANCE)
    val results=view.state.lessons.getValue(lesson.id).exercises
    val checks = lesson.steps.filter { !it.optional && it.exerciseId != null }
    val completed = checks.isNotEmpty() && checks.all { results[it.exerciseId]?.solved == true }
    Body(if (completed) "本专题自检完成" else "本专题自检记录")
    checks.forEach { step ->
        val progress = results[step.exerciseId] ?: ExerciseProgress()
        Caption("${step.title} · ${progress.reviewStatus()}")
    }
}
