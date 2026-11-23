package com.lcy.spatiallearning.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** The ROM supplies Chinese serif and sans faces. Sp units preserve the system font scale. */
internal object StationType {
    val wordmark = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Medium,
        fontSize = 62.sp, lineHeight = 76.sp, letterSpacing = 5.sp)
    val heading = TextStyle(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Medium,
        fontSize = 36.sp, lineHeight = 45.sp, letterSpacing = 1.sp)
    val title = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium,
        fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = .4.sp)
    val body = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Normal,
        fontSize = 23.sp, lineHeight = 34.sp)
    val caption = TextStyle(fontFamily = FontFamily.SansSerif,
        fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = .25.sp)
    val control = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium,
        fontSize = 21.sp, lineHeight = 28.sp)
    val reading = body.copy(fontFeatureSettings = "tnum", fontWeight = FontWeight.Medium)
}
