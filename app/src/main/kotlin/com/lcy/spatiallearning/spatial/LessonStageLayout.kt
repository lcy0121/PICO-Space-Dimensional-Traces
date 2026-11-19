package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.LessonId
import com.pico.spatial.core.math.Vector3

/** Place each instrument by its sightline so parts at different depths still line up. */
internal class LessonStageLayout private constructor(spread: Boolean, modelDepth: Float) {
    private val left = if (spread) -.84f else -.37f
    private val right = if (spread) .80f else .40f
    private val boardDepth = if (spread) 3.6f else 3.25f

    val model = at(left, .10f, modelDepth)
    val board = at(right, .13f, boardDepth)
    val modelTitle = at(left, .505f, 3.85f)
    val boardTitle = Vector3(board.x, board.y + 1.13f, board.z)
    val summary = at(if (spread) -.90f else left, -.439f, 3.15f)
    val readout = at(right, -.435f, if (spread) 3.35f else 2.85f)
    val hub = if (spread) at(-.89f, 0f, 3.55f) else Vector3(0f, EYE_HEIGHT, -2.35f)
    val baffle = at(left, .10f, modelDepth + 1.7f)

    companion object {
        const val EYE_HEIGHT = 1.65f
        private val projection = LessonStageLayout(false, 3.85f)
        private val mapping = LessonStageLayout(false, 4.8f)
        private val projectionWithWindow = LessonStageLayout(true, 5.9f)
        private val mappingWithWindow = LessonStageLayout(true, 7.6f)

        fun forView(lesson: LessonId?, hasWindow: Boolean) = when (lesson) {
            LessonId.MAPPING -> if (hasWindow) mappingWithWindow else mapping
            else -> if (hasWindow) projectionWithWindow else projection
        }

        private fun at(horizontal: Float, vertical: Float, depth: Float) =
            Vector3(horizontal * depth, EYE_HEIGHT + vertical * depth, -depth)
    }
}
