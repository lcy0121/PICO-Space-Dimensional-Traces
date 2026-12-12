package com.lcy.spatiallearning.audio

import android.animation.ValueAnimator
import android.app.Activity
import android.app.Application
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import com.lcy.spatiallearning.state.Settings

/** One mix for the Stage and its windows. All callbacks run on the main thread. */
class AudioController(private val app: Application) : Application.ActivityLifecycleCallbacks {
    private val resumed = mutableSetOf<Activity>()
    private var stageOpen = false
    private var settings = Settings()
    private var stepId: String? = null
    private val foreground get() = stageOpen && resumed.isNotEmpty()
    private val music = Track(loop = true)
    private val cue = Track(loop = false)

    init { app.registerActivityLifecycleCallbacks(this) }

    fun update(mix: Settings, step: String?) {
        if (stageOpen && stepId == step && settings == mix) return
        val moved = stageOpen && stepId != step
        if (moved) cue.stop()
        stageOpen = true
        stepId = step
        settings = mix
        refresh()
        if (moved) playCue("signal")
    }

    fun closeStage() {
        stageOpen = false
        stepId = null
        refresh()
    }

    fun assessment(successful: Boolean) = playCue(if (successful) "signal_confirm" else "signal_review")

    private fun playCue(name: String) {
        if (foreground && settings.audibleCue > 0) cue.play(name, settings.audibleCue)
    }

    private fun refresh() {
        if (!foreground || !settings.audioEnabled) {
            if (music.active || cue.active) Log.i("P10Audio", "silenced")
            music.stop()
            cue.stop()
            return
        }
        val level = settings.audibleMusic
        if (level > 0 && !music.active) music.play("station", level) else music.adjust(level)
        cue.adjust(settings.audibleCue)
    }

    /** Prepare off the UI path. A paused Stage or newer sound invalidates late callbacks. */
    private inner class Track(private val loop: Boolean) {
        private var player: MediaPlayer? = null
        private var ready = false
        private var level = 0
        private var volume = 0f
        private var ramp: ValueAnimator? = null
        val active get() = player != null

        fun play(name: String, initialLevel: Int) {
            stop()
            level = initialLevel
            try {
                val next = MediaPlayer()
                player = next
                app.assets.openFd("audio/$name.m4a").use { fd ->
                    next.setDataSource(fd.fileDescriptor, fd.startOffset, fd.length)
                }
                next.setOnErrorListener { broken, what, extra ->
                    if (player === broken) {
                        Log.w("P10Audio", "Cannot play $name ($what, $extra)")
                        stop()
                    }
                    true
                }
                if (!loop) next.setOnCompletionListener { if (player === it) stop() }
                next.setOnPreparedListener { prepared ->
                    if (player !== prepared) return@setOnPreparedListener
                    ready = true
                    prepared.isLooping = loop
                    setGain(if (loop) 0f else level / 4f)
                    prepared.start()
                    if (loop) fadeTo(level / 4f, 850)
                    Log.i("P10Audio", "playing $name level=$level")
                }
                next.prepareAsync()
            } catch (e: Exception) {
                stop()
                Log.w("P10Audio", "Cannot open $name", e)
            }
        }

        fun adjust(newLevel: Int) {
            if (!active || newLevel == level) return
            if (newLevel == 0) return stop()
            level = newLevel
            if (ready) {
                if (loop) fadeTo(level / 4f, 160) else setGain(level / 4f)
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
