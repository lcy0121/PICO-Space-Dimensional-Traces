package com.lcy.spatiallearning.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.lcy.spatiallearning.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
