package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import io.github.suqi8.coui.kmp.squircle.SquircleShape
import io.github.suqi8.coui.kmp.theme.COUIRoundCorner
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import com.aritxonly.teakui.adapter.segment.ChannelSegmentContent
import com.aritxonly.teakui.adapter.segment.LocalSegmentPalette
import com.aritxonly.teakui.adapter.segment.ChannelSegmentStyle
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.MaterialRenderer
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.basic.SegmentButton
import io.github.suqi8.coui.kmp.basic.SegmentButtonDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.theme.COUITheme

@ThemeImplementation
internal object ColorMaterial : MaterialRenderer {
    @Composable override fun systemMaterialInteraction(): Modifier = colorMaterialInteraction()
    @Composable override fun systemMaterialSurface(): Modifier = colorSystemMaterial(CircleShape)
}

@Composable
fun colorSystemMaterial(shape: Shape): Modifier = colorSystemMaterial(shape, interactive = false)

@Composable
fun colorSystemMaterial(shape: Shape, interactive: Boolean): Modifier {
    val scheme = COUITheme.colorScheme
    val provider = LocalMaterialBackdrop.current
    val radius = FloatingToolbarDefaults.ShadowElevation
    // COUI 2.1.0 的 floatingNavigationBarShadow 为 internal；此处保留其同源配方。
    val shadow = remember(radius) { Shadow(radius = radius, color = Color.Black,
        offset = DpOffset(0.dp, radius * .2f), alpha = 45f / 255f) }
    val fill = if (provider == null || !LocalCOUIMaterialEffectEnabled.current) {
        Modifier.background(FloatingToolbarDefaults.defaultColor(), shape)
    } else {
        val spec = FloatingToolbarDefaults.backdropSpec(scheme.isDark)
        remember(provider, spec, shape) { provider.materialBackdrop(spec, shape) }
    }
    val motion = if (interactive) colorMaterialInteraction() else Modifier
    return motion.dropShadow(shape, shadow).then(fill)
}

@OptIn(ThemeImplementation::class)
@Composable
internal fun ColorSegment(labels: List<String>, selected: Int, select: (Int) -> Unit,
    modifier: Modifier, material: Boolean, position: State<Float>?, overflowSlots: Int?) {
    val selection = LocalSegmentPalette.current?.selection(position != null, overflowSlots != null)
    val colors = if (selection == null) SegmentButtonDefaults.segmentButtonColors()
        else SegmentButtonDefaults.segmentButtonColors(
            indicatorColor = selection.indicator,
            selectedTextColor = selection.label,
        )
    val surface = if (material) ColorMaterial.systemMaterialSurface() else Modifier
    if (overflowSlots == null) {
        SegmentButton(labels, selected, select, modifier.then(surface), responsiveWidthEnabled = false,
            colors = if (material) colors.copy(backgroundColor = Color.Transparent) else colors)
        return
    }
    val track = if (material) surface
        else Modifier.background(colors.backgroundColor, CircleShape)
    val indicatorShape = remember { SquircleShape(COUIRoundCorner.Full, COUIRoundCorner.CapsuleWeight) }
    val style = ChannelSegmentStyle(colors.selectedTextColor, colors.unselectedTextColor,
        Modifier.shadow(2.dp, indicatorShape, ambientColor = colors.indicatorShadowColor,
            spotColor = colors.indicatorShadowEndColor).background(colors.indicatorColor, indicatorShape))
    BoxWithConstraints(modifier, contentAlignment = Alignment.Center) {
        val slotWidth = minOf(64.dp, ((maxWidth - 8.dp) / overflowSlots).coerceAtLeast(1.dp))
        Box(Modifier.height(40.dp).then(track).clip(CircleShape).padding(4.dp)) {
            ChannelSegmentContent(labels, selected, select, slotWidth, position, overflowSlots, style)
        }
    }
}
