package com.lcy.spatiallearning.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** The ROM supplies Chinese serif and sans faces. Sp units preserve the system font scale. */
internal object StationType {
    val wordmark = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Medium,
        fontSize = 68.sp, lineHeight = 80.sp, letterSpacing = 5.sp)
    val heading = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Medium,
        fontSize = 42.sp, lineHeight = 52.sp, letterSpacing = 1.sp)
    val title = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium,
        fontSize = 33.sp, lineHeight = 42.sp, letterSpacing = .4.sp)
    val body = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal,
        fontSize = 30.sp, lineHeight = 40.sp)
    val caption = TextStyle(fontFamily = FontFamily.SansSerif,
        fontSize = 25.sp, lineHeight = 33.sp, letterSpacing = .25.sp)
    val control = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium,
        fontSize = 25.sp, lineHeight = 32.sp)
    val reading = body.copy(fontFeatureSettings = "tnum", fontWeight = FontWeight.Medium)
}
