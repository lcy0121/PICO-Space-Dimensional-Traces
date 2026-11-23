package com.lcy.spatiallearning.spatial

import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.resource.MeshResource
import com.pico.spatial.core.ecs.resource.UnlitMaterial
import com.pico.spatial.core.math.Color4
import com.pico.spatial.core.math.Vector3
import kotlinx.coroutines.delay

/** Two movable hairlines on the comparator. The scale is in board metres for both topics. */
internal class CoordinateCursor(private val mount: Entity) {
    private val horizontal = Entity()
    private val vertical = Entity()
    private val ruleEdge = -.8f
    private lateinit var leftIndex: Entity
    private lateinit var bottomIndex: Entity

    suspend fun populate(alive: () -> Boolean) {
        mount.addChild(horizontal)
        mount.addChild(vertical)
        val mesh = MeshResource.createBox(Vector3(1f,1f,1f))
        val hairline = UnlitMaterial.create().apply {
            setBaseColor(Color4(.54f,.65f,.65f,1f))
            setApplyToneMapping(false)
        }
        val index = UnlitMaterial.create().apply {
            setBaseColor(Color4(.98f,.83f,.51f,1f))
            setApplyToneMapping(false)
        }
        fun mark(parent: Entity, material: UnlitMaterial, x: Float, y: Float, w: Float, h: Float) =
            ModelEntity(mesh,material).apply {
                transform().setPosition(Vector3(x,y,.003f))
                transform().setScaleVector(Vector3(w,h,.001f))
                parent.addChild(this)
            }
        val count=12
        for (i in 0 until count) {
            if (i % 4 == 0) delay(16)
            if (!alive()) return
            val t=(i+.5f)/count
            mark(horizontal,hairline,t,0f,.52f/count,.0035f)
            mark(vertical,hairline,0f,t,.0035f,.52f/count)
        }
        leftIndex=mark(mount,index,ruleEdge,0f,.031f,.009f)
        bottomIndex=mark(mount,index,0f,ruleEdge,.009f,.031f)
    }

    fun place(x: Float,y: Float) {
        // End each guide just before the selected marker so its centre remains visible.
        val width=x-ruleEdge-.040f
        val height=y-ruleEdge-.040f
        horizontal.enabled=width>0
        vertical.enabled=height>0
        horizontal.transform().setPosition(Vector3(ruleEdge,y,0f))
        vertical.transform().setPosition(Vector3(x,ruleEdge,0f))
        horizontal.transform().setScaleVector(Vector3(width.coerceAtLeast(.001f),1f,1f))
        vertical.transform().setScaleVector(Vector3(1f,height.coerceAtLeast(.001f),1f))
        leftIndex.transform().setPosition(Vector3(ruleEdge,y,.004f))
        bottomIndex.transform().setPosition(Vector3(x,ruleEdge,.004f))
    }
}
