@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import android.os.Build
import androidx.compose.runtime.*
import com.aritxonly.teakui.adapter.*
import com.aritxonly.teakui.color.ColorAdapter
import com.aritxonly.teakui.hyper.HyperAdapter

val supportedModes: Set<ThemeMode> = setOf(ThemeMode.Hyper, ThemeMode.Color)

fun deviceThemeMode(manufacturer: String = Build.MANUFACTURER): ThemeMode =
    when (manufacturer.trim().lowercase()) {
        "oppo", "oneplus", "realme" -> ThemeMode.Color
        else -> ThemeMode.Hyper
    }

@Composable
fun TeakUITheme(mode: ThemeMode = deviceThemeMode(), content: @Composable () -> Unit) {
    TeakUITheme(mode, androidx.compose.foundation.isSystemInDarkTheme(), content)
}

@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean, content: @Composable () -> Unit) {
    val adapter = when (mode) {
        ThemeMode.Hyper -> HyperAdapter
        ThemeMode.Color -> ColorAdapter
        else -> error("Unsupported theme: $mode")
    }
    CompositionLocalProvider(LocalThemeAdapter provides adapter) { adapter.Theme(dark, content) }
}

