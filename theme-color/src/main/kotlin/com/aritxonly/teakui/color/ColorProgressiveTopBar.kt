package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.aritxonly.teakui.adapter.ProgressiveTopBarLayers
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider

@OptIn(ThemeImplementation::class)
@Composable
internal fun rememberColorProgressiveTopBar(): ProgressiveTopBarLayers {
    val glow = rememberColorOverlayBackdrop()
    val foreground = rememberMaterialBackdropProvider(rememberColorChromeWithOverlay(glow))
    return remember(glow, foreground) { ColorProgressiveTopBar(glow, foreground) }
}

@OptIn(ThemeImplementation::class)
private class ColorProgressiveTopBar(
    val glow: LayerBackdrop?,
    val foreground: MaterialBackdropProvider?,
) : ProgressiveTopBarLayers {
    override fun targetProgress(scrollProgress: Float?) = 1f

    @Composable
    override fun Background(progress: State<Float>, modifier: Modifier) {
        ColorPageGlow(if (glow == null) modifier else modifier.layerBackdrop(glow))
    }

    @Composable
    override fun Foreground(content: @Composable () -> Unit) {
        CompositionLocalProvider(LocalMaterialBackdrop provides foreground, content = content)
    }
}
