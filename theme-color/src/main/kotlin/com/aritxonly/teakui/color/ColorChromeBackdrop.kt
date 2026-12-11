@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.graphicsLayer
import com.aritxonly.teakui.chrome.LocalProgressiveTopBarMaterialHosted
import com.aritxonly.teakui.chrome.rememberTopBarEdgeProgress
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import io.github.suqi8.coui.kmp.basic.popupMaterialEffect
import io.github.suqi8.coui.kmp.basic.rememberPopupPanelLight
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalDensity
import io.github.suqi8.coui.kmp.blur.Backdrop as CouiBackdrop
import io.github.suqi8.coui.kmp.blur.MaterialBlurDefaults
import io.github.suqi8.coui.kmp.blur.couiMaterialBlur
import io.github.suqi8.coui.kmp.blur.TopAppBarGlow
import io.github.suqi8.coui.kmp.blur.TopAppBarGlowDefaults
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.LocalPopupMaterialBlur
import io.github.suqi8.coui.kmp.theme.COUITheme

private val LocalColorChromeSource = staticCompositionLocalOf<CouiBackdrop?> { null }
private val LocalRecordingPage = staticCompositionLocalOf { false }

@Composable
fun ProvideColorChromeBackdrop(backdrop: CouiBackdrop?, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalRecordingPage provides false,
        LocalColorChromeSource provides backdrop,
        LocalMaterialBackdrop provides rememberMaterialBackdropProvider(backdrop),
        LocalPopupMaterialBlur provides rememberPopupMaterialBlur(backdrop),
        content = content,
    )
}

@Composable
fun ColorPageRecording(content: @Composable () -> Unit) {
    // 禁止正文采样正在录制自己的图层，独立弹窗仍然可以读页面的显示列表。
    CompositionLocalProvider(LocalRecordingPage provides true, LocalMaterialBackdrop provides null, content = content)
}

@Composable
fun ColorPageGlow(modifier: Modifier = Modifier, baseColor: Color? = null, dark: Boolean? = null,
    progress: State<Float> = rememberTopBarEdgeProgress(),
) {
    val colors = COUITheme.colorScheme
    val source = LocalColorChromeSource.current
    val visible = remember(progress) { derivedStateOf { progress.value > 0.001f } }
    // 把透明度录进凝光层，回顶时以空层覆盖上一帧，按钮继续采样正文。
    Box(modifier.graphicsLayer { alpha = progress.value }) {
        if (!visible.value) return@Box
        if (source != null && !LocalRecordingPage.current && LocalCouiBlurEnabled.current) {
            TopAppBarGlow(
                backdrop = source,
                scrollOffsetPx = with(LocalDensity.current) { TopAppBarGlowDefaults.AlphaScrollThreshold.toPx() },
                isDark = dark ?: colors.isDark,
                baseColor = baseColor ?: colors.backgroundWithCard,
                enabled = true,
            )
        } else {
            Box(Modifier.fillMaxSize().background(baseColor ?: colors.bar))
        }
    }
}

@Composable
fun Modifier.colorChromePopupSurface(shape: Shape): Modifier {
    val source = LocalColorChromeSource.current
    val colors = COUITheme.colorScheme
    val surface = if (source != null && LocalCouiBlurEnabled.current && !LocalRecordingPage.current) {
        couiMaterialBlur(source, MaterialBlurDefaults.popup(colors.isDark), shape = shape)
    } else background(colors.bar, shape)
    // 模糊和凝光描边是 COUI 原生弹窗中两道独立的绘制，即使无采样源也可以绘制描边。
    return surface.clip(shape).popupMaterialEffect(
        enabled = LocalCOUIMaterialEffectEnabled.current,
        spotLight = rememberPopupPanelLight(),
    )
}

@Composable
fun rememberColorChromeWithOverlay(overlay: CouiBackdrop?): CouiBackdrop? =
    rememberCombinedColorBackdrop(LocalColorChromeSource.current, overlay)

/** 在自定义顶栏中把凝光层与正文合成后交给前景控件采样。 */
@Composable
fun BoxScope.ColorTopBarGlow(
    baseColor: Color? = null, dark: Boolean? = null,
    progress: State<Float> = rememberTopBarEdgeProgress(),
    content: @Composable BoxScope.() -> Unit,
) {
    if (LocalProgressiveTopBarMaterialHosted.current) {
        content()
        return
    }
    val overlay = rememberColorOverlayBackdrop()
    val source = rememberColorChromeWithOverlay(overlay)
    ColorPageGlow(
        Modifier.matchParentSize().then(if (overlay != null) Modifier.layerBackdrop(overlay) else Modifier),
        baseColor, dark, progress,
    )
    CompositionLocalProvider(LocalMaterialBackdrop provides rememberMaterialBackdropProvider(source)) { content() }
}
