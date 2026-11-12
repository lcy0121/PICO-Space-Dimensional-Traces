package com.lcy.spatiallearning.spatial

/** Main-thread owner cleanup covers allocations not yet bound during suspend initialization. */
class InitializationCleanup {
    private val releases=mutableListOf<()->Unit>()
    private var closed=false
    fun register(release: ()->Unit) {
        if(closed) release() else releases.add(release)
    }
    fun close() {
        if(closed) return
        closed=true
        val pending=releases.asReversed().toList();releases.clear()
        var failure: Throwable?=null
        pending.forEach { release->try { release() } catch(e: Throwable) {
            if(failure==null) failure=e else failure!!.addSuppressed(e)
        } }
        failure?.let { throw it }
    }
}
