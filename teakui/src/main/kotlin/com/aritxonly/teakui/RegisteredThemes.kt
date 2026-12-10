@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.aritxonly.teakui.adapter.ThemeAdapter
import com.aritxonly.teakui.color.ColorAdapter
import com.aritxonly.teakui.hyper.HyperAdapter
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.COUIThemeColor
import io.github.suqi8.coui.kmp.theme.darkColorScheme
import io.github.suqi8.coui.kmp.theme.lightColorScheme
import java.util.Collections

/** 注册项同时提供控件实现和宿主；可用主题名单从同一张表读取。 */
internal class RegisteredTheme(
    val adapter: ThemeAdapter,
    val provide: @Composable (dark: Boolean, accent: Color, blurEnabled: Boolean, content: @Composable () -> Unit) -> Unit,
)

private val themes = mapOf(
    ThemeMode.Origin to RegisteredTheme(com.aritxonly.teakui.origin.OriginAdapter) { _, _, _, content -> content() },
    ThemeMode.Hyper to RegisteredTheme(HyperAdapter) { _, _, _, content -> content() },
    ThemeMode.Color to RegisteredTheme(ColorAdapter) { dark, accent, blurEnabled, content ->
        val scheme = remember(dark, accent) {
            val palette = COUIThemeColor.fromColor(accent)
            if (dark) darkColorScheme(palette) else lightColorScheme(palette)
        }
        CompositionLocalProvider(LocalCOUIMaterialEffectEnabled provides blurEnabled) {
            COUITheme(colors = scheme, textStyles = adaptiveColorTextStyles()) { TeakOverlayHost(content = content) }
        }
    },
)

internal val registeredModes: Set<ThemeMode> = Collections.unmodifiableSet(themes.keys)

internal fun registeredTheme(mode: ThemeMode): RegisteredTheme = themes[mode] ?: error("Unsupported theme: $mode")
