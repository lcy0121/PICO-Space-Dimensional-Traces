package com.lcy.spatiallearning.audio

import android.animation.ValueAnimator
import android.app.Activity
import android.app.Application
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.lcy.spatiallearning.BuildConfig
import com.lcy.spatiallearning.state.Settings

enum class Narration { IDLE, PREPARING, PLAYING, PAUSED, FAILED }

/** A single main-thread mix for the Stage and all windows. Only the voice controls observe transport. */
class AudioController(private val app: Application) : Application.ActivityLifecycleCallbacks {
    private val resumed = mutableSetOf<Activity>()
    private var stageOpen = false
    private var settings = Settings()
    private var stepId: String? = null
    private val foreground get() = stageOpen && resumed.isNotEmpty()
    private val music = Track(loop = true)
    private val cue = Track()
    private val voice = Track(speech = true)
    var narration by mutableStateOf(Narration.IDLE)
        private set

    init { app.registerActivityLifecycleCallbacks(this) }

    fun update(mix: Settings, step: String?) {
        val moved = stageOpen && stepId != step
        val entering = !stageOpen || moved
        val retryMusic = foreground && mix.audibleMusic > 0 && !music.active
        if (!entering && !retryMusic && settings == mix) return
        val cancelAuto = settings.autoNarrate && !mix.autoNarrate
        if (moved) cue.stop()
        if (entering || cancelAuto || mix.audibleVoice == 0) stopVoice()
        stageOpen = true
        stepId = step
        settings = mix
        refresh()
        if (moved) playCue("signal")
        if (entering && step != null && mix.autoNarrate) narrate(step)
    }

    fun closeStage() {
        stageOpen = false
        stepId = null
        refresh()
    }

    fun assessment(successful: Boolean) = playCue(if (successful) "signal_confirm" else "signal_review")

    private fun playCue(name: String) {
        if (foreground && settings.audibleCue > 0) cue.play(name, settings.audibleCue / 4f)
    }

    fun narrate(step: String) {
        if (!foreground || step != stepId || settings.audibleVoice == 0) return
        narration = Narration.PREPARING
        mixMusic()
        voice.play(step, settings.audibleVoice / 4f)
    }

    fun toggle(step: String) {
        if (!foreground || step != stepId || settings.audibleVoice == 0) return
        when (narration) {
            Narration.PAUSED -> voice.resume()
            Narration.PLAYING -> voice.pause()
            Narration.PREPARING -> return
            else -> narrate(step)
        }
    }

    fun stopNarration(step: String) {
        if (step != stepId) return
        stopVoice()
        mixMusic()
    }

    private fun stopVoice() {
        voice.stop()
        narration = Narration.IDLE
    }

    private fun mixMusic() {
        val speaking = narration == Narration.PREPARING || narration == Narration.PLAYING
        val gain = if (foreground) settings.audibleMusic / 4f * (if (speaking) .28f else 1f) else 0f
        if (gain > 0f && !music.active) music.play("station",gain)
        else music.adjust(gain)
    }

    private fun refresh() {
        if (!foreground || !settings.audioEnabled) {
            music.stop()
            cue.stop()
            stopVoice()
            return
        }
        mixMusic()
        cue.adjust(settings.audibleCue / 4f)
        voice.adjust(settings.audibleVoice / 4f)
    }

    /** Every callback checks the exact player. A late completion must never stop a newer take. */
    private inner class Track(private val loop: Boolean=false, private val speech: Boolean=false) {
        private var player: MediaPlayer? = null
        private var ready = false
        private var gain = 0f
        private var volume = 0f
        private var ramp: ValueAnimator? = null
        val active get() = player != null

        fun play(name: String, initialGain: Float) {
            stop()
            gain = initialGain
            try {
                val next = MediaPlayer()
                player = next
                app.assets.openFd("audio/$name.m4a").use { fd ->
                    next.setDataSource(fd.fileDescriptor, fd.startOffset, fd.length)
                }
                next.setOnErrorListener { broken, what, extra ->
                    if (player === broken) finish("Cannot play $name ($what, $extra)")
                    true
                }
                if (!loop) next.setOnCompletionListener { if (player === it) finish() }
                next.setOnPreparedListener { prepared ->
                    if (player !== prepared) return@setOnPreparedListener
                    ready = true
                    prepared.isLooping = loop
                    setGain(if (loop) 0f else gain)
                    prepared.start()
                    if (speech) narration = Narration.PLAYING
                    if (loop) fadeTo(gain,850)
                    if (BuildConfig.DEBUG) Log.i("P10Audio","playing $name gain=$gain")
                }
                next.prepareAsync()
            } catch (e: Exception) {
                finish("Cannot open $name", e)
            }
        }

        private fun finish(error: String?=null, cause: Exception?=null) {
            if (error != null) Log.w("P10Audio",error,cause)
            stop()
            if (speech) {
                narration = if (error == null) Narration.IDLE else Narration.FAILED
                mixMusic()
            }
        }

        fun pause() {
            player?.pause() ?: return
            narration = Narration.PAUSED
            mixMusic()
        }

        fun resume() {
            player?.start() ?: return
            narration = Narration.PLAYING
            mixMusic()
        }

        fun adjust(target: Float) {
            if (!active || target == gain) return
            if (target == 0f) return stop()
            gain = target
            if (loop && BuildConfig.DEBUG) Log.i("P10Audio", "music target=$gain")
            if (ready) {
                if (loop) fadeTo(target, if (target < volume) 160 else 550) else setGain(target)
            }
        }

        private fun setGain(value: Float) {
            volume = value
            player?.setVolume(value, value)
        }

        private fun fadeTo(target: Float, millis: Long) {
            ramp?.cancel()
            ramp = ValueAnimator.ofFloat(volume, target).apply {
                duration = millis
                addUpdateListener { setGain(it.animatedValue as Float) }
                start()
            }
        }

        fun stop() {
            ramp?.cancel()
            ramp = null
            ready = false
            val old = player
            player = null
            old?.release()
        }
    }

    override fun onActivityResumed(activity: Activity) { resumed.add(activity); refresh() }
    override fun onActivityPaused(activity: Activity) { resumed.remove(activity); refresh() }
    override fun onActivityDestroyed(activity: Activity) { resumed.remove(activity); refresh() }
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
    override fun onActivityStarted(activity: Activity) {}
    override fun onActivityStopped(activity: Activity) {}
    override fun onActivitySaveInstanceState(activity: Activity,outState: Bundle) {}
}
