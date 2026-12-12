package com.lcy.spatiallearning.feature.projection

import com.lcy.spatiallearning.BuildConfig
import com.lcy.spatiallearning.spatial.ExperimentPresenter
import com.lcy.spatiallearning.spatial.transform
import com.pico.spatial.core.ecs.*
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*
import kotlinx.coroutines.delay

/** Bounded native pools. Record coordinates are a separate view, not world reconstruction positions. */
class ProjectionObjects(private val capacity: Int,private val observation: Entity,owner: Entity) {
    private val reconstructionRoot=Entity()
    private val recordRoot=Entity()
    private val cube=MeshResource.createBox(Vector3(1f,1f,1f))
    private val amber=unlit(1f,.68f,.30f)
    private val pale=unlit(1f,.96f,.72f)
    private val grid=unlit(.20f,.32f,.36f)
    private val axis=unlit(.63f,.57f,.40f)
    private val recon=mutableListOf<Entity>()
    private val records=mutableListOf<Entity>()
    private val lines=mutableListOf<Entity>()
    init {
        reconstructionRoot.setName("projection_reconstruction_pool");observation.addChild(reconstructionRoot)
        // The experiment origin is the data mean; this cross is a reference, never an extra sample.
        val center=Entity().apply { setName("projection_mean_reference") }
        center.addChild(bar(Vector3(.09f,.006f,.006f),Vector3(0f,0f,0f),pale))
        center.addChild(bar(Vector3(.006f,.09f,.006f),Vector3(0f,0f,0f),pale))
        center.addChild(bar(Vector3(.006f,.006f,.09f),Vector3(0f,0f,0f),pale))
        reconstructionRoot.addChild(center)
        recordRoot.setName("projection_2d_record_pool");owner.addChild(recordRoot)
        val surface=UnlitMaterial.create().apply { setBaseColor(Color4(.025f,.06f,.09f,1f));setApplyToneMapping(false);setCullingMode(MaterialCullingMode.NONE) }
        recordRoot.addChild(ModelEntity(MeshResource.createPlane(1.65f,1.65f),surface).apply { transform().setPosition(Vector3(0f,0f,-.012f)) })
        // Fixed .2m grid; the UI reports its data-unit spacing. Never refit to projected extents.
        for(i in -4..4) {
            val material=if(i==0) axis else grid
            recordRoot.addChild(bar(Vector3(.003f,1.6f,.003f),Vector3(i*.2f,0f,0f),material))
            recordRoot.addChild(bar(Vector3(1.6f,.003f,.003f),Vector3(0f,i*.2f,0f),material))
        }
        reconstructionRoot.enabled=false;recordRoot.enabled=false
    }
    fun placeBoard(position: Vector3) { recordRoot.transform().setPosition(position) }
    suspend fun populate(alive: ()->Boolean) {
        for(i in 0 until capacity) {
            if(!alive()) return
            delay(16)
            if(!alive()) return
            val marker=hollowSquare(.060f,amber).apply { setName("reconstructed_sample_${i+1}");enabled=false }
            reconstructionRoot.addChild(marker);recon.add(marker)
            val record=hollowSquare(.045f,amber).apply { setName("record_landing_${i+1}");enabled=false }
            recordRoot.addChild(record);records.add(record)
            val residual=ModelEntity(cube,pale).apply { setName("residual_sample_${i+1}");enabled=false }
            reconstructionRoot.addChild(residual);lines.add(residual)
        }
    }
    fun apply(frame: ProjectionFrame?, previous: ProjectionFrame?) {
        if (frame == previous) return
        if (frame == null || previous == null) {
            reconstructionRoot.enabled=frame!=null;recordRoot.enabled=frame!=null
        }
        if(frame==null) return
        val angles=ExperimentPresenter.angles(frame.displayed.basis)
        // Draw one hollow reconstruction marker per distinct landing, avoiding coincident z-fighting.
        fun ProjectionFrame.representative(i: Int) = landings.any { it.indices.first() == i }
        val previousGroup = previous?.landings?.first { previous.inspected.index in it.indices }?.indices?.first()
        val inspectedGroup=frame.landings.first { frame.inspected.index in it.indices }.indices.first()
        recon.forEachIndexed { i,entity ->
            if (previous == null || previous.representative(i) != frame.representative(i)) entity.enabled = frame.representative(i)
            val size=if(i==inspectedGroup) 1.6f else 1f
            if (previous == null || (i == inspectedGroup) != (i == previousGroup)) entity.transform().setScaleVector(Vector3(size,size,size))
            val old = previous?.points?.getOrNull(i)
            frame.points.getOrNull(i)?.let { p->
                if (old?.worldReconstructed != p.worldReconstructed) entity.transform().setPosition(p.worldReconstructed.native())
                if (old == null || previous.displayed.basis != frame.displayed.basis) entity.transform().setEulerAngles(EulerAngles(angles.second.toFloat(),angles.first.toFloat(),0f))
            }
        }
        records.forEachIndexed { i,entity ->
            val landing=frame.landings.getOrNull(i)
            val old=previous?.landings?.getOrNull(i)
            if (previous == null || (old == null) != (landing == null)) entity.enabled = landing != null
            if(landing!=null) {
                if (old?.position != landing.position) entity.transform().setPosition(landing.position.native())
                val focus=landing.indices.any { it in frame.focusedSamples }
                val size=if(focus) 1.6f else 1f
                if (old == null || focus != old.indices.any { it in previous.focusedSamples }) entity.transform().setScaleVector(Vector3(size,size,size))
            }
        }
        lines.forEachIndexed { i,entity ->
            val line=frame.residuals.getOrNull(i)
            val old=previous?.residuals?.getOrNull(i)
            if (previous != null && old == line && previous.inspected.index == frame.inspected.index) return@forEachIndexed
            entity.enabled=line!=null && line.length>1e-10
            if(line!=null && line.length>1e-10) {
                entity.transform().setPosition(line.midpoint.native())
                val width=if(line.sample==frame.inspected.index) .016f else .008f
                entity.transform().setScaleVector(Vector3(width,width,line.length.toFloat()))
                entity.transform().setEulerAngles(EulerAngles(line.pitch.toFloat(),line.yaw.toFloat(),0f))
            }
        }
        if (BuildConfig.DEBUG) {
            android.util.Log.i("P07","projection points=${frame.points.size} landings=${frame.landings.size} scale=${frame.scale} preview=${frame.isPcaPreview} keep=${frame.displayed.retainedVariance} mse=${frame.displayed.reconstructionMse} residuals=${frame.residuals.count { it.length>1e-10 }} capacity=$capacity")
        }
    }
    private fun hollowSquare(size: Float,material: Material)=Entity().apply {
        for(sign in listOf(-1f,1f)) {
            addChild(bar(Vector3(size,.006f,.006f),Vector3(0f,sign*size/2,0f),material))
            addChild(bar(Vector3(.006f,size,.006f),Vector3(sign*size/2,0f,0f),material))
        }
    }
    private fun bar(size: Vector3,position: Vector3,material: Material)=ModelEntity(cube,material).apply {
        transform().setScaleVector(size);transform().setPosition(position)
    }
    private fun unlit(r: Float,g: Float,b: Float)=UnlitMaterial.create().apply { setBaseColor(Color4(r,g,b,1f));setApplyToneMapping(false) }
    private fun com.lcy.spatiallearning.core.math.Vec3.native()=Vector3(x.toFloat(),y.toFloat(),z.toFloat())
}
