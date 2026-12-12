package com.lcy.spatiallearning.ui.theme

import androidx.compose.ui.graphics.Color
import com.lcy.spatiallearning.content.LessonId

/** Opaque graphite with champagne trim; scientific swatches stay on the experiment itself. */
object LearningPalette {
    val signalCyan=Color(0xFF65D9EC) // design-style: fixed-figma-color P10 sample glyph
    val panel=Color(0xFF1D1E21) // design-style: fixed-figma-color P10 black-gold instrument finish
    val trim=Color(0xFF8E7858) // design-style: fixed-figma-color P10 black-gold instrument finish
    val heading=Color(0xFFFFE1AE) // design-style: fixed-figma-color P10 black-gold instrument finish
    val recess=Color(0xFF101317) // design-style: fixed-figma-color P10 black-gold instrument finish
    val steel=Color(0xFF645F56) // design-style: fixed-figma-color P10 black-gold instrument finish
    val key=Color(0xFF413E39) // design-style: fixed-figma-color P10 black-gold instrument finish
    val panelTop=Color(0xFF222933) // design-style: fixed-figma-color P14 blue graphite
    val panelBase=Color(0xFF14181F) // design-style: fixed-figma-color P14 blue graphite
    val course=Color(0xFF303640) // design-style: fixed-figma-color P14 course selection
    val track=Color(0xFF59616C) // design-style: fixed-figma-color P14 inactive scale
    private val blueIce=Color(0xFF9EE5F1) // design-style: fixed-figma-color P14 course instrument
    private val jade=Color(0xFF9FE1C0) // design-style: fixed-figma-color P14 course instrument
    fun accent(id: LessonId?)=when(id) {
        LessonId.PROJECTION -> blueIce
        LessonId.MAPPING -> jade
        LessonId.DISTANCE, null -> heading
    }
    val keyLabel=Color(0xFFF5EBDD) // design-style: fixed-figma-color P10 black-gold instrument finish
    val caption=Color(0xFFE0D6C9) // design-style: fixed-figma-color P10 black-gold instrument finish
}
