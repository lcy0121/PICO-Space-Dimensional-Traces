package com.lcy.spatiallearning.feature.hub

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.lcy.spatiallearning.core.lesson.isSuccessful
import com.lcy.spatiallearning.R
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.spatial.*
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator

@Composable
fun HubScene(view: LearningView) {
    val navigator=LocalSpatialNavigator.current
    val lesson=view.state.currentLesson
    val step=lesson?.let { view.state.lessons.getValue(it).stepId }
    val app=androidx.compose.ui.platform.LocalContext.current.applicationContext as com.lcy.spatiallearning.platform.SpatialApplication
    DisposableEffect(app) { onDispose { app.audio.closeStage() } }
    SideEffect { app.audio.update(view.state.settings,step) }
    val exerciseId = view.service.reducer.step(view.state)?.exerciseId
    val attempts = view.state.lessons[lesson]?.exercises?.get(exerciseId)?.attempts
    LaunchedEffect(step, attempts, view.state.feedback) {
        view.state.feedback?.let { app.audio.assessment(it.isSuccessful) }
    }
    // Fixed id+tag reuses each native window. Context windows close when their data context leaves.
    LaunchedEffect(lesson,step) {
        navigator.closeWindowContainer(LearningWindows.ARCHIVE,LearningWindows.TAG)
        navigator.closeWindowContainer(LearningWindows.INFO,LearningWindows.TAG)
        navigator.closeWindowContainer(LearningWindows.CONTROLS,LearningWindows.TAG)
        navigator.closeWindowContainer(LearningWindows.PROJECTION_DATA,LearningWindows.TAG)
        navigator.closeWindowContainer(LearningWindows.DISTANCE_DATA,LearningWindows.TAG)
        navigator.closeWindowContainer(LearningWindows.MAPPING_DATA,LearningWindows.TAG)
    }
    NativeLearningScene(view) {
        if(lesson==null) HubPanel(view) else LessonSummary(view)
    }
}

@Composable
private fun HubPanel(view: LearningView) {
    val nav=LocalSpatialNavigator.current
    val scope=rememberCoroutineScope()
    var confirmExit by remember { mutableStateOf(false) }
    val prompt=exitPrompt(view.storage,view.inputStatus.pending)
    if(confirmExit) {
        Panel(Modifier.width(700.dp).height(600.dp)) {
            Heading("离开学习空间？")
            Body(prompt.message)
            StorageNotice(view)
            Action("继续留在这里") { confirmExit=false }
            Action("离开学习空间",prompt.enabled) {
                scope.launch {
                    nav.closeWindowContainer(LearningWindows.ARCHIVE,LearningWindows.TAG)
                    nav.closeWindowContainer(LearningWindows.SETTINGS,LearningWindows.TAG)
                    nav.closeStage()
                }
            }
        }
        return
    }
    Panel(Modifier.width(700.dp).height(680.dp),footer={
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("中枢档案",view.enabled,icon=R.drawable.ic_archive) {
                view.act(com.lcy.spatiallearning.state.LearningAction.OpenArchiveClue())
                LearningWindows.open(nav,LearningWindows.ARCHIVE)
            }
            if(view.state.lastLesson!=null) {
                Action("继续上次探索",view.enabled) { view.send(InputIntent.Resume) }
            }
        }
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            Action("设置与进度") { LearningWindows.open(nav,LearningWindows.SETTINGS) }
            Action("退出应用") { confirmExit=true }
            // Saving must not push the third course to another page.
            if (view.inputStatus.pending > 0) Caption("正在保存…")
        }
    }) {
        HubMasthead()
        StorageNotice(view,showPending=false)
        for(id in LessonId.entries) {
            val lesson=view.service.reducer.catalog.lessons.getValue(id)
            val progress=view.state.lessons.getValue(id)
            val (question,icon)=when(id) {
                LessonId.PROJECTION -> "压成二维时，保留了什么，又丢失了什么？" to R.drawable.ic_projection
                LessonId.MAPPING -> "换一种表示，为什么更容易分开？" to R.drawable.ic_mapping
                LessonId.DISTANCE -> "同一个信标，为什么会得到两种预测？" to R.drawable.ic_distance
            }
            CourseKey(
                lesson=id, visited=progress.visited.size, steps=lesson.steps.size,
                title=lesson.title, action=if (progress.visited.isEmpty()) "开始探索" else "继续探索",
                question=question, icon=icon,
                enabled=view.enabled
            ) { view.send(InputIntent.Open(id)) }
        }
    }
}
