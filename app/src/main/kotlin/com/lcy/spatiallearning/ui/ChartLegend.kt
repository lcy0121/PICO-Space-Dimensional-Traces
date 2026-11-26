package com.lcy.spatiallearning.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lcy.spatiallearning.ui.theme.LearningPalette
import com.lcy.spatiallearning.ui.theme.StationType
import com.pico.spatial.ui.design.Text

internal data class ChartCoordinates(val sample: Int, val firstAxis: String, val first: String,
                                     val secondAxis: String, val second: String, val label: String = "样本 $sample")

// The metal blade and register wells are authored in metres. The native attachments share their centres.
private val legendHeading = StationType.heading.copy(fontSize=33.sp, lineHeight=40.sp,
    shadow=Shadow(LearningPalette.recess, Offset(0f, 1f), 3f))

@Composable
internal fun OpticsLegend(projection: Boolean,title: String = if(projection) "投影与重构" else "特征映射", subtitle: String = "高度  z = t(x² + y²)") {
    Row(Modifier.size(480.dp, 108.dp).padding(start=116.dp, end=12.dp),
        verticalAlignment=Alignment.CenterVertically) {
        Column(verticalArrangement=Arrangement.spacedBy(3.dp)) {
            Text(title, style=legendHeading,
                color=LearningPalette.keyLabel)
            if (projection) {
                Row(Modifier.clearAndSetSemantics {
                    text=AnnotatedString("实心圆是原样本，空心方框是重构，十字是中心，细线是残差")
                }, horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    ProjectionMark.entries.forEach { mark -> ProjectionKey(mark) }
                }
            } else {
                Text(subtitle, style=StationType.body, color=LearningPalette.caption)
            }
        }
    }
}

private enum class ProjectionMark(val label: String) {
    SAMPLE("原样本"), RECONSTRUCTION("重构"), CENTRE("中心"), RESIDUAL("残差")
}

@Composable
private fun ProjectionKey(mark: ProjectionMark) {
    Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(4.dp)) {
        Canvas(Modifier.size(18.dp)) {
            val edge=size.minDimension
            val ink=LearningPalette.heading
            val stroke=edge*.14f
            when (mark) {
                ProjectionMark.SAMPLE -> drawCircle(LearningPalette.signalCyan, radius=edge*.42f)
                ProjectionMark.RECONSTRUCTION -> drawRect(ink, Offset(stroke,stroke),
                    Size(edge-2*stroke,edge-2*stroke), style=Stroke(stroke))
                ProjectionMark.CENTRE -> {
                    drawLine(ink, Offset(0f,center.y), Offset(edge,center.y),stroke)
                    drawLine(ink, Offset(center.x,0f), Offset(center.x,edge),stroke)
                }
                ProjectionMark.RESIDUAL -> drawLine(ink, Offset(0f,center.y),Offset(edge,center.y),stroke)
            }
        }
        Text(mark.label, style=StationType.caption.copy(fontSize=22.sp), color=LearningPalette.caption)
    }
}

@Composable
internal fun CoordinateLegend(title: String, scale: String, coordinates: ChartCoordinates?) {
    Row(Modifier.size(640.dp, 108.dp).padding(start=32.dp, end=32.dp),
        verticalAlignment=Alignment.CenterVertically) {
        Column(Modifier.weight(1f), verticalArrangement=Arrangement.spacedBy(3.dp)) {
            Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                Text(title, style=legendHeading, color=LearningPalette.keyLabel)
                coordinates?.let { Text(it.label, style=StationType.caption, color=LearningPalette.heading) }
            }
            Text(scale, style=StationType.caption, color=LearningPalette.caption)
        }
        if (coordinates != null) {
            val pair = "${coordinates.firstAxis}  ${coordinates.first}   ${coordinates.secondAxis}  ${coordinates.second}"
            Row(Modifier.clearAndSetSemantics { text=AnnotatedString(pair) },
                horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                RegisterValue(coordinates.firstAxis,coordinates.first)
                RegisterValue(coordinates.secondAxis,coordinates.second)
            }
        }
    }
}

@Composable
private fun RegisterValue(axis: String, value: String) {
    Column(Modifier.width(142.dp), horizontalAlignment=Alignment.CenterHorizontally) {
        Text(axis, style=StationType.control, color=LearningPalette.heading)
        val digits=StationType.reading.copy(fontSize=if (value.length > 7) 22.sp else 29.sp, lineHeight=34.sp)
        Text(value, style=digits, color=LearningPalette.keyLabel, maxLines=1)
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
