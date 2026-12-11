@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.chrome.LocalTopBarButtonMaterialProgress
import com.aritxonly.teakui.chrome.LocalTopBarScrollProgress
import com.aritxonly.teakui.chrome.LocalProgressiveTopBarMaterialHosted

/** Color 和 Origin 的顶栏材质常驻；Hyper 沿用页面滚动进度。 */
fun ThemeMode.topBarMaterialProgress(scrollProgress: Float?): Float? = when (this) {
    ThemeMode.Color, ThemeMode.Origin -> 1f
    else -> scrollProgress?.coerceIn(0f, 1f)
}

/** Hyper 可传入滚动进度使用主题玻璃，也可通过 fallback 自绘背景。前景始终完整显示。 */
@Composable
fun BoxScope.TeakOverlayTopBarMaterial(
    baseColor: Color? = null,
    dark: Boolean? = null,
    fallback: (@Composable BoxScope.() -> Unit)? = null,
    scrollProgress: Float? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val adapter = LocalThemeAdapter.current
    val resolvedProgress = LocalTeakThemeMode.current.topBarMaterialProgress(scrollProgress)
    val progress = rememberUpdatedState(resolvedProgress ?: 0f)
    with(adapter) {
        this@TeakOverlayTopBarMaterial.OverlayTopBarMaterial(baseColor, dark, fallback ?: {
            if (scrollProgress != null && !LocalProgressiveTopBarMaterialHosted.current) {
                progressiveTopBarLayers().Background(progress, Modifier.matchParentSize())
            }
        }) {
            if (resolvedProgress == null || LocalProgressiveTopBarMaterialHosted.current) content()
            else CompositionLocalProvider(
                LocalProgressiveTopBarMaterialHosted provides true,
                LocalTopBarScrollProgress provides (scrollProgress ?: LocalTopBarScrollProgress.current),
                LocalTopBarButtonMaterialProgress provides progress,
            ) { content() }
        }
    }
}
