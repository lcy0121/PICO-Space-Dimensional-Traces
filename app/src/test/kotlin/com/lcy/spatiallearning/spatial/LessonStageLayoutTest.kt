package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.LessonId
import com.pico.spatial.core.math.Vector3
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.hypot
import kotlin.math.sqrt

class LessonStageLayoutTest {
    // Extents on the view plane at unit depth. Panel dimensions round the native surfaces up.
    private data class Rect(val left: Double, val right: Double, val bottom: Double, val top: Double) {
        fun separated(other: Rect) = right + .008 < other.left || other.right + .008 < left ||
            top + .008 < other.bottom || other.top + .008 < bottom
    }

    private data class Eye(val x: Double = 0.0, val y: Double = 0.0, val forward: Double = 0.0)

    private fun panel(p: Vector3, w: Double, h: Double, eye: Eye): Rect {
        val depth = -p.z - eye.forward
        val x = p.x - eye.x
        val y = p.y - LessonStageLayout.EYE_HEIGHT - eye.y
        return Rect((x-w/2)/depth, (x+w/2)/depth, (y-h/2)/depth, (y+h/2)/depth)
    }

    private fun housing(p: Vector3, width: Double, height: Double, xOffset: Float,
                        front: Float, back: Float, eye: Eye): Rect {
        val near = panel(Vector3(p.x+xOffset,p.y,p.z+front),width,height,eye)
        val far = panel(Vector3(p.x+xOffset,p.y,p.z+back),width,height,eye)
        return Rect(minOf(near.left,far.left),maxOf(near.right,far.right),
            minOf(near.bottom,far.bottom),maxOf(near.top,far.top))
    }

    // Project the sphere enclosing every rotation of the plane, including the frame around it.
    // In mapping the horizontal plane can also move to h=12, or 0.91 m above the model origin.
    private fun experiment(p: Vector3, lesson: LessonId, eye: Eye): Rect {
        val halfDiagonal = hypot(.831, .831)
        val radius = if (lesson == LessonId.MAPPING) hypot(halfDiagonal, .92) else halfDiagonal
        val depth = -p.z - eye.forward
        fun limits(axis: Double): Pair<Double,Double> {
            val divisor = depth * depth - radius * radius
            val margin = radius * sqrt(divisor + axis * axis)
            return (axis * depth - margin) / divisor to (axis * depth + margin) / divisor
        }
        val (left,right) = limits(p.x - eye.x)
        val (bottom,top) = limits(p.y - LessonStageLayout.EYE_HEIGHT - eye.y)
        return Rect(left,right,bottom,top)
    }

    // 900dp archive, rounded out from the emulator FOV at the SDK's 1.75 m default distance.
    private fun centralWindow(eye: Eye) = panel(Vector3(-.06125f,1.6675f,-1.75f), 1.5225, 1.33, eye)

    private val viewpoints = listOf(Eye()) + listOf(-.10,.10).flatMap { x ->
        listOf(-.10,.10).flatMap { y -> listOf(-.25,.25).map { z -> Eye(x,y,z) } }
    }

    @Test fun openHubWindowLeavesRoomForTheMenu() {
        for (eye in viewpoints) {
            val menu = housing(LessonStageLayout.forView(null,true).hub,1.73,1.30,.105f,.06f,-.21f,eye)
            assertTrue(menu.separated(centralWindow(eye)))
        }
    }

    @Test fun graphsTitlesAndControlsKeepTheirOwnSightlines() {
        for (lesson in listOf(LessonId.PROJECTION, LessonId.MAPPING)) {
            for (window in listOf(false,true)) {
                for (eye in viewpoints) checkSightlines(lesson, window, eye)
            }
        }
    }

    private fun checkSightlines(lesson: LessonId, window: Boolean, eye: Eye) {
        val layout = LessonStageLayout.forView(lesson,window)
        val boxes = mutableMapOf(
            "experiment" to experiment(layout.model,lesson,eye),
            "backing" to housing(layout.baffle,2.98,2.81,0f,.028f,-.23f,eye),
            "grid" to housing(layout.board,1.96,1.88,0f,.022f,-.17f,eye),
            "experiment title" to housing(layout.modelTitle,1.25,.29,0f,0f,-.055f,eye),
            "grid title" to housing(layout.boardTitle,1.61,.29,0f,0f,-.055f,eye),
            "lesson" to housing(layout.summary,1.53,1.11,.0924f,.06f,-.19f,eye),
            "results" to panel(layout.readout,2.12,.73,eye)
        )
        if (window) boxes["window"] = centralWindow(eye)
        val entries = boxes.entries.toList()
        for ((index,a) in entries.withIndex()) {
            val r = a.value
            if (eye == Eye()) assertTrue("Outside emulator field of view: ${a.key} $r",
                r.left > -1.18 && r.right < 1.18 && r.bottom > -.65 && r.top < .65)
            for (b in entries.drop(index+1)) {
                if (a.key == "experiment" && b.key == "backing") continue
                assertTrue("$lesson window=$window $eye: ${a.key} ${a.value} meets ${b.key} ${b.value}",
                    a.value.separated(b.value))
            }
        }
    }
}
