// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui.origin.liquid

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.material.originGlassWhiteOverlay
import com.aritxonly.teakui.material.originGlassBlur
import com.aritxonly.teakui.material.originGlassShadowStyle
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.BackdropEffectScope
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.shapes.RoundedCornerStyle
import com.kyant.backdrop.highlight.HighlightStyle
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.Shadow
import com.kyant.shapes.Capsule

private val LightEdgeHighlight = Highlight(
    width = 1.dp,
    blurRadius = 1.1.dp,
    alpha = .72f,
    // 窄高光勾出玻璃轮廓，避免与折射带叠成浮雕边。
    style = HighlightStyle.Default(color = Color.White, blendMode = BlendMode.SrcOver, angle = 90f, falloff = 1.45f),
)

// 暗底上的白边对比更高，保留柔化宽度，只降低亮度峰值。
private val DarkEdgeHighlight = LightEdgeHighlight.copy(width = .75.dp, alpha = .17f)

internal fun originEdgeHighlight(isLight: Boolean) = if (isLight) LightEdgeHighlight else DarkEdgeHighlight

internal fun BackdropEffectScope.originGlassOptics(
    isLight: Boolean,
    blurRadius: Dp,
    refractionEnabled: Boolean,
    refractionProgress: Float = 1f,
) {
    if (isLight) vibrancy()
    blur(originGlassBlur(blurRadius).toPx())
    if (refractionEnabled && refractionProgress > 0f) {
        lens(
            8.dp.toPx() * refractionProgress,
            (if (isLight) 13.dp else 9.dp).toPx() * refractionProgress,
        )
    }
}

internal fun originLiquidShadow(isLight: Boolean): Shadow {
    val style = originGlassShadowStyle(isLight)
    return Shadow(radius = style.radius, offset = style.offset, color = style.color)
}

@Composable
internal fun liquidToolMaterial(
    backdrop: Backdrop,
    isInteractive: Boolean,
    refractionEnabled: Boolean,
    surfaceColor: Color,
    isLight: Boolean,
    shape: Shape = Capsule(RoundedCornerStyle.Continuous),
    blurRadius: Dp = 8.dp,
    showShadow: Boolean = true,
): Modifier {
    val interactiveHighlight = if (isInteractive) {
        val scope = rememberCoroutineScope()
        remember(scope) { InteractiveHighlight(scope) }
    } else null

    // ALG 透镜需要圆角半径；自定义路径仍可按原轮廓采样、模糊和混色。
    val supportsLens = shape is com.kyant.shapes.RoundedRectangularShape ||
        shape is androidx.compose.foundation.shape.CornerBasedShape
    val shadow = if (showShadow) originLiquidShadow(isLight) else null
    val whiteOverlay = originGlassWhiteOverlay(isLight)
    return (interactiveHighlight?.chromeMotion() ?: Modifier).drawBackdrop(
        backdrop = backdrop,
        shape = { shape },
        effects = { originGlassOptics(isLight, blurRadius, refractionEnabled && supportsLens) },
        highlight = { if (supportsLens) originEdgeHighlight(isLight) else null },
        shadow = shadow?.let { { it } },
        onDrawSurface = {
            drawRect(surfaceColor)
            drawRect(whiteOverlay)
        },
    ).then(interactiveHighlight?.chromeOverlay(shape) ?: Modifier)
}
