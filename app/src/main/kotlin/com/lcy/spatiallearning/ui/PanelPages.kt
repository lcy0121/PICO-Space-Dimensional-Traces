package com.lcy.spatiallearning.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest
import kotlin.math.roundToInt

/** Pack whole text blocks and control rows into the measured viewport, keeping native scrolling. */
@Composable
internal fun PanelPages(modifier: Modifier, label: String?, content: @Composable () -> Unit) {
    val scroll = rememberScrollState()
    val scope = rememberCoroutineScope()
    BoxWithConstraints(modifier.fillMaxWidth()) {
        val fullHeight = constraints.maxHeight
        val barHeight = with(LocalDensity.current) { 60.dp.roundToPx() }
        var naturalHeight by remember { mutableIntStateOf(0) }
        val paged = naturalHeight > fullHeight && fullHeight > 2 * barHeight
        val pageHeight = (if (paged) fullHeight - barHeight else fullHeight).coerceAtLeast(1)
        val page by remember(scroll,pageHeight) {
            derivedStateOf { (scroll.value.toFloat() / pageHeight).roundToInt() }
        }
        val limit = scroll.maxValue
        val last = if (limit == Int.MAX_VALUE) 0 else (limit + pageHeight - 1) / pageHeight

        // Keep the native scroll owner for wheel, drag and accessibility. Finish a gesture
        // on a page boundary so a resting window shows complete controls.
        LaunchedEffect(paged,pageHeight,limit) {
            if (!paged || limit == Int.MAX_VALUE) return@LaunchedEffect
            var settled = (scroll.value / pageHeight).coerceIn(0,last)
            snapshotFlow { if (scroll.isScrollInProgress) null else scroll.value }.collectLatest { offset ->
                if (offset == null) return@collectLatest
                if (offset % pageHeight == 0) {
                    settled = offset / pageHeight
                } else {
                    delay(180)
                    val nearest = (offset.toFloat() / pageHeight).roundToInt()
                    val target = when {
                        nearest != settled -> nearest
                        offset > settled * pageHeight -> settled + 1
                        else -> settled - 1
                    }
                    scroll.scrollTo((target.coerceIn(0,last) * pageHeight).coerceAtMost(limit))
                }
            }
        }

        Column(Modifier.fillMaxSize()) {
            Layout(content=content,modifier=Modifier.weight(1f).fillMaxWidth().verticalScroll(scroll)
                .semantics { if (label != null) contentDescription = label }) { items, bounds ->
                val children = items.map { it.measure(bounds.copy(minWidth=0,minHeight=0)) }
                val gap = 14.dp.roundToPx()
                val total = children.sumOf { it.height } + gap * (children.size - 1).coerceAtLeast(0)
                naturalHeight = total
                val positions = IntArray(children.size)
                var bottom = 0
                children.forEachIndexed { index, child ->
                    var top = if (index == 0) 0 else bottom + gap
                    if (paged && index > 0) {
                        val nextBoundary = ((bottom - 1).coerceAtLeast(0) / pageHeight + 1) * pageHeight
                        if (top + child.height > nextBoundary) top = nextBoundary
                    }
                    positions[index] = top
                    bottom = top + child.height
                }
                // A block taller than a page spans consecutive viewports; all of its text remains reachable.
                val height = if (paged) ((bottom + pageHeight - 1) / pageHeight) * pageHeight else bottom
                layout(bounds.maxWidth, height.coerceAtLeast(bounds.minHeight)) {
                    children.forEachIndexed { i, child -> child.placeRelative(0,positions[i]) }
                }
            }
            if (paged) Row(Modifier.fillMaxWidth().height(60.dp),
                verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                Action("正文上页",page > 0) { scope.launch { scroll.scrollTo((page-1)*pageHeight) } }
                Caption("${page+1} / ${last+1}")
                Action("正文下页",page < last) { scope.launch { scroll.scrollTo((page+1)*pageHeight) } }
            }
        }
    }
}
