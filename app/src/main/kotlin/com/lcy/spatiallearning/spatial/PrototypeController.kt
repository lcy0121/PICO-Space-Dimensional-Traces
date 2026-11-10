package com.lcy.spatiallearning.spatial

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Owned by the application DSL, shared across native windows; not a saved learning record. */
class PrototypeController {
    var state by mutableStateOf(PrototypeState())
        private set
    var selection by mutableStateOf("点选平面或样本；拖动平面可调整方向")
        private set

    fun change(next: PrototypeState) {
        if (state == next) return
        state = next
        Log.i("P03", "state=$next")
    }
    fun select(label: String) {
        selection = label
        Log.i("P03", "selection=$label")
    }
}
