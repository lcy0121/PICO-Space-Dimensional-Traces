package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.core.math.Vec3
import com.lcy.spatiallearning.feature.mapping.MappingSample

/** Both ends are in the observation instrument's local frame. A camera turn cannot change them. */
internal data class TraceLeg(val from: Vec3, val to: Vec3)
internal fun MappingSample.liftTrace() = TraceLeg(Vec3(world.x, -.65, world.z), world)

internal fun ExperimentFrame.traceLegs(): List<TraceLeg> {
    projection?.inspected?.let { return listOf(TraceLeg(it.worldOriginal, it.worldReconstructed)) }
    mapping?.let { return listOf(it.samples[it.focus].liftTrace()) }
    val f = distance ?: return emptyList()
    if (!f.revealed) return emptyList()
    val q = f.metricPoint(f.query)
    return f.result.neighbors.map { neighbor ->
        val target = f.metricPoint(neighbor.beacon.position)
        TraceLeg(Vec3(q.x, q.y, .055), Vec3(target.x, target.y, .055))
    }
}
