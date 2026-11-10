package com.lcy.spatiallearning.spatial

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.ui.PrototypeControls
import com.pico.spatial.core.ecs.event.SceneEvents
import com.pico.spatial.core.lifecycle.Cancellable
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.gesture.*
import java.util.Locale

@Composable
fun SceneHost(controller: PrototypeController) {
    val context = LocalContext.current
    // Entity construction must happen in initial after Spatial runtime initialization.
    val holder = remember { SceneHolder() }
    DisposableEffect(Unit) {
        onDispose { holder.subscription?.cancel(); holder.objects?.destroy(); holder.objects = null }
    }
    SpatialView(
        modifier = Modifier.fillMaxSize()
            .pointerInput(Unit) {
                detectSpatialTapGesture(context, TargetEntity.any { entity ->
                    val objects = holder.objects
                    entity == objects?.plane || objects?.points?.contains(entity) == true
                }) { value ->
                    val objects = holder.objects
                    val index = objects?.points?.indexOf(value.targetEntity) ?: -1
                    controller.select(if (index >= 0) "已选中样本 ${index + 1}（固定数据，不可移动）" else "已选中平面：拖动调整方向，或使用精确控件")
                }
            }
            .pointerInput(Unit) {
                detectSpatialDragGesture(context, TargetEntity.any { it == holder.objects?.plane }) { value ->
                    // Pixel displacement is a deliberate angular control, never interpreted as metres.
                    controller.change(controller.state.adjustPlane(value.dragAmount.x * 0.15, -value.dragAmount.y * 0.15))
                }
            },
        attachments = {
            AttachmentPanel("controls") { PrototypeControls(controller) }
        },
        initial = { content, attachments ->
            val objects = SceneObjects()
            holder.objects = objects
            content.addEntity(objects.root)
            attachments.entity("controls")?.let {
                it.transform().setPosition(Vector3(0f, 0.95f, -2.25f)).scaleBy(2f)
                content.addEntity(it)
            }
            objects.populate()
            objects.apply(controller.state)
            objects.logBounds()
            holder.subscription = content.subscribe(SceneEvents.Update::class.java) { event ->
                holder.record(controller.state.pointCount, event.deltaTime)
            }
        },
        update = { _, _ -> holder.objects?.apply(controller.state) }
    )
}

private class SceneHolder {
    var objects: SceneObjects? = null
    var subscription: Cancellable? = null
    private var count = 0
    private val samples = ArrayList<Float>(30)
    fun record(nextCount: Int, seconds: Float) {
        if (count != nextCount) { count = nextCount; samples.clear() }
        if (seconds <= 0f || !seconds.isFinite()) return
        samples.add(seconds * 1000f)
        if (samples.size == 30) {
            val sorted = samples.sorted()
            Log.i("P03", String.format(Locale.ROOT,
                "sceneTick points=%d n=30 meanMs=%.3f p95Ms=%.3f maxMs=%.3f", count, samples.average(), sorted[28], sorted.last()))
            samples.clear()
        }
    }
}
