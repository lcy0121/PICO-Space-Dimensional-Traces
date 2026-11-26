package com.lcy.spatiallearning.feature.distance

import com.lcy.spatiallearning.content.*
import com.lcy.spatiallearning.core.math.*
import com.lcy.spatiallearning.state.DistanceInspection

data class DistanceFrame(val beacons: List<Beacon>, val query: Vec2, val settings: KnnSettings,
                         val result: KnnResult, val focus: Int, val revealed: Boolean) {
    val inspected get() = beacons[focus]
    // Both fixed scales keep the five points on the same instruments across all comparisons.
    fun metricPoint(p: Vec2) = Vec2(p.x * settings.xScale * .43, p.y * .43)
    fun boardPoint(p: Vec2) = Vec2(p.x * .30, p.y * .30)
}

fun distanceFrame(data: Dataset, step: Step, parameters: Parameters, inspection: DistanceInspection,
                  blindPrediction: Boolean): DistanceFrame {
    val beacons = data.beacons()
    val query = requireNotNull(step.query)
    return DistanceFrame(beacons,query,parameters.knn,classifyNeighbors(beacons,query,parameters.knn),
        inspection.sample.coerceIn(beacons.indices),!blindPrediction || inspection.revealed)
}
