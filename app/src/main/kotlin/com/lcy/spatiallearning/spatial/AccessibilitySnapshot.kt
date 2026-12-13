package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.Parameters
import com.lcy.spatiallearning.content.Step
import com.lcy.spatiallearning.state.ObservationState

/** InputContext includes the generation captured by the published action callbacks. */
internal data class AccessibilitySnapshot(
    val context: InputContext?, val step: Step?, val enabled: Boolean,
    val observation: ObservationState, val parameters: Parameters?, val preview: Boolean,
    val frame: ExperimentFrame
) {
    private fun targetsChanged(old: AccessibilitySnapshot) =
        context != old.context || step != old.step || enabled != old.enabled

    fun planeChanged(old: AccessibilitySnapshot?) = old == null || targetsChanged(old) ||
        observation != old.observation || parameters != old.parameters || preview != old.preview

    // Null means a hidden pool slot. Coordinates in the description are the original data.
    fun sampleChanged(old: AccessibilitySnapshot?, index: Int) = old == null || targetsChanged(old) ||
        frame.samples.getOrNull(index)?.selected != old.frame.samples.getOrNull(index)?.selected ||
        frame.distance?.beacons?.getOrNull(index)?.id != old.frame.distance?.beacons?.getOrNull(index)?.id
}
