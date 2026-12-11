@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.ColorScheme
import com.aritxonly.teakui.theme.TeakContentTheme
import top.yukonga.miuix.kmp.theme.Colors
import androidx.compose.runtime.*
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

val supportedModes: Set<ThemeMode> get() = registeredModes

private val LocalHasTeakTheme = staticCompositionLocalOf { false }

/** 在根节点建立设备主题，在已有主题中只覆盖当前子树的容器圆角。 */
@Composable
fun TeakTheme(cornerRadius: Dp = LocalTeakCornerRadius.current, content: @Composable () -> Unit) {
    if (LocalHasTeakTheme.current) {
        ProvideContainerRadius(cornerRadius, content)
    } else {
        ProvideContainerRadius(cornerRadius) { TeakUITheme(content = content) }
    }
}

@Composable
private fun ProvideContainerRadius(cornerRadius: Dp, content: @Composable () -> Unit) {
    require(cornerRadius == Dp.Unspecified || (cornerRadius.value.isFinite() && cornerRadius >= 0.dp)) {
        "cornerRadius must be finite and non-negative"
    }
    CompositionLocalProvider(LocalTeakCornerRadius provides cornerRadius, content = content)
}

@Composable
fun TeakUITheme(mode: ThemeMode = deviceThemeMode(), content: @Composable () -> Unit) {
    TeakUITheme(mode, androidx.compose.foundation.isSystemInDarkTheme(), content)
}

@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean, content: @Composable () -> Unit) {
    val defaultAccent = if (mode == ThemeMode.Origin) Color(if (dark) 0xFF68A4FF else 0xFF1476FF) else Color.Unspecified
    TeakUITheme(mode, dark, defaultAccent, content)
}

@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean = isSystemInDarkTheme(), accentColor: Color, content: @Composable () -> Unit) {
    val light = remember(accentColor) { hyperLightColors().let { if (accentColor == Color.Unspecified) it else it.copy(primary = accentColor) } }
    val night = remember(accentColor) { hyperDarkColors().let { if (accentColor == Color.Unspecified) it else it.copy(primary = accentColor) } }
    val material = remember(dark, light, night) { appMaterialColors(dark, if (dark) night else light) }
    TeakUITheme(dark = dark, mode = mode, lightColors = light, darkColors = night,
        materialColors = material, content = content)
}

@Composable
fun TeakUITheme(
    dark: Boolean = isSystemInDarkTheme(),
    lightColors: Colors,
    darkColors: Colors,
    materialColors: ColorScheme,
    blurEnabled: Boolean = true,
    refractionEnabled: Boolean = true,
    fontScale: Float = 1f,
    hapticsEnabled: Boolean = true,
    predictiveBackEnabled: Boolean = false,
    mode: ThemeMode = LocalTeakThemeMode.current,
    content: @Composable () -> Unit,
) = TeakUITheme(dark, lightColors, darkColors, materialColors, blurEnabled, refractionEnabled, fontScale,
    hapticsEnabled, predictiveBackEnabled, mode, LocalTeakCornerRadius.current, content)

@Composable
fun TeakUITheme(
    dark: Boolean = isSystemInDarkTheme(),
    lightColors: Colors,
    darkColors: Colors,
    materialColors: ColorScheme,
    blurEnabled: Boolean = true,
    refractionEnabled: Boolean = true,
    fontScale: Float = 1f,
    hapticsEnabled: Boolean = true,
    predictiveBackEnabled: Boolean = false,
    mode: ThemeMode = LocalTeakThemeMode.current,
    cornerRadius: Dp,
    content: @Composable () -> Unit,
) {
    // 切换主题会更换弹层宿主，将页面组合移到新宿主以保留导航、滚动位置和页面状态。
    val retainPage = remember { movableContentOf<@Composable () -> Unit> { page -> page() } }
    val light = remember(mode, lightColors) {
        if (mode == ThemeMode.Origin) originColors(lightColors, false) else lightColors
    }
    val night = remember(mode, darkColors) {
        if (mode == ThemeMode.Origin) originColors(darkColors, true) else darkColors
    }
    val material = if (mode == ThemeMode.Origin) {
        val palette = if (dark) night else light
        val neutral = appMaterialColors(dark, palette)
        val themed = materialColors.copy(
            background = neutral.background,
            surface = neutral.surface,
            surfaceContainer = neutral.surfaceContainer,
            primary = palette.primary,
        )
        if (!dark) themed else themed.copy(
            onBackground = neutral.onBackground,
            onSurface = neutral.onSurface,
            surfaceVariant = neutral.surfaceVariant,
            onSurfaceVariant = neutral.onSurfaceVariant,
            surfaceDim = palette.background,
            surfaceBright = palette.surfaceContainerHighest,
            surfaceContainerLowest = palette.background,
            surfaceContainerLow = palette.surfaceVariant,
            surfaceContainerHigh = palette.surfaceContainerHigh,
            surfaceContainerHighest = palette.surfaceContainerHighest,
            outline = palette.outline,
            outlineVariant = palette.dividerLine,
        )
    } else materialColors
    val host: @Composable () -> Unit = {
        retainPage {
            TeakContentTheme(dark, light, night, material, blurEnabled,
                refractionEnabled, fontScale, hapticsEnabled, predictiveBackEnabled, content)
        }
    }
    val theme = registeredTheme(mode)
    ProvideContainerRadius(cornerRadius) {
        CompositionLocalProvider(
            LocalHasTeakTheme provides true,
            LocalTeakThemeMode provides mode,
            LocalThemeAdapter provides theme.adapter,
        ) {
            theme.provide(dark, (if (dark) darkColors else lightColors).primary, blurEnabled, host)
        }
    }
}
