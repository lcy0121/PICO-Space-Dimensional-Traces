package com.lcy.spatiallearning.audio

import android.app.Activity
import android.app.Application
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import com.lcy.spatiallearning.state.Settings

/** Shared by the Stage and its windows. All calls, activity callbacks and player events run on main. */
class AudioController(private val app: Application) : Application.ActivityLifecycleCallbacks {
    private val resumed = mutableSetOf<Activity>()
    private var stageOpen = false
    private var settings = Settings()
    private var stepId: String? = null
    private var ambient: MediaPlayer? = null
    private var cue: MediaPlayer? = null
    private var voice: MediaPlayer? = null
    private val audible get() = stageOpen && resumed.isNotEmpty() && settings.audioEnabled

    init { app.registerActivityLifecycleCallbacks(this) }

    fun update(mix: Settings, step: String?) {
        val previous = settings
        val sameMix = previous.audioEnabled == mix.audioEnabled && previous.ambientLevel == mix.ambientLevel &&
            previous.cueLevel == mix.cueLevel && previous.voiceLevel == mix.voiceLevel
        // A failed or interrupted ambient player must still be retried on the next stage update.
        val missingAmbient = audible && mix.ambientLevel > 0 && ambient == null
        if (stageOpen && stepId == step && sameMix && !missingAmbient) return

        val moved = stageOpen && stepId != step
        if (moved) stopForegroundSounds()
        stageOpen = true
        stepId = step
        settings = mix
        refresh(previous)
        if (moved) playCue("signal")
    }

    fun closeStage() {
        stageOpen = false
        stepId = null
        refresh()
    }

    private fun MediaPlayer.gain(level: Int) {
        val volume = level / 4f
        setVolume(volume, volume)
    }

    private fun play(name: String, level: Int, loop: Boolean = false): MediaPlayer? {
        val player = MediaPlayer()
        return try {
            app.assets.openFd("audio/$name.m4a").use { fd ->
                player.setDataSource(fd.fileDescriptor,fd.startOffset,fd.length)
            }
            player.isLooping = loop
            player.gain(level)
            player.setOnErrorListener { broken,_,_ -> finished(broken); true }
            if (!loop) player.setOnCompletionListener { finished(it) }
            player.prepare()
            player.start()
            Log.i("P10Audio","playing $name level=$level")
            player
        } catch (e: Exception) {
            player.release()
            Log.w("P10Audio","Cannot play $name",e)
            null
        }
    }

    private fun finished(player: MediaPlayer) {
        when (player) {
            ambient -> ambient = null
            cue -> cue = null
            voice -> voice = null
            else -> return
        }
        player.release()
    }

    fun stopVoice() { voice?.release(); voice = null }

    private fun stopForegroundSounds() {
        stopVoice()
        cue?.release()
        cue = null
    }

    fun assessment(successful: Boolean) = playCue(if (successful) "signal_confirm" else "signal_review")

    private fun playCue(name: String) {
        if (!audible || settings.cueLevel == 0 || voice != null) return
        cue?.release()
        cue = play(name,settings.cueLevel)
    }

    fun narrate(step: String) {
        if (!audible || step != stepId || settings.voiceLevel == 0) return
        stopForegroundSounds()
        voice = play(step,settings.voiceLevel)
    }

    private fun refresh(previous: Settings? = null) {
        if (!audible) {
            if (ambient != null || voice != null || cue != null) Log.i("P10Audio","silenced")
            ambient?.release()
            ambient = null
            stopForegroundSounds()
            return
        }
        if (settings.ambientLevel == 0) { ambient?.release(); ambient = null }
        else if (ambient == null) ambient = play("station",settings.ambientLevel,true)
        else if (previous?.ambientLevel != settings.ambientLevel) ambient?.gain(settings.ambientLevel)
        if (settings.voiceLevel == 0) stopVoice()
        else if (previous?.voiceLevel != settings.voiceLevel) voice?.gain(settings.voiceLevel)
        if (settings.cueLevel == 0) { cue?.release(); cue = null }
        else if (previous?.cueLevel != settings.cueLevel) cue?.gain(settings.cueLevel)
    }

    override fun onActivityResumed(activity: Activity) { resumed.add(activity); refresh() }
    override fun onActivityPaused(activity: Activity) { resumed.remove(activity); refresh() }
    override fun onActivityDestroyed(activity: Activity) { resumed.remove(activity); refresh() }
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
    override fun onActivityStarted(activity: Activity) {}
    override fun onActivityStopped(activity: Activity) {}
    override fun onActivitySaveInstanceState(activity: Activity,outState: Bundle) {}
}
