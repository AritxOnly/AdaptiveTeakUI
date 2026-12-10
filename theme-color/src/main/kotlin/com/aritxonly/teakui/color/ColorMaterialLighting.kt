@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)
@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import com.aritxonly.teakui.adapter.contourDepthMask
import com.aritxonly.teakui.adapter.ThemeImplementation
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarStrokeDark
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarStrokeLight
import io.github.suqi8.coui.kmp.basic.configureFloatingNavigationBarEdge
import io.github.suqi8.coui.kmp.basic.popupSpotLightInput
import io.github.suqi8.coui.kmp.basic.rememberPopupSpotLight
import io.github.suqi8.coui.kmp.effect.FrameworkEdgeBlendMode
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.effect.ShadowEdgeShader
import io.github.suqi8.coui.kmp.effect.SpotLightShader
import io.github.suqi8.coui.kmp.effect.SpotLightType
import io.github.suqi8.coui.kmp.effect.StrokeEffectParams
import io.github.suqi8.coui.kmp.effect.splitFrameworkStroke
import io.github.suqi8.coui.kmp.shader.RuntimeShader
import io.github.suqi8.coui.kmp.shader.asBrush
import io.github.suqi8.coui.kmp.shader.isRuntimeShaderSupported
import io.github.suqi8.coui.kmp.theme.COUITheme

// COUI 2.1.0 SegmentButton 的 INDICATOR_STROKE 参数，滑块只绘制边缘光。
private val indicatorLight = StrokeEffectParams(0.8f, 1.8f, 0f, 0.05f, 0f, 1f)
private val indicatorDark = StrokeEffectParams(0.15f, 1.8f, 0f, 0.02f, 0f, 1f)

@Composable
internal fun Modifier.colorSegmentIndicatorEdge(shape: Shape): Modifier =
    colorStroke(shape, indicator = true, opacity = 1f)

@Composable
@ThemeImplementation
fun Modifier.colorSurfaceStroke(shape: Shape, opacity: Float = 1f): Modifier =
    colorStroke(shape, indicator = false, opacity = opacity.coerceIn(0f, 1f))

@Composable
private fun Modifier.colorStroke(shape: Shape, indicator: Boolean, opacity: Float): Modifier {
    if (!LocalCOUIMaterialEffectEnabled.current || !isRuntimeShaderSupported()) return this
    val edge = remember { RuntimeShader(ShadowEdgeShader.Source) }
    val shadow = if (indicator) null else remember { RuntimeShader(ShadowEdgeShader.Source) }
    val dark = COUITheme.colorScheme.isDark
    val params = if (indicator) {
        if (dark) indicatorDark else indicatorLight
    } else {
        if (dark) FloatingNavigationBarStrokeDark else FloatingNavigationBarStrokeLight
    }
    val opacityState = rememberUpdatedState(opacity)
    return then(remember(shape, indicator, edge, shadow, params) {
        cachedColorStroke(shape, indicator, edge, shadow, params, opacityState)
    })
}

private fun cachedColorStroke(
    shape: Shape,
    indicator: Boolean,
    edge: RuntimeShader,
    shadow: RuntimeShader?,
    params: StrokeEffectParams,
    opacityState: State<Float>,
): Modifier = Modifier.drawWithCache {
    val outline = shape.createOutline(size, layoutDirection, this)
    val bounds = outline.bounds
    if (bounds.isEmpty) return@drawWithCache onDrawWithContent { drawContent() }
    val path = Path().apply { addOutline(outline) }
    val width = bounds.width
    val height = bounds.height
    val radius = minOf(width, height) * 0.5f
    val tracePath = outline is Outline.Generic && !indicator
    val common = when (outline) {
        // COUI 着色器按左下、右下、右上、左上的次序读取圆角。
        is Outline.Rounded -> ShadowEdgeShader.commonArray(width, height, radius, 2f).apply {
            this[6] = outline.roundRect.bottomLeftCornerRadius.x
            this[7] = outline.roundRect.bottomRightCornerRadius.x
            this[8] = outline.roundRect.topRightCornerRadius.x
            this[9] = outline.roundRect.topLeftCornerRadius.x
        }
        is Outline.Rectangle -> ShadowEdgeShader.commonArray(width, height, 0f, 2f)
        is Outline.Generic -> ShadowEdgeShader.commonArray(width, height, if (indicator) radius else 0f, 2f)
    }
    configureFloatingNavigationBarEdge(edge, width, height, radius, params)
    edge.setFloatUniform("u_commonArray", common)
    if (shadow == null) {
        edge.setFloatUniform("u_shadow", 0f)
    } else {
        configureFloatingNavigationBarEdge(shadow, width, height, radius, params)
        shadow.setFloatUniform("u_commonArray", common)
        splitFrameworkStroke(shadowPass = shadow, edgePass = edge)
    }
    // COUI 的内阴影在窄边缘光以外继续过渡；路径采样必须覆盖它的有效距离。
    val reach = minOf(radius, 56.dp.toPx())
    val depthMask = if (tracePath) contourDepthMask(path, bounds, reach) else null
    val edgeBrush = if (depthMask != null) edge.contourBrush(bounds, depthMask, reach) else edge.asBrush()
    val shadowBrush = if (depthMask != null) shadow?.contourBrush(bounds, depthMask, reach) else shadow?.asBrush()
    val edgeBlend = if (indicator) BlendMode.SrcOver else FrameworkEdgeBlendMode
    onDrawWithContent {
        // 头像与强调色可以覆盖整个表面，轮廓应落在它们上面。
        drawContent()
        // 滚动渐隐仅使绘制失效，方向着色器和轮廓距离遮罩仍可复用。
        val alpha = opacityState.value
        clipPath(path) {
            if (tracePath) {
                if (shadowBrush != null) drawRect(shadowBrush, bounds.topLeft, bounds.size, alpha = alpha)
                drawRect(edgeBrush, bounds.topLeft, bounds.size, alpha = alpha, blendMode = edgeBlend)
            } else translate(bounds.left, bounds.top) {
                if (shadowBrush != null) drawRect(shadowBrush, size = bounds.size, alpha = alpha)
                drawRect(edgeBrush, size = bounds.size, alpha = alpha, blendMode = edgeBlend)
            }
        }
    }
}

@Composable
@ThemeImplementation
fun Modifier.colorMaterialTouchLight(shape: Shape): Modifier = colorTouchLight(shape, SpotLightType.OpaqueMedium2)

@Composable
internal fun Modifier.colorSegmentTouchLight(shape: Shape): Modifier = colorTouchLight(shape, SpotLightType.Capsule2)

@Composable
private fun Modifier.colorTouchLight(shape: Shape, type: SpotLightType): Modifier {
    if (!LocalCOUIMaterialEffectEnabled.current || !isRuntimeShaderSupported()) return this
    val light = rememberPopupSpotLight()
    val shader = remember { RuntimeShader(SpotLightShader.Source) }
    val dark = COUITheme.colorScheme.isDark
    return popupSpotLightInput(light, enabled = true).drawWithCache {
        val clip = Path().apply { addOutline(shape.createOutline(size, layoutDirection, this@drawWithCache)) }
        val brush = shader.asBrush()
        onDrawWithContent {
            drawContent()
            val glow = light.progress.value
            if (glow > 0f) {
                val position = light.position.value
                SpotLightShader.setUniforms(shader, position.x, position.y,
                    SpotLightShader.radius(glow, light.extinguishing, type.endRadius),
                    type.endIntensity(dark) * glow, type.noise(dark), type.dither(dark))
                clipPath(clip) { drawRect(brush, blendMode = type.blendMode(dark)) }
            }
        }
    }
}
