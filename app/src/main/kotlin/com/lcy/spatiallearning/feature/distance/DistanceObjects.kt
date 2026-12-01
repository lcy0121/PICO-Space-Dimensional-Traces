package com.lcy.spatiallearning.feature.distance

import com.lcy.spatiallearning.core.math.Vec2
import com.lcy.spatiallearning.spatial.InitializationCleanup
import com.lcy.spatiallearning.spatial.transform
import com.pico.spatial.core.ecs.*
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*
import kotlinx.coroutines.delay
import kotlin.math.*

/** Metric coordinates at left, original coordinates at right. Pools are shared across all steps. */
internal class DistanceObjects(private val capacity: Int, observation: Entity, comparator: Entity) {
    private val left = Entity()
    private val right = Entity()
    private val cleanup = InitializationCleanup()
    private fun <T: Resource> own(resource: T): T {
        cleanup.register { if(resource.valid) resource.close() }
        return resource
    }
    private val cube = own(MeshResource.createBox(Vector3(1f,1f,1f)))
    private val sphere = own(MeshResource.createSphere(.027f))
    private fun ink(r: Float,g: Float,b: Float) = own(UnlitMaterial.create().apply {
        setBaseColor(Color4(r,g,b,1f)); setApplyToneMapping(false)
    })
    private val cyan = ink(.22f,.85f,.96f)
    private val gold = ink(1f,.66f,.27f)
    private val ivory = ink(1f,.95f,.78f)
    private val grid = ink(.28f,.41f,.47f)
    private data class Mark(val square: Entity,val disc: Entity,val ray: Entity,val leftSquare: Entity,val voteTick: Entity)
    private val marks = mutableListOf<Mark>()
    private val arcs = mutableListOf<Entity>()
    private val qLeft = Entity()
    private val qRight = Entity()
    init {
        observation.addChild(left); comparator.addChild(right)
        left.enabled=false; right.enabled=false
        left.addChild(qLeft); right.addChild(qRight)
    }
    private fun bar(parent: Entity, material: Material, width: Float, height: Float, z: Float): Entity =
        ModelEntity(cube,material).apply {
            parent.addChild(this)
            transform().setScaleVector(Vector3(width,height,.006f))
            transform().setPosition(Vector3(0f,0f,z))
        }
    suspend fun populate(alive: ()->Boolean) {
        for(q in listOf(qLeft,qRight)) {
            bar(q,ivory,.095f,.012f,.035f); bar(q,ivory,.012f,.095f,.035f)
        }
        for(i in -2..2) {
            delay(16); if(!alive()) return
            bar(right,grid,.004f,1.58f,-.002f).transform().setPosition(Vector3(i*.30f,0f,-.002f))
            bar(right,grid,1.58f,.004f,-.002f).transform().setPosition(Vector3(0f,i*.30f,-.002f))
        }
        repeat(capacity) {
            delay(16); if(!alive()) return
            val square=bar(right,cyan,.055f,.055f,.012f)
            val disc=ModelEntity(sphere,gold).also { right.addChild(it) }
            marks.add(Mark(square,disc,bar(left,ivory,1f,.009f,.022f),bar(left,cyan,.071f,.071f,.077f),
                bar(right,ivory,.057f,.009f,.034f)))
        }
        repeat(48) { i ->
            if(i%4==0) delay(16)
            if(!alive()) return
            arcs.add(bar(right,gold,1f,.006f,.014f))
        }
    }
    private fun position(e: Entity, p: Vec2, z: Float) {
        e.transform().setPosition(Vector3(p.x.toFloat(),p.y.toFloat(),z))
    }
    private fun segment(e: Entity, a: Vec2, b: Vec2, width: Float, z: Float) {
        val dx=b.x-a.x; val dy=b.y-a.y
        position(e,Vec2((a.x+b.x)/2,(a.y+b.y)/2),z)
        e.transform().setScaleVector(Vector3(hypot(dx,dy).toFloat(),width,.005f))
        e.transform().setEulerAngles(EulerAngles(0f,0f,Math.toDegrees(atan2(dy,dx)).toFloat()))
    }
    fun apply(f: DistanceFrame?) {
        left.enabled=f!=null; right.enabled=f!=null
        if(f==null) return
        val source=f.metricPoint(f.query)
        position(qLeft,source,.02f); position(qRight,f.boardPoint(f.query),.01f)
        val included=f.result.neighbors.map { it.beacon.id }
        marks.forEachIndexed { i,m ->
            val beacon=f.beacons.getOrNull(i)
            m.square.enabled=beacon?.classB==false; m.disc.enabled=beacon?.classB==true
            m.leftSquare.enabled=m.square.enabled
            m.ray.enabled=f.revealed && beacon?.id in included
            m.voteTick.enabled=m.ray.enabled
            if(beacon!=null) {
                val record=f.boardPoint(beacon.position); val metric=f.metricPoint(beacon.position)
                position(m.square,record,.025f); position(m.disc,record,.025f)
                if(m.voteTick.enabled) position(m.voteTick,Vec2(record.x,record.y-.046),.034f)
                position(m.leftSquare,metric,.038f)
                m.leftSquare.transform().setEulerAngles(EulerAngles(0f,0f,45f))
                if(m.ray.enabled) segment(m.ray,source,metric,.010f,.025f)
            }
        }
        fun contour(i: Int): Vec2 {
            val angle=2*PI*i/arcs.size
            val r=f.result.radius
            return f.boardPoint(Vec2(f.query.x+r*cos(angle)/f.settings.xScale,f.query.y+r*sin(angle)))
        }
        arcs.forEachIndexed { i,e ->
            e.enabled=f.revealed && f.result.radius>0
            if(e.enabled) segment(e,contour(i),contour(i+1),.008f,.016f)
        }
    }
    fun close() = cleanup.close()
}
