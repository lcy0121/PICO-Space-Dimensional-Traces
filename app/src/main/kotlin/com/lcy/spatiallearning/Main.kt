package com.lcy.spatiallearning

import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.content.HomeStage
import com.lcy.spatiallearning.spatial.PrototypeController
import com.lcy.spatiallearning.ui.PrototypeControls
import com.lcy.spatiallearning.ui.PrototypeExplanation
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.*

fun mainApp(scope: SpatialAppScope) = with(scope) {
    val controller = PrototypeController()
    DefaultStage { PicoTheme { HomeStage(controller) } }
    WindowContainer("p03-controls", form = Form.Planar, defaultSize = WindowContainerSize(760.dp, 650.dp)) {
        PicoTheme { PrototypeControls(controller, standalone = true) }
    }
    WindowContainer("p03-info", form = Form.Planar, defaultSize = WindowContainerSize(700.dp, 520.dp)) {
        PicoTheme { PrototypeExplanation(controller) }
    }
}
