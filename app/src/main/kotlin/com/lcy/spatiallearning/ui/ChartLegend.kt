package com.lcy.spatiallearning.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.ui.theme.LearningPalette
import com.lcy.spatiallearning.ui.theme.StationType
import com.pico.spatial.ui.design.Text

internal data class ChartCoordinates(val sample: Int, val firstAxis: String, val first: String,
                                     val secondAxis: String, val second: String)
internal enum class ChartSymbol { PROJECTION, MAPPING, COORDINATES }

/** A non-interactive instrument legend in the existing 640 × 110 dp Stage attachment. */
@Composable
internal fun ChartLegend(symbol: ChartSymbol, title: String, detail: String, coordinates: ChartCoordinates?=null) {
    val shape = RoundedCornerShape(12.dp)
    Row(Modifier.size(640.dp, 110.dp)
        .background(Brush.horizontalGradient(listOf(LearningPalette.key, LearningPalette.panel,
            LearningPalette.panel)), shape)
        .padding(horizontal=16.dp), verticalAlignment=Alignment.CenterVertically,
        horizontalArrangement=Arrangement.spacedBy(18.dp)) {
        Canvas(Modifier.size(76.dp).background(LearningPalette.recess, RoundedCornerShape(9.dp))
            .padding(9.dp)) {
            val unit = size.minDimension
            fun p(x: Float,y: Float) = Offset(x*unit,y*unit)
            val metal=LearningPalette.trim
            val light=LearningPalette.heading
            fun line(a: Float,b: Float,c: Float,d: Float,bright: Boolean=false) =
                drawLine(if(bright) light else metal,p(a,b),p(c,d),unit*.039f)
            when (symbol) {
                ChartSymbol.PROJECTION -> {
                    line(.20f,.28f,.73f,.71f)
                    drawCircle(LearningPalette.signalCyan,unit*.13f,p(.20f,.28f))
                    drawRect(light,p(.60f,.60f),Size(.23f*unit,.23f*unit),style=Stroke(unit*.055f))
                }
                ChartSymbol.MAPPING -> {
                    line(.08f,.64f,.92f,.64f)
                    line(.73f,.64f,.73f,.26f)
                    drawRect(LearningPalette.signalCyan,p(.18f,.74f),Size(.19f*unit,.19f*unit))
                    drawCircle(light,.12f*unit,p(.73f,.26f))
                }
                ChartSymbol.COORDINATES -> {
                    line(.12f,.79f,.90f,.79f,true)
                    line(.22f,.90f,.22f,.10f,true)
                    for (i in 1..3) {
                        val tick=.22f+i*.18f
                        line(tick,.73f,tick,.85f)
                        line(.16f,1.01f-tick,.28f,1.01f-tick)
                    }
                    line(.22f,.10f,.31f,.23f,true)
                    line(.90f,.79f,.78f,.70f,true)
                }
            }
        }
        Column(Modifier.weight(1f)) {
            Text(title, style=StationType.title, color=LearningPalette.heading)
            Text(detail, style=StationType.caption, color=LearningPalette.caption)
        }
        if (coordinates != null) {
            Column(Modifier.width(214.dp), horizontalAlignment=Alignment.End) {
                Text("样本 ${coordinates.sample}", style=StationType.caption, color=LearningPalette.heading)
                Text("${coordinates.firstAxis}  ${coordinates.first}   ${coordinates.secondAxis}  ${coordinates.second}",
                    style=StationType.caption.copy(fontFeatureSettings="tnum"), color=LearningPalette.keyLabel)
            }
        }
    }
}


/** Paired measurements share a baseline so the learner can compare them at a glance. */
@Composable
internal fun InstrumentReadings(description: String, firstName: String, first: String,
                               secondName: String, second: String, mode: String?=null) {
    Row(Modifier.fillMaxWidth().clearAndSetSemantics { text=AnnotatedString(description) },
        verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(28.dp)) {
        if (mode != null) Text(mode, style=StationType.control, color=LearningPalette.heading)
        InstrumentReading(firstName,first)
        InstrumentReading(secondName,second)
    }
}

@Composable
private fun InstrumentReading(label: String, value: String) {
    Row(horizontalArrangement=Arrangement.spacedBy(10.dp), verticalAlignment=Alignment.CenterVertically) {
        Text(value, style=StationType.reading.copy(fontSize=StationType.heading.fontSize, lineHeight=StationType.heading.lineHeight), color=LearningPalette.keyLabel)
        Text(label, style=StationType.caption, color=LearningPalette.caption)
    }
}
