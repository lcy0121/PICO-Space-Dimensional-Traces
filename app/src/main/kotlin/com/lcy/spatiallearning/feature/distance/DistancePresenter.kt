package com.lcy.spatiallearning.feature.distance

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.state.DistanceInspection

data class DistanceFrame(val beacons: List<Beacon>, val query: Vec2, val settings: KnnSettings,
                         val result: KnnResult, val focus: Int, val revealed: Boolean) {
    val inspected get() = beacons[focus]

    /** Compare only the metric. Hold K and the query fixed, including when revisiting this step. */
    fun scaleComparison(): String? {
        if (!revealed || settings.xScale == 1.0) return null
        val baseline = classifyNeighbors(beacons, query, settings.copy(xScale = 1.0))
        val before = baseline.neighbors.map { it.beacon.id }
        val now = result.neighbors.map { it.beacon.id }
        val entering = now - before.toSet()
        if (entering.isEmpty()) return "与原尺度相比，入选信标相同。"
        val leaving = before - now.toSet()
        return "与原尺度相比：${entering.joinToString("、")} 入选，${leaving.joinToString("、")} 退出。"
    }
    // Both fixed scales keep the five points on the same instruments across all comparisons.
    fun metricPoint(p: Vec2) = Vec2(p.x * settings.xScale * .43, p.y * .43)
    fun boardPoint(p: Vec2) = Vec2(p.x * .30, p.y * .30)
}

internal data class Contour(val center: Vec2, val radius: Double, val xScale: Double)
internal val DistanceFrame.contour: Contour?
    get() = if (revealed && result.radius > 0) Contour(query, result.radius, settings.xScale) else null

fun distanceFrame(data: Dataset, step: Step, parameters: Parameters, inspection: DistanceInspection,
                  blindPrediction: Boolean): DistanceFrame {
    val beacons = data.beacons()
    val query = requireNotNull(step.query)
    return DistanceFrame(beacons,query,parameters.knn,classifyNeighbors(beacons,query,parameters.knn),
        inspection.sample.coerceIn(beacons.indices),!blindPrediction || inspection.revealed)
}
