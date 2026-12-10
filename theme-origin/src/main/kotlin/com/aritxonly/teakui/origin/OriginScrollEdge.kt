@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)
package com.aritxonly.teakui.origin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import com.aritxonly.teakui.adapter.ProgressiveTopBarLayers
import com.aritxonly.teakui.chrome.LocalProgressiveTopBarMaterialHosted
import com.aritxonly.teakui.chrome.ProgressiveTopBarMaterial
import com.aritxonly.teakui.material.LocalSystemGlassBackdrop
import com.aritxonly.teakui.material.LocalTeakBackdrop
import com.aritxonly.teakui.material.LocalTeakMaterialSpec
import com.kyant.backdrop.drawPlainBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.runtimeShaderEffect
import top.yukonga.miuix.kmp.theme.MiuixTheme

// 沿用 ALG ProgressiveBlurContent 的先模糊、后遮罩顺序，使用 COUI 的三次衰减曲线。
private const val EdgeMask = """
uniform shader content;
uniform float height;
layout(color) uniform half4 tint;
half4 main(float2 point) {
    float y = clamp(point.y / height, 0.0, 1.0);
    return mix(content.eval(point), tint, 0.36) * (1.0 - y * y * y);
}
"""

internal object OriginScrollEdge : ProgressiveTopBarLayers {
    override fun targetProgress(scrollProgress: Float?) = scrollProgress ?: 1f

    @Composable
    override fun Background(progress: State<Float>, modifier: Modifier) =
        OriginEdgeSurface(modifier.graphicsLayer { alpha = progress.value })
}

@Composable
internal fun OriginEdgeSurface(modifier: Modifier, baseColor: Color? = null) {
    val color = baseColor ?: MiuixTheme.colorScheme.background
    val source = LocalSystemGlassBackdrop.current ?: LocalTeakBackdrop.current
    val surface = if (source != null && LocalTeakMaterialSpec.current.textureBlurEnabled) {
        Modifier.drawPlainBackdrop(rememberOriginBackdrop(), shape = { RectangleShape }, effects = {
            blur(30f)
            runtimeShaderEffect("OriginScrollEdge", EdgeMask, "content") {
                setColorUniform("tint", color)
                setFloatUniform("height", size.height.coerceAtLeast(1f))
            }
        })
    } else Modifier.background(Brush.verticalGradient(listOf(color, color.copy(alpha = 0f))))
    Box(modifier.then(surface))
}

@Composable
internal fun OriginTopBarFrame(modifier: Modifier, content: @Composable BoxScope.() -> Unit) {
    if (LocalProgressiveTopBarMaterialHosted.current) Box(modifier, content = content)
    else ProgressiveTopBarMaterial(modifier = modifier, content = content)
}
