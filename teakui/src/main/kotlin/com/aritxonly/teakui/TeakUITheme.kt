@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import com.aritxonly.teakui.theme.TeakContentTheme
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.COUIThemeColor
import io.github.suqi8.coui.kmp.theme.darkColorScheme
import io.github.suqi8.coui.kmp.theme.lightColorScheme
import top.yukonga.miuix.kmp.theme.Colors
import androidx.compose.runtime.*
import com.aritxonly.teakui.adapter.*
import com.aritxonly.teakui.color.ColorAdapter
import com.aritxonly.teakui.hyper.HyperAdapter

val supportedModes: Set<ThemeMode> = setOf(ThemeMode.Hyper, ThemeMode.Color)

@Composable
fun TeakUITheme(mode: ThemeMode = deviceThemeMode(), content: @Composable () -> Unit) {
    TeakUITheme(mode, androidx.compose.foundation.isSystemInDarkTheme(), content)
}

@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean, content: @Composable () -> Unit) {
    val light = remember { hyperLightColors() }
    val night = remember { hyperDarkColors() }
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
) {
    // 切换主题会更换弹层宿主，将页面组合移到新宿主以保留导航、滚动位置和页面状态。
    val retainPage = remember { movableContentOf<@Composable () -> Unit> { page -> page() } }
    val host: @Composable () -> Unit = {
        retainPage {
            TeakContentTheme(dark, lightColors, darkColors, materialColors, blurEnabled,
                refractionEnabled, fontScale, hapticsEnabled, predictiveBackEnabled, content)
        }
    }
    when (mode) {
        ThemeMode.Hyper -> CompositionLocalProvider(
            LocalTeakThemeMode provides mode, LocalThemeAdapter provides HyperAdapter, content = host,
        )
        ThemeMode.Color -> {
            val primary = if (dark) darkColors.primary else lightColors.primary
            val scheme = remember(dark, primary) {
                val accent = COUIThemeColor.fromColor(primary)
                if (dark) darkColorScheme(accent) else lightColorScheme(accent)
            }
            CompositionLocalProvider(
                LocalTeakThemeMode provides mode, LocalThemeAdapter provides ColorAdapter,
                LocalCOUIMaterialEffectEnabled provides blurEnabled,
            ) {
                COUITheme(colors = scheme, textStyles = adaptiveColorTextStyles()) { TeakOverlayHost(content = host) }
            }
        }
        else -> error("Unsupported theme: $mode")
    }
}
