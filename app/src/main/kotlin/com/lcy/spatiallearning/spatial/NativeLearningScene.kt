package com.lcy.spatiallearning.spatial

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import com.lcy.spatiallearning.ui.LearningView
import com.lcy.spatiallearning.feature.projection.*
import com.lcy.spatiallearning.feature.mapping.*
import com.lcy.spatiallearning.content.LessonId
import com.pico.spatial.core.ecs.*
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.gesture.*
import kotlinx.coroutines.delay

@Composable
fun NativeLearningScene(view: LearningView,primary: @Composable ()->Unit) {
    val context=LocalContext.current
    val holder=remember { LearningSceneHolder() }
    val frame=remember(view.state) { ExperimentPresenter.present(view.service.reducer.catalog,view.state) }
    val key=view.context
    DisposableEffect(Unit) { onDispose { holder.publication.dispose();holder.objects?.destroy();holder.objects=null;holder.panel=null;holder.projectionPanels.clear() } }
    SpatialView(
        modifier=Modifier.fillMaxSize()
            .pointerInput(key) {
                detectSpatialTapGesture(context,TargetEntity.any { entity->key!=null && holder.objects?.points?.contains(entity)==true }) { value->
                    val index=holder.objects?.points?.indexOf(value.targetEntity) ?: -1
                    if(index>=0 && key!=null) view.input.submit(InputIntent.ToggleSample(index,key))
                }
            }
            .pointerInput(key,view.mode) {
                detectSpatialDragGesture(context,TargetEntity.any { entity->key!=null &&
                    (entity==holder.objects?.plane || (view.mode==ManipulationMode.OBSERVE && holder.objects?.points?.contains(entity)==true)) }) { value->
                    if(key!=null) view.input.submit(InputIntent.Drag(value.dragAmount.x.toDouble(),value.dragAmount.y.toDouble(),view.mode,key))
                }
            },
        attachments={
            AttachmentPanel("learning-primary") { primary() }
            AttachmentPanel("projection-original-title") { if(frame.lesson==LessonId.MAPPING) MappingTitle(false) else ProjectionTitle(false) }
            AttachmentPanel("projection-record-title") { if(frame.lesson==LessonId.MAPPING) MappingTitle(true) else ProjectionTitle(true,frame.projection) }
            AttachmentPanel("projection-readout") { if(frame.lesson==LessonId.MAPPING) MappingScene(view,frame.mapping) else ProjectionScene(view,frame.projection) }
        },
        initial=initial@{ content,attachments->
            if(holder.publication.disposed) return@initial
            holder.publication.seed(frame)
            val objects=LearningSceneObjects(view.service.reducer.catalog.datasets.values.maxOf { it.points.size })
            holder.objects=objects
            content.addEntity(objects.root)
            holder.panel=attachments.entity("learning-primary")
            holder.panel?.let { it.transform().scaleBy(2.25f);content.addEntity(it) }
            for((id,position) in listOf(
                "projection-original-title" to Vector3(.20f,2.87f,-3.2f),
                "projection-record-title" to Vector3(1.93f,2.87f,-3.75f),
                "projection-readout" to Vector3(.65f,.70f,-2.7f))) {
                attachments.entity(id)?.let {
                    it.transform().setPosition(position);it.transform().scaleBy(if(id=="projection-readout") 2.6f else 3.0f)
                    it.enabled=false;holder.projectionPanels.add(it);content.addEntity(it)
                }
            }
            objects.populate { !holder.publication.disposed }
            val latest=holder.publication.ready() ?: return@initial
            objects.apply(latest)
            holder.place(latest.lesson)
            Log.i("P06","scene-created owner=1 capacity=${objects.points.size} bounds=${objects.root.getVisualBounds(objects.root)}")
        },
        update={ _,_->holder.publication.offer(frame)?.let { holder.objects?.apply(it) };holder.place(frame.lesson) }
    )
}
private class LearningSceneHolder {
    val publication=ScenePublication<ExperimentFrame>()
    var objects: LearningSceneObjects?=null
    var panel: Entity?=null
    val projectionPanels=mutableListOf<Entity>()
    private var lesson: LessonId?=null
    private var positioned=false
    fun place(id: LessonId?) {
        val active=id!=null
        projectionPanels.forEach { it.enabled=id!=null }
        if(id==lesson && positioned) return
        panel?.transform()?.setPosition(if(active) Vector3(-.95f,1.35f,-2.3f) else Vector3(0f,1.65f,-2.35f))
        if(panel!=null) { lesson=id;positioned=true }
    }
}

/** One stable native owner and one bounded point pool. Topic switches never accumulate objects. */
private class LearningSceneObjects(private val capacity: Int) {
    val root=Entity()
    private val observation=Entity()
    val plane=Entity()
    val points=mutableListOf<Entity>()
    // Material slot swaps can temporarily leave zero native users. Kotlin fields do not retain them.
    private val cyan=unlit(.30f,.83f,.95f).apply { toGlobal() }
    private val amber=unlit(1f,.66f,.29f).apply { toGlobal() }
    private val selected=unlit(1f,1f,.83f).apply { toGlobal() }
    private val frameMaterial=unlit(.38f,.57f,.72f)
    private val sphere=MeshResource.createSphere(.030f)
    private var applied: ExperimentFrame?=null
    private var destroyed=false
    private val projection: ProjectionObjects
    private var mapping: MappingObjects?=null
    init {
        root.setName("learning_scene_owner")
        val stone=PhysicallyBasedMaterial.create().apply {
            setBaseColor(Color4(.10f,.13f,.18f,1f));setEmissiveColor(Color4(.035f,.055f,.085f,1f));setRoughness(.72f);setMetallic(.12f)
        }
        root.addChild(box(Vector3(.58f,1.75f,.30f),stone,Vector3(-1.35f,1.35f,-3.3f)))
        root.addChild(box(Vector3(.025f,1.4f,.018f),amber,Vector3(-1.35f,1.35f,-3.13f)))
        root.addChild(box(Vector3(.78f,.08f,.60f),frameMaterial,Vector3(-1.35f,.435f,-3.3f)))
        root.addChild(box(Vector3(12f,10f,.05f),unlit(.015f,.023f,.043f),Vector3(0f,1.7f,-4.0f)))
        root.addChild(Entity().apply {
            components.set(PointLightComponent(Color4(1f,.80f,.55f,1f),2000f,5f));transform().setPosition(Vector3(-.3f,2.6f,-1.9f))
        })
        observation.setName("observation_only")
        observation.transform().setPosition(Vector3(.70f,1.65f,-3.1f));root.addChild(observation)
        val material=UnlitMaterial.create(BlendingMode.TRANSPARENT).apply {
            setBaseColor(Color4(.20f,.60f,.78f,1f));setOpacity(.16f);setCullingMode(MaterialCullingMode.NONE);setDepthTest(true);setDepthWrite(false)
        }
        plane.addChild(ModelEntity(MeshResource.createPlane(1.65f,1.65f),material))
        for(y in listOf(-.825f,.825f)) plane.addChild(box(Vector3(1.65f,.009f,.009f),frameMaterial,Vector3(0f,y,0f)))
        for(x in listOf(-.825f,.825f)) plane.addChild(box(Vector3(.009f,1.65f,.009f),frameMaterial,Vector3(x,0f,0f)))
        plane.components.set(InteractableComponent());plane.components.set(CollisionComponent(listOf(ShapeResource.createBox(Vector3(1.65f,1.65f,.025f))),PhysicsMaterialResource()))
        observation.addChild(plane);observation.enabled=false
        projection=ProjectionObjects(capacity,observation,root)
    }
    suspend fun populate(alive: ()->Boolean) {
        val shape=ShapeResource.createSphere(.045f);val physics=PhysicsMaterialResource()
        for(i in 0 until capacity) {
            if(!alive()) return
            if(i%4==0) delay(16)
            if(!alive()) return
            val point=ModelEntity(sphere,cyan).apply {
                setName("learning_sample_${i+1}");enabled=false
                components.set(InteractableComponent());components.set(CollisionComponent(listOf(shape),physics))
            }
            observation.addChild(point);points.add(point)
        }
        projection.populate(alive)
        delay(16);if(!alive()) return
        mapping=MappingObjects(capacity,observation,root)
        mapping?.populate(alive)
    }
    fun apply(frame: ExperimentFrame) {
        if(frame==applied) return
        observation.enabled=frame.lesson!=null
        observation.transform().setPosition(if(frame.lesson!=null) Vector3(.20f,1.9f,-3.2f) else Vector3(.70f,1.65f,-3.1f))
        observation.transform().setEulerAngles(EulerAngles(frame.observation.pitch.toFloat(),frame.observation.yaw.toFloat(),0f))
        frame.plane?.let { p->
            plane.transform().setPosition(Vector3(p.position.x.toFloat(),p.position.y.toFloat(),p.position.z.toFloat()))
            plane.transform().setEulerAngles(EulerAngles(p.pitch.toFloat(),p.yaw.toFloat(),0f))
        }
        points.forEachIndexed { i,entity->
            val sample=frame.samples.getOrNull(i);entity.enabled=sample!=null
            if(sample!=null) {
                entity.transform().setPosition(Vector3(sample.position.x.toFloat(),sample.position.y.toFloat(),sample.position.z.toFloat()))
                // Swap this point's material slot; all point geometry and materials are shared.
                val color=if(sample.selected) selected else if(sample.positive) amber else cyan
                val previous=applied?.samples?.getOrNull(i)
                if(previous==null || previous.selected!=sample.selected || previous.positive!=sample.positive) {
                    entity.components[ModelComponent::class.java]?.materials?.set(0,color)
                }
            }
        }
        projection.apply(frame.projection)
        mapping?.apply(frame.mapping)
        applied=frame
        Log.i("P06","frame lesson=${frame.lesson} step=${frame.stepId} samples=${frame.samples.size} view=${frame.observation.yaw},${frame.observation.pitch} plane=${frame.plane} mse=${frame.mse} owner=1 capacity=$capacity")
    }
    fun destroy() {
        if(destroyed) return
        destroyed=true
        root.destroy();points.clear();mapping?.close();mapping=null
        listOf(cyan,amber,selected).forEach { it.close() }
        Log.i("P07","shared-palette-released valid=${listOf(cyan,amber,selected).any { it.valid }}")
        Log.i("P06","scene-destroyed owner=0")
    }
    private fun unlit(r: Float,g: Float,b: Float)=UnlitMaterial.create().apply { setBaseColor(Color4(r,g,b,1f));setApplyToneMapping(false) }
    private fun box(size: Vector3,material: Material,position: Vector3)=ModelEntity(MeshResource.createBox(size),material).apply { transform().setPosition(position) }
}
