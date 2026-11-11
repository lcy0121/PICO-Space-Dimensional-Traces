package com.lcy.spatiallearning.spatial

/** Render-owner-thread protocol: never publish into a half-built or disposed native scene. */
class ScenePublication<T: Any> {
    var disposed: Boolean=false
        private set
    private var populated=false
    private var latest: T?=null
    fun seed(value: T) { if(!disposed && latest==null) latest=value }
    fun offer(value: T): T? {
        if(disposed) return null
        latest=value
        return if(populated) value else null
    }
    fun ready(): T? {
        if(disposed) return null
        populated=true
        return latest
    }
    fun dispose() { disposed=true;latest=null }
}
