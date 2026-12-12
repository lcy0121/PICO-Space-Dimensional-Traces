package com.lcy.spatiallearning.spatial

import com.pico.spatial.core.math.Vector3

/** What a P10 art model does in the scene; decides which procedural stand-in it retires. */
internal enum class ArtRole { MONOLITH, PLINTH, BACKDROP, HUB_MARKER, CONSOLE, CHAMBER, COMPARATOR, OPTICS_LEGEND, REGISTER_LEGEND }

/**
 * P10 offline models in assets/models share the same scene coordinates as the learning content.
 * Positions are scene metres in the LearningSceneObjects root frame (before CONTENT_FRAME_SCALE).
 * Art is decoration only: no collision, no accessibility node, no learning state.
 */
internal data class SceneArt(val id: String,val role: ArtRole,val position: Vector3) {
    val uri: String get()="asset://models/$id.glb"

    companion object {
        val stonePosition=Vector3(-1.64f,1.66f,-3.3f)
        val plinthPosition=Vector3(-1.64f,.435f,-3.3f)
        val all=listOf(
            SceneArt("monolith",ArtRole.MONOLITH,stonePosition),
            SceneArt("plinth",ArtRole.PLINTH,plinthPosition),
            SceneArt("observatory",ArtRole.BACKDROP,Vector3(0f,0f,0f)),
            SceneArt("console_chassis",ArtRole.CONSOLE,Vector3(0f,0f,0f)),
            SceneArt("optical_chamber",ArtRole.CHAMBER,Vector3(0f,0f,0f)),
            SceneArt("coordinate_comparator",ArtRole.COMPARATOR,Vector3(0f,0f,0f)),
            SceneArt("legend_optics",ArtRole.OPTICS_LEGEND,Vector3(0f,0f,0f)),
            SceneArt("legend_register",ArtRole.REGISTER_LEGEND,Vector3(0f,0f,0f)),
            // Hub-only row under the hub panel (z=-2.35). Set 0.1 m behind it so the 0.2 m deep markers never poke through.
            // P10 emulator: y 0.95 hid the 0.26 m tall markers behind the panel bottom (~y 1.10); 0.75 keeps their top below it.
            SceneArt("marker_projection",ArtRole.HUB_MARKER,Vector3(-0.30f,0.75f,-2.45f)),
            SceneArt("marker_mapping",ArtRole.HUB_MARKER,Vector3(0f,0.75f,-2.45f)),
            SceneArt("marker_distance",ArtRole.HUB_MARKER,Vector3(0.30f,0.75f,-2.45f)),
        )
    }
}
