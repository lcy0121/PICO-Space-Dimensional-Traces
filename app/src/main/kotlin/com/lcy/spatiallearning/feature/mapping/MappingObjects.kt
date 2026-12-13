package com.lcy.spatiallearning.feature.mapping

import com.lcy.spatiallearning.BuildConfig
import android.util.Log
import com.lcy.spatiallearning.spatial.liftTrace
import com.lcy.spatiallearning.spatial.transform
import com.lcy.spatiallearning.spatial.InitializationCleanup
import com.pico.spatial.core.ecs.*
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*
import kotlinx.coroutines.delay
import kotlin.math.*

/** Static-bound resource pools: toggling classification never unbinds the last material user. */
class MappingObjects(private val capacity: Int,observation: Entity,owner: Entity) {
    private val cleanup=InitializationCleanup()
    private val board=Entity();private val mapped=Entity()
    private val cube=owned(MeshResource.createBox(Vector3(1f,1f,1f)))
    private val sphere=owned(MeshResource.createSphere(.022f))
    private val cyan=ink(.30f,.83f,.95f);private val amber=ink(1f,.66f,.29f);private val pale=ink(1f,1f,.83f)
    private val grid=ink(.20f,.32f,.36f)
    private val axis=ink(.63f,.57f,.40f)
    private data class Point(val root: Entity,val negative: Entity,val positive: Entity,val predicted: Entity,val focus: Entity)
    private val points=mutableListOf<Point>();private val predictions=mutableListOf<Entity>();private val curve=mutableListOf<Entity>()
    private val center=Entity();private val probe=Entity();private val probe3d=ModelEntity(sphere,pale)
    private val liftGuide = bar(Vector3(.009f,1f,.009f),Vector3(0f,0f,0f),cyan)
    init {
        mapped.addChild(liftGuide)
        board.setName("mapping_original_space");owner.addChild(board)
        mapped.setName("mapping_predictions");observation.addChild(mapped)
        board.addChild(center);board.addChild(probe);mapped.addChild(probe3d)
        board.enabled=false;mapped.enabled=false
    }
    fun placeBoard(position: Vector3) { board.transform().setPosition(position) }
    suspend fun populate(alive: ()->Boolean) {
        delay(16);if(!alive()) return
        board.addChild(ModelEntity(owned(MeshResource.createPlane(1.65f,1.65f)),ink(.025f,.06f,.09f)).apply { transform().setPosition(Vector3(0f,0f,-.015f)) })
        for(i in -4..4) {
            delay(16);if(!alive()) return
            val stroke=if (i==0) axis else grid
            board.addChild(bar(Vector3(.003f,1.6f,.003f),Vector3(i*.2f,0f,0f),stroke))
            board.addChild(bar(Vector3(1.6f,.003f,.003f),Vector3(0f,i*.2f,0f),stroke))
        }
        center.addChild(bar(Vector3(.07f,.008f,.008f),Vector3(0f,0f,.008f),amber))
        center.addChild(bar(Vector3(.008f,.07f,.008f),Vector3(0f,0f,.008f),amber))
        probe.addChild(bar(Vector3(.06f,.008f,.008f),Vector3(0f,0f,0f),pale))
        probe.addChild(bar(Vector3(.008f,.06f,.008f),Vector3(0f,0f,0f),pale))
        delay(16);if(!alive()) return
        for(i in 0 until 72) {
            if(i%4==0) delay(16)
            if(!alive()) return
            val e=ModelEntity(cube,amber).apply { enabled=false };board.addChild(e);curve.add(e)
        }
        for(i in 0 until capacity) {
            delay(16);if(!alive()) return
            val root=Entity()
            val negative=bar(Vector3(.038f,.038f,.018f),Vector3(0f,0f,0f),cyan)
            val positive=ModelEntity(sphere,amber)
            val predicted=square(.075f,pale);val focus=square(.11f,amber)
            root.addChild(negative);root.addChild(positive);root.addChild(predicted);root.addChild(focus)
            root.enabled=false;board.addChild(root);points.add(Point(root,negative,positive,predicted,focus))
            val mark=square(.09f,pale).apply { enabled=false };mapped.addChild(mark);predictions.add(mark)
        }
    }
    fun apply(f: MappingFrame?, previous: MappingFrame?) {
        if (f == previous) return
        if (f == null || previous == null) {
            board.enabled = f != null
            mapped.enabled = f != null
        }
        if (f == null) return
        val focused = f.samples[f.focus]
        if (previous == null || focused.world != previous.samples[previous.focus].world) {
            val lift = focused.liftTrace()
            val length = (lift.to.y - lift.from.y).toFloat()
            liftGuide.enabled = length > .00001f
            if (length > .00001f) {
                liftGuide.transform().setPosition(Vector3(lift.from.x.toFloat(), ((lift.from.y + lift.to.y)/2).toFloat(), lift.from.z.toFloat()))
                liftGuide.transform().setScaleVector(Vector3(.010f,length,.010f))
            }
        }
        points.forEachIndexed { i, p ->
            val sample = f.samples.getOrNull(i)
            val old = previous?.samples?.getOrNull(i)
            val mark = predictions[i]
            if (previous == null || (sample == null) != (old == null)) p.root.enabled = sample != null
            if (previous == null || sample?.positive != old?.positive) mark.enabled = sample?.positive == true
            if (sample == null) return@forEachIndexed
            if (old?.record != sample.record) p.root.transform().setPosition(Vector3(sample.record.x.toFloat(),sample.record.y.toFloat(),.01f))
            if (old?.world != sample.world) mark.transform().setPosition(Vector3(sample.world.x.toFloat(),sample.world.y.toFloat(),sample.world.z.toFloat()))
            if (old?.expected != sample.expected) {
                p.negative.enabled = !sample.expected
                p.positive.enabled = sample.expected
            }
            if (old?.positive != sample.positive) p.predicted.enabled = sample.positive
            if (old == null || (previous.focus == i) != (f.focus == i)) p.focus.enabled = i == f.focus
        }
        if (previous == null || previous.drawnRadius != f.drawnRadius) {
            val radius = f.drawnRadius
            center.enabled = radius == 0.0
            val visible = radius != null && radius > 0
            val wasVisible = (previous?.drawnRadius ?: 0.0) > 0
            val r = (radius ?: 0.0) * .18
            val scale = Vector3((2*r*sin(PI/72)).toFloat(),.007f,.007f)
            curve.forEachIndexed { i, e ->
                if (previous == null || visible != wasVisible) e.enabled = visible
                if (!visible) return@forEachIndexed
                val a=2*PI*i/72;val b=2*PI*(i+1)/72
                val x=r*(cos(a)+cos(b))/2;val y=r*(sin(a)+sin(b))/2
                e.transform().setPosition(Vector3(x.toFloat(),y.toFloat(),.008f))
                e.transform().setScaleVector(scale)
                if (!wasVisible) e.transform().setEulerAngles(EulerAngles(0f,0f,Math.toDegrees((a+b)/2+PI/2).toFloat()))
            }
        }
        if (previous == null || previous.probe != f.probe) {
            probe.enabled=f.probe!=null;probe3d.enabled=f.probe!=null
            f.probe?.let { p->probe.transform().setPosition(Vector3(p.record.x.toFloat(),p.record.y.toFloat(),.018f));probe3d.transform().setPosition(Vector3(p.world.x.toFloat(),p.world.y.toFloat(),p.world.z.toFloat())) }
        }
        if (BuildConfig.DEBUG) {
            Log.i("P08","mapping points=${f.samples.size} t=${f.amount} h=${f.height} correct=${f.correct} boundary=${f.boundary} circleVisible=${f.circleVisible} focus=${f.focus} capacity=$capacity")
        }
    }
    private fun square(size: Float,material: Material)=Entity().apply {
        for(sign in listOf(-1f,1f)) {
            addChild(bar(Vector3(size,.005f,.005f),Vector3(0f,sign*size/2,.006f),material))
            addChild(bar(Vector3(.005f,size,.005f),Vector3(sign*size/2,0f,.006f),material))
        }
    }
    private fun bar(size: Vector3,position: Vector3,material: Material)=ModelEntity(cube,material).apply { transform().setScaleVector(size);transform().setPosition(position) }
    fun close() { cleanup.close();Log.i("P08","mapping-resources-closed") }
    private fun <T: Resource> owned(resource: T): T {
        cleanup.register { if(resource.valid) resource.close() }
        return resource
    }
    private fun ink(r: Float,g: Float,b: Float)=owned(UnlitMaterial.create().apply { setBaseColor(Color4(r,g,b,1f));setApplyToneMapping(false);setCullingMode(MaterialCullingMode.NONE) })
}
