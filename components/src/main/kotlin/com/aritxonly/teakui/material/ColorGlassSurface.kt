@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui.material

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.color.colorMaterialOpacity
import com.aritxonly.teakui.color.colorSurfaceStroke
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.LocalTeakThemeMode

/** 表面按调用方原轮廓绘制；按钮、唱片和视频详情仍沿用业务提供的前景、交互与布局。 */
@Composable
internal fun ColorGlassSurface(
    modifier: Modifier, shape: Shape, tint: Color?, tintStyle: GlassTintStyle, materialAlpha: Float,
    contentAlignment: Alignment, content: @Composable BoxScope.() -> Unit,
) {
    val base = LocalThemeAdapter.current.glassSurface(shape, source = null, tint = tint,
        neutral = tintStyle == GlassTintStyle.Neutral, panel = false) { Modifier }
    Box(modifier, propagateMinConstraints = true, contentAlignment = contentAlignment) {
        val seed = if (tintStyle == GlassTintStyle.Neutral) null else tint
        Box(Modifier.matchParentSize().colorMaterialOpacity(materialAlpha)
            .then(base).then(if (seed != null) Modifier.background(seed, shape) else Modifier))
        Box(Modifier.clip(shape), contentAlignment = contentAlignment, content = content)
        // 唱片封面等可铺满整个内容区域。将同一份轮廓光落在内容上，渐隐只作用于材质。
        Box(Modifier.matchParentSize().colorSurfaceStroke(shape, materialAlpha))
    }
}

@Composable
internal fun colorGlassMaterial(shape: Shape): Modifier {
    return com.aritxonly.teakui.color.colorSystemMaterial(shape)
}

/** 为媒体控件提供主题材质，并用调用方指定的遮罩色维持前景对比度。 */
@Composable
fun Modifier.teakMediaControlMaterial(shape: Shape, scrim: Color): Modifier {
    return if (LocalTeakThemeMode.current == ThemeMode.Color) {
        then(colorGlassMaterial(shape)).background(scrim, shape)
    } else then(LocalThemeAdapter.current.videoOverlaySurface(shape, scrim))
}
