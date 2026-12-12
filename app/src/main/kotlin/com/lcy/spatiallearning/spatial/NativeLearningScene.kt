package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.BuildConfig
import android.os.SystemClock
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import com.lcy.spatiallearning.ui.LearningWindows
import com.lcy.spatiallearning.ui.LearningView
import com.lcy.spatiallearning.ui.rememberExperiment
import com.lcy.spatiallearning.state.ObservationState
import com.lcy.spatiallearning.ui.number
import com.lcy.spatiallearning.ui.stepTitle
import com.lcy.spatiallearning.feature.projection.*
import com.lcy.spatiallearning.feature.mapping.*
import com.lcy.spatiallearning.feature.distance.*
import com.lcy.spatiallearning.content.LessonId
import com.pico.spatial.core.ecs.*
import com.pico.spatial.core.ecs.resource.*
import com.pico.spatial.core.math.*
import androidx.compose.ui.semantics.CustomAccessibilityAction
import com.pico.spatial.core.container.SpatialViewContent
import com.pico.spatial.ui.foundation.effect3d.scale3D
import com.pico.spatial.ui.foundation.content.setAccessibilityActions
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.gesture.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

// The expanded two-column layout needs a wider SDK accessibility frame.
// Root and content transforms cancel in world space (20 * 0.05 = 1).
private const val CONTENT_FRAME_SCALE=20f

private data class SceneSnapshot(val frame: ExperimentFrame, val observation: ObservationState, val reducedMotion: Boolean)

@Composable
fun NativeLearningScene(view: LearningView,primary: (@Composable () -> Unit)) {
    val context=LocalContext.current
    val artScope=rememberCoroutineScope()
    val holder=remember { LearningSceneHolder() }
    val frame=view.rememberExperiment()
    val snapshot = SceneSnapshot(frame, view.state.observation, view.state.settings.reducedMotion)
    val layout = LessonStageLayout.forView(frame.lesson, LearningWindows.hasWindow)
    holder.view=view
    holder.layout=layout
    val key=view.context
    DisposableEffect(Unit) { onDispose { holder.publication.dispose();holder.objects?.destroy();holder.objects=null;holder.panel=null } }
    SpatialView(
        modifier=Modifier.fillMaxSize().scale3D(CONTENT_FRAME_SCALE)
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
            AttachmentPanel("projection-original-title") { if(frame.lesson==LessonId.DISTANCE) DistanceTitle(false,frame.distance) else if(frame.lesson==LessonId.MAPPING) MappingTitle(false) else ProjectionTitle(false) }
            AttachmentPanel("projection-record-title") { if(frame.lesson==LessonId.DISTANCE) DistanceTitle(true,frame.distance) else if(frame.lesson==LessonId.MAPPING) MappingTitle(true,frame.mapping) else ProjectionTitle(true,frame.projection) }
            AttachmentPanel("projection-readout") { if(frame.lesson==LessonId.DISTANCE) DistanceScene(view,frame.distance) else if(frame.lesson==LessonId.MAPPING) MappingScene(view,frame.mapping) else ProjectionScene(view,frame.projection) }
        },
        initial={ content,attachments->
            if(!holder.publication.disposed) {
                holder.publication.seed(snapshot)
                val objects=LearningSceneObjects(view.service.reducer.catalog.datasets.values.maxOf { it.points.size }, artScope)
                holder.objects=objects
                objects.root.transform().scaleBy(1f/CONTENT_FRAME_SCALE)
                content.addEntity(objects.root)
                attachments.entity("learning-primary")?.let { panel ->
                    holder.panel=panel
                    panel.transform().scaleBy(2.25f/CONTENT_FRAME_SCALE)
                    panel.components.set(AccessibilityComponent(label="学习主面板",value="专题入口与精确控件").apply { isAccessibilityElement=true })
                    content.setAccessibilityActions(panel,"learning.panel.primary") {}
                    content.addEntity(panel)
                }
                attachments.entity("projection-original-title")?.let { panel ->
                    panel.transform().scaleBy(3.0f/CONTENT_FRAME_SCALE)
                    panel.components.set(AccessibilityComponent(label="原始样本标题",value="原空间图例").apply { isAccessibilityElement=true })
                    content.setAccessibilityActions(panel,"learning.panel.original") {}
                    panel.enabled=false;holder.modelTitle=panel;content.addEntity(panel)
                }
                attachments.entity("projection-record-title")?.let { panel ->
                    panel.transform().scaleBy(3.0f/CONTENT_FRAME_SCALE)
                    panel.components.set(AccessibilityComponent(label="表示结果标题",value="变换后的坐标图例").apply { isAccessibilityElement=true })
                    content.setAccessibilityActions(panel,"learning.panel.representation") {}
                    panel.enabled=false;holder.boardTitle=panel;content.addEntity(panel)
                }
                attachments.entity("projection-readout")?.let { panel ->
                    panel.transform().scaleBy(2.6f/CONTENT_FRAME_SCALE)
                    panel.components.set(AccessibilityComponent(label="实验结果读数",value="当前实验的计算结果").apply { isAccessibilityElement=true })
                    content.setAccessibilityActions(panel,"learning.panel.readout") {}
                    panel.enabled=false;holder.readout=panel;content.addEntity(panel)
                }
                objects.populate { !holder.publication.disposed }
                val latest=holder.publication.ready()
                if(latest!=null) {
                    objects.apply(latest)
                    holder.place(latest.frame.lesson)
                    objects.publishAccessibility(content,holder.view!!)
                    Log.i("P06","scene-created owner=1 capacity=${objects.points.size} bounds=${objects.root.getVisualBounds(objects.root)}")
                }
                // Art loads after the learning scene is usable and outside initial, so updates are never held back by model I/O.
                artScope.launch { objects.dress { !holder.publication.disposed } }
            }
        },
        update={ content,_->
            holder.publication.offer(snapshot)?.let {
                holder.objects?.apply(it)
                holder.place(it.frame.lesson, layout)
                holder.objects?.publishAccessibility(content,view)
            }
        }
    )
}
private class LearningSceneHolder {
    val publication: ScenePublication<SceneSnapshot> = ScenePublication()
    var view: LearningView?=null
    var objects: LearningSceneObjects?=null
    var panel: Entity?=null
    var modelTitle: Entity?=null
    var boardTitle: Entity?=null
    var readout: Entity?=null
    var layout=LessonStageLayout.forView(null, false)
    private var placedLayout: LessonStageLayout?=null
    private var lesson: LessonId?=null

    fun place(id: LessonId?, layout: LessonStageLayout = this.layout) {
        if (id == lesson && placedLayout === layout) return
        val active = id != null
        fun placePanel(entity: Entity?, position: Vector3, visible: Boolean) {
            entity?.transform()?.setPosition(position * (1f / CONTENT_FRAME_SCALE))
            entity?.enabled = visible
        }
        placePanel(panel, if (active) layout.summary else layout.hub, true)
        placePanel(modelTitle, layout.modelTitle, active)
        placePanel(boardTitle, layout.boardTitle, active)
        placePanel(readout, layout.readout, active)
        objects?.place(layout, active)
        lesson = id
        placedLayout = layout
    }
}

/** One stable native owner and one bounded point pool. Topic switches never accumulate objects. */
private class LearningSceneObjects(private val capacity: Int, private val scope: CoroutineScope) {
    val root=Entity()
    private val observation=Entity()
    val plane=Entity()
    val points: MutableList<Entity> = mutableListOf()
    // Material slot swaps can temporarily leave zero native users. Kotlin fields do not retain them.
    private val cyan=sampleEnamel(.09f,.74f,.92f).apply { toGlobal() }
    private val amber=sampleEnamel(1f,.57f,.15f).apply { toGlobal() }
    private val selected=sampleEnamel(1f,.96f,.72f).apply { toGlobal() }
    private val frameMaterial=unlit(0.38f,0.57f,0.72f)
    private val sphere=MeshResource.createSphere(0.030f)
    private var applied: ExperimentFrame?=null
    private var published: AccessibilitySnapshot? = null
    private var publishedInput: InputAdapter? = null
    private var publishedContent: SpatialViewContent? = null
    private var destroyed=false
    private val projection: ProjectionObjects
    private var distance: DistanceObjects?=null
    private var mapping: MappingObjects?=null
    // Procedural stand-ins stay until the matching P10 model has loaded; a failed load keeps them visible.
    private val stoneBox=box(Vector3(.87f,2.26f,.22f),PhysicallyBasedMaterial.create().apply {
        setBaseColor(Color4(.035f,.041f,.054f,1f));setRoughness(.31f);setMetallic(.16f)
    },SceneArt.stonePosition)
    private val plinthBox=box(Vector3(1.11f,.13f,.60f),frameMaterial,SceneArt.plinthPosition)
    // Dark instrument baffle behind the point cloud keeps the skyline out of its reading area.
    private val baffle=box(Vector3(2.5f,2.18f,0.04f),unlit(0.036f,0.077f,0.11f),Vector3(0f,0f,0f))
    private val consoleMount = Entity()
    private val chamberMount = Entity()
    private val comparatorMount = Entity()
    private val opticsLegendMount = Entity()
    private val registerLegendMount = Entity()
    private val cursor=CoordinateCursor(comparatorMount)
    private val tracer = ModelEntity(sphere, unlit(1f,.91f,.68f)).apply {
        setName("instrument_trace")
        enabled = false
        transform().setScaleVector(Vector3(.55f,.55f,.55f))
        observation.addChild(this)
    }
    private var traceJob: Job? = null
    private var traceLegs = emptyList<TraceLeg>()
    private var reducedMotion = true
    private var lastObservation: ObservationState? = null
    private val hubArt = Entity()
    private var backdrop: Entity? = null
    init {
        root.setName("learning_scene_owner")
        root.addChild(consoleMount)
        root.addChild(chamberMount)
        root.addChild(comparatorMount)
        root.addChild(opticsLegendMount)
        root.addChild(registerLegendMount)
        opticsLegendMount.enabled=false
        registerLegendMount.enabled=false
        chamberMount.addChild(baffle)
        chamberMount.enabled=false
        comparatorMount.enabled=false
        root.addChild(hubArt)
        hubArt.addChild(stoneBox)
        hubArt.addChild(plinthBox)
        root.addChild(Entity().apply {
            components.set(PointLightComponent(Color4(1f,0.80f,0.55f,1f),2000f,5f));transform().setPosition(Vector3(-0.3f,2.6f,-1.9f))
        })
        observation.setName("observation_only")
        root.addChild(observation)
        val material=UnlitMaterial.create(BlendingMode.TRANSPARENT).apply {
            setBaseColor(Color4(.14f,.32f,.37f,1f));setOpacity(.095f);setCullingMode(MaterialCullingMode.NONE);setDepthTest(true);setDepthWrite(false)
        }
        plane.addChild(ModelEntity(MeshResource.createPlane(1.65f,1.65f),material))
        val rail=MeshResource.createBox(Vector3(1f,1f,1f))
        val glassEdge=unlit(.23f,.42f,.46f)
        val index=unlit(.83f,.78f,.61f)
        fun edge(x: Float,y: Float,width: Float,height: Float,finish: Material) {
            plane.addChild(ModelEntity(rail,finish).apply {
                transform().setPosition(Vector3(x,y,0f))
                transform().setScaleVector(Vector3(width,height,.004f))
            })
        }
        for (sign in listOf(-1f,1f)) {
            edge(0f,sign*.825f,1.49f,.004f,glassEdge)
            edge(sign*.825f,0f,.004f,1.49f,glassEdge)
            for (end in listOf(-1f,1f)) {
                edge(end*.785f,sign*.825f,.080f,.008f,index)
                edge(sign*.825f,end*.785f,.008f,.080f,index)
            }
        }
        plane.components.set(InteractableComponent());plane.components.set(CollisionComponent(listOf(ShapeResource.createBox(Vector3(1.65f,1.65f,0.025f))),PhysicsMaterialResource()))
        observation.addChild(plane);observation.enabled=false
        projection=ProjectionObjects(capacity,observation,root)
    }
    suspend fun populate(alive: ()->Boolean) {
        val shape=ShapeResource.createSphere(0.045f);val physics=PhysicsMaterialResource()
        for(i in 0.until(capacity)) {
            if(!alive()) return;
            if(i%4==0) delay(16)
            if(!alive()) return;
            val point=ModelEntity(sphere,cyan).apply {
                setName("learning_sample_${i+1}");enabled=false
                components.set(InteractableComponent());components.set(CollisionComponent(listOf(shape),physics))
            }
            observation.addChild(point);points.add(point)
        }
        cursor.populate(alive)
        if(!alive()) return
        projection.populate(alive)
        delay(16);if(!alive()) return;
        mapping=MappingObjects(capacity,observation,root)
        mapping?.populate(alive)
        delay(16);if(!alive()) return
        distance=DistanceObjects(capacity,observation,comparatorMount)
        distance?.populate(alive)
    }
    /** Loads P10 GLB art one model at a time and retires the matching stand-in only after the model is attached. */
    suspend fun dress(alive: ()->Boolean) {
        val dressStart=SystemClock.elapsedRealtime()
        for(art in SceneArt.all) {
            if(!alive() || destroyed) return;
            val loadStart=SystemClock.elapsedRealtime()
            val entity=try { Entity.loadSuspend(art.uri) } catch(e: CancellationException) { throw e } catch(e: Exception) {
                Log.w("P10","art-load-failed id=${art.id} ms=${SystemClock.elapsedRealtime()-loadStart} ${e.javaClass.simpleName}: ${e.message}");null
            } ?: continue
            val loadMs=SystemClock.elapsedRealtime()-loadStart
            if(!alive() || destroyed) { entity.destroy();return }
            entity.setName("art_${art.id}")
            val parent = when (art.role) {
                ArtRole.BACKDROP -> root
                ArtRole.CONSOLE -> consoleMount
                ArtRole.CHAMBER -> chamberMount
                ArtRole.COMPARATOR -> comparatorMount
                ArtRole.OPTICS_LEGEND -> opticsLegendMount
                ArtRole.REGISTER_LEGEND -> registerLegendMount
                else -> hubArt
            }
            if(!parent.addChild(entity)) { Log.w("P10","art-attach-failed id=${art.id}");entity.destroy();continue }
            // Local position under the scaled root, set after re-parenting so it is relative to root.
            entity.transform().setPosition(art.position)
            when(art.role) {
                ArtRole.MONOLITH -> stoneBox.enabled=false
                ArtRole.PLINTH -> plinthBox.enabled=false
                ArtRole.CHAMBER -> baffle.enabled=false
                ArtRole.HUB_MARKER, ArtRole.CONSOLE, ArtRole.COMPARATOR, ArtRole.OPTICS_LEGEND, ArtRole.REGISTER_LEGEND -> Unit
                ArtRole.BACKDROP -> { backdrop=entity; placeBackdrop(applied?.lesson != null) }
            }
            Log.i("P10","art-loaded id=${art.id} ms=$loadMs bounds=${entity.getVisualBounds(root)}")
        }
        Log.i("P10","art-dress-done ms=${SystemClock.elapsedRealtime()-dressStart}")
    }
    private fun placeBackdrop(active: Boolean) {
        // Keep the observatory on the same sightlines while putting its near dial behind the instruments.
        val scale = if (active) 3f else 1f
        backdrop?.transform()?.setScaleVector(Vector3(scale, scale, scale))
        backdrop?.transform()?.setPosition(Vector3(0f, LessonStageLayout.EYE_HEIGHT * (1f - scale), 0f))
    }
    fun place(layout: LessonStageLayout, active: Boolean) {
        hubArt.enabled = !active
        placeBackdrop(active)
        observation.transform().setPosition(layout.model)
        consoleMount.transform().setPosition(if (active) layout.summary else layout.hub)
        consoleMount.transform().setScaleVector(if (active) Vector3(.88f,.85f,.88f) else Vector3(1f,1f,1f))
        chamberMount.enabled=active
        chamberMount.transform().setPosition(layout.baffle)
        comparatorMount.enabled=active
        comparatorMount.transform().setPosition(layout.board)
        opticsLegendMount.enabled=active
        opticsLegendMount.transform().setPosition(layout.modelTitle)
        registerLegendMount.enabled=active
        registerLegendMount.transform().setPosition(layout.boardTitle)
        projection.placeBoard(layout.board)
        mapping?.placeBoard(layout.board)
    }
    // One pooled light travels the exact computed segments once; settled geometry remains readable.
    private fun showTrace(frame: ExperimentFrame, reduced: Boolean) {
        val legs = if (reduced) emptyList() else frame.traceLegs().filter { (it.to - it.from).norm() > 1e-8 }
        if (legs == traceLegs && frame.stepId == applied?.stepId) return
        traceJob?.cancel()
        traceLegs = legs
        tracer.enabled = false
        if (legs.isEmpty()) return
        traceJob = scope.launch {
            val logTrace = Log.isLoggable("A08Trace", Log.DEBUG)
            if (logTrace) Log.d("A08Trace","start ${frame.stepId} legs=${legs.size}")
            for (leg in legs) {
                for (tick in 0..8) {
                    val p = leg.from + (leg.to - leg.from) * (tick / 8.0)
                    tracer.transform().setPosition(Vector3(p.x.toFloat(),p.y.toFloat(),p.z.toFloat()))
                    tracer.enabled = true
                    delay(25)
                }
            }
            tracer.enabled = false
            if (logTrace) Log.d("A08Trace","settled ${frame.stepId}")
        }
    }

    fun apply(snapshot: SceneSnapshot) {
        val (frame, pose, reduced) = snapshot
        if (pose != lastObservation) {
            observation.transform().setEulerAngles(EulerAngles(pose.pitch.toFloat(), pose.yaw.toFloat(), 0f))
            lastObservation = pose
        }
        val changed = frame != applied
        if (changed || reduced != reducedMotion) {
            reducedMotion = reduced
            showTrace(frame, reduced)
        }
        if (!changed) return
        if (applied?.lesson != frame.lesson) observation.enabled = frame.lesson != null
        frame.plane?.let { p->
            if (p.position != applied?.plane?.position) plane.transform().setPosition(Vector3(p.position.x.toFloat(),p.position.y.toFloat(),p.position.z.toFloat()))
            if (p.pitch != applied?.plane?.pitch || p.yaw != applied?.plane?.yaw) plane.transform().setEulerAngles(EulerAngles(p.pitch.toFloat(),p.yaw.toFloat(),0f))
        }
        points.forEachIndexed { i,entity->
            val sample = frame.samples.getOrNull(i)
            val previous = applied?.samples?.getOrNull(i)
            if (sample == previous) return@forEachIndexed
            if (sample == null || previous == null) entity.enabled = sample != null
            if(sample!=null) {
                if (previous?.position != sample.position) entity.transform().setPosition(Vector3(sample.position.x.toFloat(),sample.position.y.toFloat(),sample.position.z.toFloat()))
                // Swap this point's material slot; all point geometry and materials are shared.
                val color=if(sample.selected) selected else if(sample.positive) amber else cyan
                if(previous==null || previous.selected!=sample.selected || previous.positive!=sample.positive) {
                    entity.components[ModelComponent::class.java]?.materials?.set(0,color)
                }
            }
        }
        val selectedRecord=frame.projection?.inspected?.recordPosition
            ?: frame.mapping?.let { it.samples[it.focus].record }
        frame.distance?.let { f -> f.boardPoint(f.inspected.position).let { cursor.place(it.x.toFloat(),it.y.toFloat()) } }
        distance?.apply(frame.distance, applied?.distance)
        selectedRecord?.let { cursor.place(it.x.toFloat(),it.y.toFloat()) }
        projection.apply(frame.projection, applied?.projection)
        mapping?.apply(frame.mapping, applied?.mapping)
        if (BuildConfig.DEBUG && (applied?.stepId != frame.stepId || applied?.samples?.size != frame.samples.size)) {
            Log.i("P06","frame lesson=${frame.lesson} step=${frame.stepId} samples=${frame.samples.size} owner=1 capacity=$capacity")
        }
        applied=frame
    }
    fun publishAccessibility(content: SpatialViewContent,view: LearningView) {
        val frame = applied ?: return
        val input = view.input
        val key = view.context
        val reducer = view.service.reducer
        val step = reducer.step(view.state)
        val parameters = key?.let { view.state.lessons.getValue(it.lesson).parameters }
        val next = AccessibilitySnapshot(key, step, view.enabled, view.state.observation, parameters,
            view.state.projection.previewPca, frame)
        val previous = published?.takeIf { input === publishedInput && content === publishedContent }
        val topic = key?.let { reducer.catalog.lessons.getValue(it.lesson).title }.orEmpty()
        if (next.planeChanged(previous)) {
            val viewDescription="观察水平${number(view.state.observation.yaw)}度，俯仰${number(view.state.observation.pitch)}度"
            val planeDescription=if(parameters==null) "无当前实验" else if(key.lesson==LessonId.PROJECTION) {
                val angles=ExperimentPresenter.angles(parameters.basis)
                "手动平面水平${number(angles.first)}度，俯仰${number(angles.second)}度；${if(view.state.projection.previewPca) "正在显示PCA参考；调整将返回手动平面" else "显示手动平面"}"
            } else if(key.lesson==LessonId.DISTANCE) "近邻数 ${parameters.knn.k}，横轴尺度 ${number(parameters.knn.xScale)}" else "分隔高度h=${number(parameters.height)}，特征程度t=${number(parameters.amount)}"
            plane.components.set(AccessibilityComponent(label="学习平面",value="$topic；$planeDescription；$viewDescription")
                .apply { isAccessibilityElement=key!=null })
            content.setAccessibilityActions(plane,"learning.plane") {
                if(key!=null && next.enabled) {
                    customActions=listOf(
                        CustomAccessibilityAction("观察向右5度") { input.offer(InputIntent.Nudge(Control.VIEW_YAW,5.0,key)) },
                        CustomAccessibilityAction("重置观察") { input.offer(InputIntent.Act(com.lcy.spatiallearning.state.LearningAction.ResetObservation,key)) }
                    ) + if(step?.adjustable==true) {
                        val control=if(key.lesson==LessonId.PROJECTION) Control.PLANE_YAW else if(key.lesson==LessonId.DISTANCE) Control.X_SCALE else Control.HEIGHT
                        val delta=if(key.lesson==LessonId.PROJECTION) 5.0 else 0.25
                        listOf(
                            CustomAccessibilityAction("增加平面参数") { input.offer(InputIntent.Nudge(control,delta,key)) },
                            CustomAccessibilityAction("减少平面参数") { input.offer(InputIntent.Nudge(control,-delta,key)) }
                        )
                    } else emptyList()
                }
            }
        }
        points.forEachIndexed { index,point ->
            if (!next.sampleChanged(previous, index)) return@forEachIndexed
            val data = step?.let { reducer.catalog.datasets.getValue(it.datasetId) }
            val sample = frame.samples.getOrNull(index)
            point.components.set(AccessibilityComponent(label="学习样本${index+1}",value=
                "${frame.distance?.beacons?.getOrNull(index)?.id.orEmpty()} $topic · ${step?.id?.let(::stepTitle).orEmpty()}；${if(sample?.selected==true) "已查看或选中" else "未选中"}；原始坐标${data?.points?.getOrNull(index)?.joinToString { number(it) }}")
                .apply { isAccessibilityElement=sample!=null && key!=null })
            content.setAccessibilityActions(point,"learning.sample.${index+1}") {
                if(sample!=null && key!=null && next.enabled) onClick(label="查看或选择样本") {
                    input.offer(InputIntent.ToggleSample(index,key))
                }
            }
        }
        published = next
        publishedInput = input
        publishedContent = content
    }
    fun destroy() {
        if(destroyed) return;
        destroyed=true
        traceJob?.cancel()
        root.destroy();points.clear();mapping?.close();mapping=null;distance?.close();distance=null
        listOf(cyan,amber,selected).forEach { it.close() }
        Log.i("P07","shared-palette-released valid=${listOf(cyan,amber,selected).any { it.valid }}")
        Log.i("P06","scene-destroyed owner=0")
    }
    private fun sampleEnamel(r: Float,g: Float,b: Float)=PhysicallyBasedMaterial.create().apply {
        setBaseColor(Color4(r,g,b,1f))
        setEmissiveColor(Color4(.53f*r,.53f*g,.53f*b,1f))
        setMetallic(.16f)
        setRoughness(.29f)
    }
    private fun unlit(r: Float,g: Float,b: Float)=UnlitMaterial.create().apply { setBaseColor(Color4(r,g,b,1f));setApplyToneMapping(false) }
    private fun box(size: Vector3,material: Material,position: Vector3)=ModelEntity(MeshResource.createBox(size),material).apply { transform().setPosition(position) }
}
