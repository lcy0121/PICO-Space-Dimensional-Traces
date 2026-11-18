package com.lcy.spatiallearning.feature.archive

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.content.ArchiveFragment
import com.lcy.spatiallearning.core.lesson.*
import com.lcy.spatiallearning.state.*
import com.lcy.spatiallearning.ui.*

/** Reading and matching use the shared learning state; navigation never moves the experiment. */
@Composable fun ArchivePanel(view: LearningView) {
    val content=view.service.reducer.catalog.archive
    val fragment=content.fragments[view.state.archive.clueId]
    var focus by remember(fragment?.clueId) { mutableStateOf(fragment?.rows?.firstOrNull()?.id) }
    val ending=view.state.archive.showEnding
    val complete=archiveComplete(content.fragments.keys,view.state.clues.keys)
    // A new archive page starts at its own scroll position; source focus stays local.
    key(fragment?.clueId,ending,view.state.archive.review,fragment?.clueId?.let { view.state.clues[it] }) {
    Panel(bodyLabel="档案正文",footer={
        if(fragment!=null && !ending && (fragment.clueId !in view.state.clues || view.state.archive.review)) {
            Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                Action("检查对应",view.enabled) { view.act(LearningAction.CheckArchive(fragment.clueId)) }
                Action("提示关系",view.enabled) { view.act(LearningAction.HintArchive(fragment.clueId)) }
                Action("直接查看",view.enabled) { view.act(LearningAction.DiscoverClue(fragment.clueId,true)) }
            }
        }
    },header={
        Heading("中枢档案")
        Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
            CloseWindow("关闭档案",LearningWindows.ARCHIVE)
            if(fragment!=null || ending) Action("档案目录",view.enabled) { view.act(LearningAction.OpenArchiveClue()) }
        }
        Caption("虚构档案 · 可选阅读与线索 · 已收集 ${view.state.clues.size}/${content.fragments.size}")
        StorageNotice(view)
        if(fragment!=null) ArchiveFeedback(view,fragment)
    }) {
        when {
            ending && complete -> { Heading(content.endingTitle);Body(content.ending);Caption("两份附注已收集，可随时返回任一专题。") }
            fragment==null -> {
                Body(content.introduction)
                Caption("每份附注可尝试对应关系，或直接查看；都不影响专题与数学自检。")
                for(f in content.fragments.values) {
                    Action("阅读附注：${f.title}",view.enabled,Modifier.fillMaxWidth()) { view.act(LearningAction.OpenArchiveClue(f.clueId)) }
                    Caption(if(f.clueId !in view.state.clues) "尚未收集" else if(view.state.clues[f.clueId]==true) "已收集 · 曾直接查看" else "已收集 · 匹配收集")
                }
                if(complete) Action("阅读短结尾",view.enabled) { view.act(LearningAction.ReadArchiveEnding) }
                else Caption("短结尾随两份附注展开；可任意顺序收集，也可直接查看。")
            }
            fragment.clueId in view.state.clues && !view.state.archive.review -> {
                Column(verticalArrangement=Arrangement.spacedBy(10.dp)) {
                    Heading(fragment.title)
                    Body(fragment.text)
                    Caption(if(view.state.clues[fragment.clueId]==true) "来源：曾直接查看" else "来源：匹配收集")
                    if(view.state.clues[fragment.clueId]==true) for(row in fragment.rows)
                        Caption("${row.label} → ${fragment.choices.single { it.id==row.optionId }.text}")
                    Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                        Action("重做对应",view.enabled) { view.act(LearningAction.ReviewArchive(fragment.clueId)) }
                        if(view.state.clues[fragment.clueId]!=true) Action("查看对应说明",view.enabled) { view.act(LearningAction.DiscoverClue(fragment.clueId,true)) }
                    }
                }
            }
            else -> {
                Heading(fragment.title)
                Body(fragment.hints.getOrNull(view.state.archive.hintsUsed-1) ?: fragment.task)
                Caption("先选记录，再选用途。当前：${fragment.rows.firstOrNull { it.id==focus }?.label.orEmpty()} · 提示 ${view.state.archive.hintsUsed}/${fragment.hints.size}")
                Row(horizontalArrangement=Arrangement.spacedBy(16.dp)) {
                    Column(Modifier.weight(.36f),verticalArrangement=Arrangement.spacedBy(12.dp)) {
                        fragment.rows.forEach { row ->
                            Action((if(focus==row.id) "● " else "")+row.label,view.enabled,Modifier.fillMaxWidth().semantics {
                                contentDescription="档案记录：${row.label}";selected=focus==row.id
                                stateDescription=fragment.choices.firstOrNull { it.id==view.state.archive.matches[row.id] }?.text ?: "尚未对应"
                            }) { focus=row.id }
                        }
                    }
                    Column(Modifier.weight(.64f),verticalArrangement=Arrangement.spacedBy(12.dp)) {
                        fragment.choices.forEach { option ->
                            Action(option.text,view.enabled && focus!=null,Modifier.fillMaxWidth()) {
                                focus?.let { view.act(LearningAction.MatchArchive(fragment.clueId,it,option.id)) }
                            }
                        }
                    }
                }
                for(row in fragment.rows) Caption("${row.label} → ${fragment.choices.firstOrNull { it.id==view.state.archive.matches[row.id] }?.text ?: "尚未对应"}")

                Caption("匹配与查看均不记录为数学自检正确；重置实验不会清除已收集附注。")
            }
        }
    }
    }
}

@Composable private fun ArchiveFeedback(view: LearningView,fragment: ArchiveFragment) {
    val a=view.state.archive
    val result=a.result
    val labels: (Set<String>)->String = { ids -> fragment.rows.filter { it.id in ids }.joinToString("、") { it.label } }
    val message=when(result) {
        ArchiveMatchResult.Matched -> "对应成立，附注已收集。"
        is ArchiveMatchResult.Incomplete -> "请先对应：${labels(result.rows)}。"
        is ArchiveMatchResult.Mismatch -> "请重新比较：${labels(result.rows)}。可提示或直接查看。"
        ArchiveMatchResult.InvalidSelection -> "选择已变化，请重新对应。"
        null -> if(fragment.clueId in view.state.clues) "附注已保存在本机，可反复阅读。" else "尚未收集；可以匹配，也可以直接查看。"
    }
    Caption(message)
}
