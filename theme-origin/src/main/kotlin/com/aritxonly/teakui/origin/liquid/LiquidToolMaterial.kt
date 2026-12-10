// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastCoerceAtMost
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.shapes.RoundedCornerStyle
import com.kyant.backdrop.highlight.HighlightStyle
import com.kyant.backdrop.highlight.Highlight
import com.kyant.shapes.Capsule
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.tanh

private val LightEdgeHighlight = Highlight(
    width = 1.2.dp,
    blurRadius = 1.25.dp,
    alpha = .98f,
    // 高光按背景亮度混合，避免浅色底图在上下缘叠加成实白边线。
    style = HighlightStyle.Default(color = Color.White, blendMode = BlendMode.SrcOver, angle = 90f, falloff = 1.45f),
)

// 暗底上的白边对比更高，保留柔化宽度，只降低亮度峰值。
private val DarkEdgeHighlight = LightEdgeHighlight.copy(width = .78.dp, alpha = .18f)

internal fun originEdgeHighlight(isLight: Boolean) = if (isLight) LightEdgeHighlight else DarkEdgeHighlight

@Composable
internal fun liquidToolMaterial(
    backdrop: Backdrop,
    isInteractive: Boolean,
    refractionEnabled: Boolean,
    surfaceColor: Color,
    isLight: Boolean,
    shape: Shape = Capsule(RoundedCornerStyle.Continuous),
    blurRadius: androidx.compose.ui.unit.Dp = 2.dp,
): Modifier {
    val animationScope = rememberCoroutineScope()

    val interactiveHighlight = remember(animationScope) {
        InteractiveHighlight(
            animationScope = animationScope
        )
    }

    // ALG 透镜需要圆角半径；自定义路径仍可按原轮廓采样、模糊和混色。
    val supportsLens = shape is com.kyant.shapes.RoundedRectangularShape || shape is androidx.compose.foundation.shape.CornerBasedShape
    return Modifier
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                if (isLight) vibrancy()
                blur(blurRadius.toPx())
                if (refractionEnabled && supportsLens) lens(15.dp.toPx(), (if (isLight) 32.dp else 19.dp).toPx(), depthEffect = true)
            },
            highlight = { if (supportsLens) originEdgeHighlight(isLight) else null },
            shadow = { null },
            layerBlock = if (isInteractive) {
                {
                    val width = size.width
                    val height = size.height

                    val progress = interactiveHighlight.pressProgress.coerceIn(0f, 1f)
                    val scale = lerp(1f, 1f + 4f.dp.toPx() / size.height, progress)

                    val maxOffset = size.minDimension
                    val initialDerivative = 0.05f
                    val offset = interactiveHighlight.offset
                    translationX = maxOffset * tanh(initialDerivative * offset.x / maxOffset)
                    translationY = maxOffset * tanh(initialDerivative * offset.y / maxOffset)

                    val maxDragScale = 4f.dp.toPx() / size.height
                    val offsetAngle = atan2(offset.y, offset.x)
                    scaleX =
                        scale +
                                maxDragScale * abs(cos(offsetAngle) * offset.x / size.maxDimension) *
                                (width / height).fastCoerceAtMost(1f)
                    scaleY =
                        scale +
                                maxDragScale * abs(sin(offsetAngle) * offset.y / size.maxDimension) *
                                (height / width).fastCoerceAtMost(1f)
                }
            } else {
                null
            },
            onDrawSurface = {
                drawRect(surfaceColor)
            }
        )
        .then(if (isInteractive) interactiveHighlight.chromeOverlay(shape).then(interactiveHighlight.chromeGestureModifier) else Modifier)
}
