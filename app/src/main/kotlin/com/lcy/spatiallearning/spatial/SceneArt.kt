package com.lcy.spatiallearning.spatial

import com.pico.spatial.core.math.Vector3

/** What a P10 art model does in the scene; decides which procedural stand-in it retires. */
internal enum class ArtRole { MONOLITH, PLINTH, BACKDROP, HUB_MARKER }

/**
 * P10 offline art from Dimensional-Traces-P10-Art (original, script-generated GLB in assets/models).
 * Positions are scene metres in the LearningSceneObjects root frame (before CONTENT_FRAME_SCALE).
 * Art is decoration only: no collision, no accessibility node, no learning state.
 */
internal data class SceneArt(val id: String,val role: ArtRole,val position: Vector3) {
    val uri: String get()="asset://models/$id.glb"

    companion object {
        val all=listOf(
            SceneArt("monolith",ArtRole.MONOLITH,Vector3(-1.35f,1.35f,-3.3f)),
            SceneArt("plinth",ArtRole.PLINTH,Vector3(-1.35f,0.435f,-3.3f)),
            // Front-only silhouette; keeps x in [-2.3,3.3], y<4.3 empty for boards and planes. Backdrop front is z=-3.975.
            SceneArt("megastructure",ArtRole.BACKDROP,Vector3(0f,0f,-3.88f)),
            // Hub-only row under the hub panel (z=-2.35). Set 0.1 m behind it so the 0.2 m deep markers never poke through.
            // P10 emulator: y 0.95 hid the 0.26 m tall markers behind the panel bottom (~y 1.10); 0.75 keeps their top below it.
            SceneArt("marker_projection",ArtRole.HUB_MARKER,Vector3(-0.30f,0.75f,-2.45f)),
            SceneArt("marker_mapping",ArtRole.HUB_MARKER,Vector3(0f,0.75f,-2.45f)),
            SceneArt("marker_archive",ArtRole.HUB_MARKER,Vector3(0.30f,0.75f,-2.45f)),
        )
    }
}
