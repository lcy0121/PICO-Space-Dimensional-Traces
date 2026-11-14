package com.lcy.spatiallearning.spatial

import android.util.Log
import androidx.compose.ui.semantics.CustomAccessibilityAction
import com.pico.spatial.core.container.SpatialViewContent
import com.pico.spatial.core.ecs.AccessibilityComponent
import com.pico.spatial.ui.foundation.content.setAccessibilityActions
import kotlinx.coroutines.delay
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.ecs.InteractableComponent
import com.pico.spatial.core.ecs.CollisionComponent
import com.pico.spatial.core.ecs.PointLightComponent
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*

/** Native scene-lifetime resources; no textures or model downloads. Coordinates below are metres. */
class SceneObjects {
    val root = Entity()
    private val observation = Entity()
    val plane = Entity()
    val points: MutableList<Entity> = mutableListOf()
    private val pointMesh = MeshResource.createSphere(0.023f)
    private val pointMaterial = unlit(0.30f, 0.83f, 0.95f)
    private val warmMaterial = unlit(1f, 0.66f, 0.29f)
    private val frameMaterial = unlit(0.38f, 0.57f, 0.72f)
    private val planeMaterial = UnlitMaterial.create(BlendingMode.TRANSPARENT).apply {
        setBaseColor(Color4(0.20f, 0.60f, 0.78f, 1f))
        setOpacity(0.20f)
        setCullingMode(MaterialCullingMode.NONE)
        setDepthTest(true)
        setDepthWrite(false)
    }
    private var applied: PrototypeState? = null

    init {
        root.setName("p03_owner")
        // Unbounded Stage: fixed composition, no view-size fit or camera motion.
        val stoneMaterial = PhysicallyBasedMaterial.create().apply {
            setBaseColor(Color4(0.10f, 0.13f, 0.18f, 1f))
            setEmissiveColor(Color4(0.035f, 0.055f, 0.085f, 1f))
            setRoughness(0.72f)
            setMetallic(0.12f)
        }
        root.addChild(box(Vector3(0.58f, 1.75f, 0.30f), stoneMaterial, Vector3(-1.1f, 1.35f, -3.1f)).apply {
            transform().setEulerAngles(EulerAngles(0f, 14f, 0f))
        })
        root.addChild(box(Vector3(0.025f, 1.40f, 0.018f), warmMaterial, Vector3(-1.13f, 1.35f, -2.90f)))
        root.addChild(box(Vector3(0.78f, 0.08f, 0.60f), frameMaterial, Vector3(-1.1f, 0.435f, -3.1f)))
        root.addChild(box(Vector3(12f, 10f, 0.05f), unlit(0.015f, 0.023f, 0.043f), Vector3(0f, 1.7f, -4.0f)))
        val light = Entity().apply {
            components.set(PointLightComponent(Color4(1f, 0.80f, 0.55f, 1f), 2000f, 5f))
            transform().setPosition(Vector3(-0.3f, 2.6f, -1.9f))
        }
        root.addChild(light)
        observation.setName("observation_only")
        observation.transform().setPosition(Vector3(0.35f, 2.05f, -3.1f))
        root.addChild(observation)
        plane.setName("plane_direction")
        plane.addChild(ModelEntity(MeshResource.createPlane(1.45f, 1.1f), planeMaterial))
        // Edges remain visible when the plane is viewed edge-on or through its back face.
        for (y in listOf(-0.55f, 0.55f)) plane.addChild(box(Vector3(1.45f, 0.009f, 0.009f), frameMaterial, Vector3(0f, y, 0f)))
        for (x in listOf(-0.725f, 0.725f)) plane.addChild(box(Vector3(0.009f, 1.1f, 0.009f), frameMaterial, Vector3(x, 0f, 0f)))
        plane.components.set(InteractableComponent())
        plane.components.set(CollisionComponent(listOf(ShapeResource.createBox(Vector3(1.45f, 1.1f, 0.025f))), PhysicsMaterialResource()))
        observation.addChild(plane)
    }

    suspend fun populate() {
        val start = System.nanoTime()
        val hitShape = ShapeResource.createSphere(0.035f)
        val physics = PhysicsMaterialResource()
        // Deterministic 8 x 4 x 4 lattice; prefixes keep a broad spread for all three counts.
        for (i in 0.until(128)) {
            if (i % 4 == 0) delay(16) // Return to the main loop between bounded native batches.
            val cell = (i * 37) % 128
            val x = (cell % 8 - 3.5f) * 0.15f
            val y = ((cell / 8) % 4 - 1.5f) * 0.24f
            val z = ((cell / 32) - 1.5f) * 0.23f
            val point = ModelEntity(pointMesh, pointMaterial).apply {
                setName("sample_${i + 1}")
                enabled = i < 32
                transform().setPosition(Vector3(x, y, z))
                components.set(InteractableComponent())
                components.set(CollisionComponent(listOf(hitShape), physics))
            }
            observation.addChild(point)
            points.add(point)
        }
        apply(PrototypeState())
        Log.i("P03", "constructed points=128 sharedSphere=1 constructionMs=${(System.nanoTime()-start)/1e6}")
    }

    fun apply(state: PrototypeState) {
        if (state == applied) return;
        val start = System.nanoTime()
        observation.transform().setEulerAngles(EulerAngles(state.viewPitch.toFloat(), state.viewYaw.toFloat(), 0f))
        plane.transform().setEulerAngles(EulerAngles(state.planePitch.toFloat(), state.planeYaw.toFloat(), 0f))
        points.forEachIndexed { i, point -> point.enabled = i < state.pointCount }
        applied = state
        Log.i("P03", "applied count=${state.pointCount} view=${state.viewYaw},${state.viewPitch} plane=${state.planeYaw},${state.planePitch} applyMs=${(System.nanoTime()-start)/1e6}")
    }

    fun publishAccessibility(content: SpatialViewContent,controller: PrototypeController) {
        val state=controller.state
        plane.components.set(AccessibilityComponent(label="P03验证平面",value="方向${state.planeYaw},${state.planePitch}").apply { isAccessibilityElement=true })
        content.setAccessibilityActions(plane,"prototype.plane") {
            onClick(label="查看平面") { controller.select("已选中平面：拖动调整方向，或使用精确控件");true }
            customActions=listOf(CustomAccessibilityAction("增加平面方向") { controller.change(controller.state.adjustPlane(5.0,0.0));true })
        }
        points.forEachIndexed { index,point ->
            point.components.set(AccessibilityComponent(label="P03样本${index+1}",value="固定数据，不可移动").apply { isAccessibilityElement=index<state.pointCount })
            content.setAccessibilityActions(point,"prototype.sample.${index+1}") {
                onClick(label="查看样本") { controller.select("已选中样本 ${index+1}（固定数据，不可移动）");true }
            }
        }
    }

    fun logBounds() {
        Log.i("P03", "ownerBounds=${root.getVisualBounds(root)} planeBounds=${plane.getVisualBounds(root)}")
    }
    fun destroy() { root.destroy(); points.clear() }

    private fun unlit(r: Float, g: Float, b: Float) = UnlitMaterial.create().apply {
        setBaseColor(Color4(r, g, b, 1f))
        setApplyToneMapping(false)
    }
    private fun box(size: Vector3, material: Material, position: Vector3) =
        ModelEntity(MeshResource.createBox(size), material).apply { transform().setPosition(position) }
}

internal fun Entity.transform(): TransformComponent =
    requireNotNull(components[TransformComponent::class.java]) { "Missing transform on Entity" }
