package com.lcy.spatiallearning.spatial

/** P03 control state only. Projection/PCA calculation belongs to P04. Angles are degrees. */
data class PrototypeState(
    val pointCount: Int = 32,
    val planeYaw: Double = 0.0,
    val planePitch: Double = 0.0,
    val viewYaw: Double = 0.0,
    val viewPitch: Double = 0.0,
    val reducedMotion: Boolean = true,
) {
    fun observe(yaw: Double, pitch: Double): PrototypeState =
        if (!yaw.isFinite() || !pitch.isFinite()) this else copy(
            viewYaw = (viewYaw + yaw).coerceIn(-60.0, 60.0),
            viewPitch = (viewPitch + pitch).coerceIn(-35.0, 35.0))
    fun adjustPlane(yaw: Double, pitch: Double): PrototypeState =
        if (!yaw.isFinite() || !pitch.isFinite()) this else copy(
            planeYaw = (planeYaw + yaw).coerceIn(-90.0, 90.0),
            planePitch = (planePitch + pitch).coerceIn(-75.0, 75.0))
    fun resetPlane() = copy(planeYaw = 0.0, planePitch = 0.0)
    fun resetView() = copy(viewYaw = 0.0, viewPitch = 0.0)
    fun withCount(count: Int) = if (count in listOf(32, 64, 128)) copy(pointCount = count) else this
}
