package com.lcy.spatiallearning

import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.feature.archive.ArchivePanel
import com.lcy.spatiallearning.feature.mapping.MappingDataPanel
import com.lcy.spatiallearning.feature.hub.HubScene
import com.lcy.spatiallearning.feature.projection.ProjectionDataPanel
import com.lcy.spatiallearning.ui.*
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.*

fun mainApp(scope: SpatialAppScope) = with(scope) {
    DefaultStage { PicoTheme { LearningAccess { HubScene(it) } } }
    WindowContainer(LearningWindows.ARCHIVE,form=Form.Planar,defaultSize=WindowContainerSize(900.dp,800.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.ARCHIVE) { PicoTheme { LearningAccess { ArchivePanel(it) } } }
    }
    WindowContainer(LearningWindows.INFO,form=Form.Planar,defaultSize=WindowContainerSize(760.dp,720.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.INFO) { PicoTheme { LearningAccess { ExplanationPanel(it) } } }
    }
    WindowContainer(LearningWindows.CONTROLS,form=Form.Planar,defaultSize=WindowContainerSize(800.dp,760.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.CONTROLS) { PicoTheme { LearningAccess { ExperimentControls(it) } } }
    }
    WindowContainer(LearningWindows.SETTINGS,form=Form.Planar,defaultSize=WindowContainerSize(720.dp,660.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.SETTINGS) { PicoTheme { LearningAccess { SettingsPanel(it) } } }
    }
    WindowContainer(LearningWindows.PROJECTION_DATA,form=Form.Planar,defaultSize=WindowContainerSize(820.dp,780.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.PROJECTION_DATA) { PicoTheme { LearningAccess { ProjectionDataPanel(it) } } }
    }
    WindowContainer(LearningWindows.DISTANCE_DATA,form=Form.Planar,defaultSize=WindowContainerSize(840.dp,760.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.DISTANCE_DATA) { PicoTheme { LearningAccess { com.lcy.spatiallearning.feature.distance.DistanceDataPanel(it) } } }
    }
    WindowContainer(LearningWindows.MAPPING_DATA,form=Form.Planar,defaultSize=WindowContainerSize(840.dp,760.dp),enableMaterialBackground=false) {
        LearningWindows.Content(LearningWindows.MAPPING_DATA) { PicoTheme { LearningAccess { MappingDataPanel(it) } } }
    }
}
