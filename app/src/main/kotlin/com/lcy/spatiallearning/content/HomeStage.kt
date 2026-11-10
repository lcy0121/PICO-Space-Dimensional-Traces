package com.lcy.spatiallearning.content

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lcy.spatiallearning.R
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.foundation.material.backgroundMaterial
import com.pico.spatial.ui.platform.Material

/** A visible native bootstrap marker; course content belongs to later P-items. */
@Composable
fun HomeStage() {
    SpatialView(
        initial = { content, attachments ->
            attachments.entity(id = "bootstrap")?.let { panel ->
                panel.components[TransformComponent::class.java]?.setPosition(Vector3(0f, 1.5f, -1.5f))
                content.addEntity(panel)
            }
        },
        attachments = {
            AttachmentPanel(id = "bootstrap") {
                Column(
                    modifier = Modifier.size(720.dp, 280.dp).backgroundMaterial(true, Material.Regular),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = stringResource(R.string.bootstrap_title), color = PicoTheme.colorScheme.labelPrimary,
                        style = PicoTheme.typography.titleLarge, textAlign = TextAlign.Center)
                    Text(text = stringResource(R.string.bootstrap_status), color = PicoTheme.colorScheme.labelPrimary,
                        textAlign = TextAlign.Center)
                }
            }
        }
    )
}
