package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import io.github.suqi8.coui.kmp.squircle.SquircleShape
import io.github.suqi8.coui.kmp.theme.COUIRoundCorner
import androidx.compose.runtime.CompositionLocalProvider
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
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.theme.COUITheme

@ThemeImplementation
internal object ColorMaterial : MaterialRenderer {
    @Composable override fun systemMaterialShadow(shape: Shape, alpha: Float, alphaProvider: (() -> Float)?): Modifier =
        Modifier.colorFloatingShadow(shape, alpha, alphaProvider)
    @Composable override fun systemMaterialInteraction(): Modifier = colorMaterialInteraction()
    @Composable override fun systemMaterialSurface(): Modifier = colorSystemMaterial(CircleShape)
    @Composable override fun interactiveSystemMaterialSurface(): Modifier = colorSystemMaterial(CircleShape, interactive = true)
}

@Composable
fun colorSystemMaterial(shape: Shape): Modifier = colorSystemMaterial(shape, interactive = false)

@Composable
@OptIn(ThemeImplementation::class)
fun colorSystemMaterial(shape: Shape, interactive: Boolean): Modifier {
    val motion = if (interactive) colorMaterialInteraction() else Modifier
    return motion.then(colorMaterialBase(shape)).colorSurfaceStroke(shape)
        .then(if (interactive) Modifier.colorMaterialTouchLight(shape) else Modifier)
}

@Composable
@ThemeImplementation
fun colorMaterialBase(shape: Shape): Modifier {
    val scheme = COUITheme.colorScheme
    val provider = LocalMaterialBackdrop.current
    val fill = if (provider == null || !LocalCOUIMaterialEffectEnabled.current) {
        Modifier.background(FloatingToolbarDefaults.defaultColor(), shape)
    } else {
        val spec = FloatingToolbarDefaults.backdropSpec(scheme.isDark)
        remember(provider, spec, shape) { provider.materialBackdrop(spec, shape) }
    }
    return ColorMaterial.systemMaterialShadow(shape).then(fill)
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
    if (overflowSlots == null) {
        val provider = LocalMaterialBackdrop.current
        val spec = FloatingToolbarDefaults.backdropSpec(COUITheme.colorScheme.isDark)
        // 轨道与两侧工具取同一份底色；高光、滑块和触点光由原生 Segment 自行绘制一次。
        val trackProvider = remember(provider, spec) {
            provider?.let { source -> MaterialBackdropProvider { _, shape -> source.materialBackdrop(spec, shape) } }
        }
        val layout = if (material) modifier.then(ColorMaterial.systemMaterialShadow(CircleShape)) else modifier
        CompositionLocalProvider(LocalMaterialBackdrop provides trackProvider) {
            SegmentButton(labels, selected, select, layout, responsiveWidthEnabled = false,
                materialEffect = material && LocalCOUIMaterialEffectEnabled.current,
                colors = if (material) colors.copy(backgroundColor = FloatingToolbarDefaults.defaultColor()) else colors)
        }
        return
    }
    val track = if (material) ColorMaterial.systemMaterialSurface().colorSegmentTouchLight(CircleShape)
        else Modifier.background(colors.backgroundColor, CircleShape)
    val indicatorShape = remember { SquircleShape(COUIRoundCorner.Full, COUIRoundCorner.CapsuleWeight) }
    val style = ChannelSegmentStyle(colors.selectedTextColor, colors.unselectedTextColor,
        Modifier.colorSegmentIndicatorShadow(indicatorShape, colors.indicatorShadowColor,
            colors.indicatorShadowEndColor, schemeIsDark = COUITheme.colorScheme.isDark)
            .background(colors.indicatorColor, indicatorShape)
            .then(if (material) Modifier.colorSegmentIndicatorEdge(indicatorShape) else Modifier))
    BoxWithConstraints(modifier, contentAlignment = Alignment.Center) {
        val slotWidth = minOf(64.dp, ((maxWidth - 8.dp) / overflowSlots).coerceAtLeast(1.dp))
        Box(Modifier.height(40.dp).then(track).clip(CircleShape).padding(4.dp)) {
            ChannelSegmentContent(labels, selected, select, slotWidth, position, overflowSlots, style)
        }
    }
}
