@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.aritxonly.teakui.adapter.LocalThemeAdapter

/** 沉浸式顶栏复用业务前景。主题可提供系统材质，或绘制页面原有的背景过渡。 */
@Composable
fun BoxScope.TeakOverlayTopBarMaterial(
    baseColor: Color? = null,
    dark: Boolean? = null,
    fallback: @Composable BoxScope.() -> Unit = {},
    content: @Composable BoxScope.() -> Unit,
) {
    with(LocalThemeAdapter.current) {
        this@TeakOverlayTopBarMaterial.OverlayTopBarMaterial(baseColor, dark, fallback, content)
    }
}
