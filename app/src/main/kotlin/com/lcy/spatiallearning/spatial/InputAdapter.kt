package com.lcy.spatiallearning.spatial

import com.lcy.spatiallearning.content.LessonId
import com.lcy.spatiallearning.state.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

data class InputContext(val lesson: LessonId,val stepId: String,val generation: Long)
enum class ManipulationMode { OBSERVE, PARAMETERS }
enum class Control { PLANE_YAW, PLANE_PITCH, AMOUNT, HEIGHT, KNN_K, X_SCALE, VIEW_YAW, VIEW_PITCH }
sealed interface InputIntent {
    data class Open(val lesson: LessonId): InputIntent
    data object Resume: InputIntent
    data class Step(val id: String,val context: InputContext): InputIntent
    data class Set(val control: Control,val value: Double,val context: InputContext): InputIntent
    data class Nudge(val control: Control,val delta: Double,val context: InputContext): InputIntent
    data class Act(val action: LearningAction,val context: InputContext?=null): InputIntent
    data class Configure(val audio: Boolean?=null,val reducedMotion: Boolean?=null, val music: Boolean?=null,
                         val musicDelta: Int=0, val cueDelta: Int=0, val voiceDelta: Int=0,
                         val autoNarrate: Boolean?=null): InputIntent
    data class ToggleSample(val index: Int,val context: InputContext): InputIntent
    data class Mode(val mode: ManipulationMode,val context: InputContext): InputIntent
    data class Drag(val dx: Double,val dy: Double,val mode: ManipulationMode,val context: InputContext): InputIntent
    data class Cancel(val context: InputContext): InputIntent
}
data class InputStatus(val pending: Int=0,val error: String?=null)
/** Non-blocking UI mailbox. Continuous values coalesce only before the next discrete barrier. */
class InputAdapter(private val service: LearningService, scope: CoroutineScope) {
    private data class Envelope(val intent: InputIntent,val result: CompletableDeferred<Boolean>)
    private val queue=kotlinx.coroutines.channels.Channel<Envelope>(kotlinx.coroutines.channels.Channel.UNLIMITED)
    private val count=java.util.concurrent.atomic.AtomicInteger()
    private var generation=0L
    private val mutableContext=MutableStateFlow(currentContext())
    private val mutableMode=MutableStateFlow(ManipulationMode.OBSERVE)
    val mode: StateFlow<ManipulationMode> = mutableMode.asStateFlow()
    private val mutableStatus=MutableStateFlow(InputStatus())
    val context: StateFlow<InputContext?> = mutableContext.asStateFlow()
    val status: StateFlow<InputStatus> = mutableStatus.asStateFlow()

    init { scope.launch {
        var active: Envelope?=null
        var held: Envelope?=null
        fun finish(e: Envelope,value: Boolean) {
            if(e.result.complete(value)) { count.decrementAndGet();mutableStatus.update { it.copy(pending=count.get()) } }
        }
        try {
            while(isActive) {
                active=held ?: queue.receiveCatching().getOrNull() ?: break
                held=null
                if(active.intent is InputIntent.Set || active.intent is InputIntent.Drag) {
                    delay(16)
                    while(true) {
                        val next=queue.tryReceive().getOrNull() ?: break
                        val a=active!!.intent;val b=next.intent
                        val merged=when {
                            a is InputIntent.Set && b is InputIntent.Set && a.control==b.control && a.context==b.context -> b
                            a is InputIntent.Drag && b is InputIntent.Drag && a.context==b.context && a.mode==b.mode -> b.copy(dx=a.dx+b.dx,dy=a.dy+b.dy)
                            else -> null
                        }
                        if(merged!=null) { finish(active!!,false);active=next.copy(intent=merged) }
                        else { held=next;break }
                    }
                }
                val accepted=try { execute(active!!.intent) } catch(e: Exception) {
                    if(e is CancellationException) throw e
                    mutableStatus.update { it.copy(error="操作未保存，请重试：${e.message}") };false
                }
                finish(active!!,accepted);active=null
            }
        } finally {
            queue.close()
            active?.let { finish(it,false) };held?.let { finish(it,false) }
            while(true) { val e=queue.tryReceive().getOrNull() ?: break;finish(e,false) }
        }
    } }
    fun submit(intent: InputIntent): Deferred<Boolean> {
        val result=CompletableDeferred<Boolean>()
        enqueue(intent,result)
        return result
    }
    /** True means accepted into the shared queue, not that persistence has already completed. */
    fun offer(intent: InputIntent): Boolean {
        val expected=expectedContext(intent)
        if(service.status.value !is LearningStatus.Ready || (expected!=null && expected!=context.value)) return false
        return enqueue(intent,CompletableDeferred())
    }
    private fun enqueue(intent: InputIntent,result: CompletableDeferred<Boolean>): Boolean {
        count.incrementAndGet();mutableStatus.update { it.copy(pending=count.get()) }
        if(queue.trySend(Envelope(intent,result)).isFailure) {
            count.decrementAndGet();mutableStatus.update { it.copy(pending=count.get(),error="操作队列已关闭") };result.complete(false)
            return false
        }
        return true
    }
    private fun expectedContext(intent: InputIntent): InputContext? = when(intent) {
        is InputIntent.Set->intent.context
        is InputIntent.Nudge->intent.context
        is InputIntent.Step->intent.context
        is InputIntent.ToggleSample->intent.context
        is InputIntent.Mode->intent.context
        is InputIntent.Drag->intent.context
        is InputIntent.Cancel->intent.context
        is InputIntent.Act->intent.context
        else->null
    }
    private fun currentContext(): InputContext? {
        val s=service.state.value;val id=s.currentLesson ?: return null
        return InputContext(id,s.lessons.getValue(id).stepId,generation)
    }
    private suspend fun execute(intent: InputIntent): Boolean {
        val expected=expectedContext(intent)
        if(expected!=null && expected!=mutableContext.value) return false
        val before=currentContext()
        val action=when(intent) {
            is InputIntent.Configure -> service.state.value.settings.let { mix ->
                // Apply each press against the last acknowledged state, even during a slow disk write.
                LearningAction.Configure(mix.copy(
                    audioEnabled=intent.audio ?: mix.audioEnabled,
                    reducedMotion=intent.reducedMotion ?: mix.reducedMotion,
                    musicEnabled=intent.music ?: mix.musicEnabled,
                    autoNarrate=intent.autoNarrate ?: mix.autoNarrate,
                    voiceLevel=(mix.voiceLevel + intent.voiceDelta.coerceIn(-1,1)).coerceIn(0,4),
                    musicLevel=(mix.musicLevel + intent.musicDelta.coerceIn(-1,1)).coerceIn(0,4),
                    cueLevel=(mix.cueLevel + intent.cueDelta.coerceIn(-1,1)).coerceIn(0,4)))
            }
            is InputIntent.Open -> if(service.state.value.lessons[intent.lesson]?.visited?.isNotEmpty()==true) LearningAction.Continue(intent.lesson) else LearningAction.Enter(intent.lesson)
            InputIntent.Resume -> LearningAction.Continue()
            is InputIntent.Step -> LearningAction.Enter(intent.context.lesson,intent.id)
            is InputIntent.Act -> intent.action
            is InputIntent.Set -> adjust(intent.control,intent.value,false)
            is InputIntent.Nudge -> adjust(intent.control,intent.delta,true)
            is InputIntent.ToggleSample -> {
                val state=service.state.value;val step=service.reducer.step(state) ?: error("没有当前步骤")
                val exercise=step.exerciseId?.let { service.reducer.catalog.exercises[it] }
                if(exercise?.kind==com.lcy.spatiallearning.content.ExerciseKind.PROJECTION_PAIR) {
                    val old=state.lessons.getValue(intent.context.lesson).exercises[exercise.id]?.selectedSamples.orEmpty()
                    LearningAction.SelectSamples(if(intent.index in old) old-intent.index else if(old.size==2) listOf(intent.index) else old+intent.index)
                } else LearningAction.InspectSample(intent.index)
            }
            is InputIntent.Mode -> { mutableMode.value=intent.mode;null }
            is InputIntent.Drag -> {
                require(intent.dx.isFinite() && intent.dy.isFinite())
                val state=service.state.value
                if(intent.mode==ManipulationMode.OBSERVE) LearningAction.Observe(
                    (state.observation.yaw+intent.dx*0.15).coerceIn(-60.0,60.0),
                    (state.observation.pitch-intent.dy*0.15).coerceIn(-35.0,35.0))
                else {
                    val p=state.lessons.getValue(intent.context.lesson).parameters
                    if(intent.context.lesson==LessonId.PROJECTION) {
                        val a=ExperimentPresenter.angles(p.basis)
                        LearningAction.SetParameters(p.copy(basis=ExperimentPresenter.plane((a.first+intent.dx*0.15).coerceIn(-180.0,180.0),(a.second-intent.dy*0.15).coerceIn(-90.0,90.0))))
                    } else if(intent.context.lesson==LessonId.DISTANCE) {
                        adjust(Control.X_SCALE,intent.dx*.005,true)
                    } else LearningAction.SetParameters(p.copy(height=(p.height-intent.dy*0.02).coerceIn(-1.0,12.0)))
                }
            }
            is InputIntent.Cancel -> null
        }
        if(action!=null) service.dispatch(action)
        val routeChanged=before?.copy(generation=0)!=currentContext()?.copy(generation=0) || action is LearningAction.Enter
        if(routeChanged || action is LearningAction.PreviewPca) mutableMode.value=ManipulationMode.OBSERVE
        val invalidate=routeChanged || action is LearningAction.PreviewPca || action==LearningAction.ResetExperiment || action==LearningAction.ClearAll || intent is InputIntent.Cancel || intent is InputIntent.Mode
        if(invalidate) generation++
        mutableContext.value=currentContext()
        mutableStatus.update { it.copy(error=null) }
        return service.state.value.feedback !is com.lcy.spatiallearning.core.lesson.AssessmentResult.InvalidInput
    }
    private fun adjust(control: Control,value: Double,relative: Boolean): LearningAction {
        require(value.isFinite()) { "参数必须为有限数值" }
        val s=service.state.value;val id=s.currentLesson ?: error("请先进入专题")
        val p=s.lessons.getValue(id).parameters
        val angles=ExperimentPresenter.angles(p.basis)
        fun next(old: Double,min: Double,max: Double)=(if(relative) old+value else value).coerceIn(min,max)
        return when(control) {
            Control.PLANE_YAW -> LearningAction.SetParameters(p.copy(basis=ExperimentPresenter.plane(next(angles.first,-180.0,180.0),angles.second)))
            Control.PLANE_PITCH -> LearningAction.SetParameters(p.copy(basis=ExperimentPresenter.plane(angles.first,next(angles.second,-90.0,90.0))))
            Control.KNN_K -> {
                val k = next(p.knn.k.toDouble(),1.0,5.0)
                require(k in listOf(1.0,3.0,5.0))
                LearningAction.SetParameters(p.copy(knn=p.knn.copy(k=k.toInt())))
            }
            Control.X_SCALE -> LearningAction.SetParameters(p.copy(knn=p.knn.copy(xScale=next(p.knn.xScale,.5,1.5))))
            Control.AMOUNT -> LearningAction.SetParameters(p.copy(amount=next(p.amount,0.0,1.0)))
            Control.HEIGHT -> LearningAction.SetParameters(p.copy(height=next(p.height,-1.0,12.0)))
            Control.VIEW_YAW -> LearningAction.Observe(next(s.observation.yaw,-60.0,60.0),s.observation.pitch)
            Control.VIEW_PITCH -> LearningAction.Observe(s.observation.yaw,next(s.observation.pitch,-35.0,35.0))
        }
    }
}
