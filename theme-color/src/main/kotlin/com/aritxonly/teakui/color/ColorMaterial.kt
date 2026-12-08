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
import com.aritxonly.teakui.adapter.segment.ChannelSegmentStyle
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.MaterialRenderer
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.basic.SegmentButton
import io.github.suqi8.coui.kmp.basic.SegmentButtonDefaults
import io.github.suqi8.coui.kmp.effect.COUIMaterialEffect.materialPanel
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.theme.COUITheme

internal val LocalToolbarMaterial = staticCompositionLocalOf { false }

@ThemeImplementation
internal object ColorMaterial : MaterialRenderer {
    @Composable override fun systemMaterialSurface(): Modifier {
        // 顶栏已对页面做过凝光处理，继续在该层上使用工具按钮配方以保持一致。
        if (LocalToolbarMaterial.current) return toolbarPanel()
        val scheme = COUITheme.colorScheme
        val provider = LocalMaterialBackdrop.current
        if (provider == null || !LocalCOUIMaterialEffectEnabled.current) {
            return Modifier.background(scheme.bar, CircleShape)
        }
        val spec = FloatingToolbarDefaults.backdropSpec(scheme.isDark)
        val backdrop = remember(provider, spec) { provider.materialBackdrop(spec, CircleShape) }
        val radius = FloatingToolbarDefaults.ShadowElevation
        val shadow = remember(radius) { Shadow(radius = radius, color = Color.Black,
            offset = DpOffset(0.dp, radius * .2f), alpha = 45f / 255f) }
        return Modifier.dropShadow(CircleShape, shadow).then(backdrop)
    }
}

@Composable
private fun toolbarPanel(): Modifier =
    Modifier.materialPanel(remember { MutableInteractionSource() }, cornerRadius = 1000.dp, motionEnabled = false)

@OptIn(ThemeImplementation::class)
@Composable
internal fun ColorSegment(labels: List<String>, selected: Int, select: (Int) -> Unit,
    modifier: Modifier, material: Boolean, position: State<Float>?, overflowSlots: Int?) {
    val colors = SegmentButtonDefaults.segmentButtonColors()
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
