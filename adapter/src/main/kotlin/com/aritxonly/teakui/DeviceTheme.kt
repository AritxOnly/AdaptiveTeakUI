package com.aritxonly.teakui

import android.os.Build
import androidx.compose.runtime.staticCompositionLocalOf

fun deviceThemeMode(manufacturer: String = Build.MANUFACTURER): ThemeMode =
    when (manufacturer.trim().lowercase()) {
        "oppo", "oneplus", "realme" -> ThemeMode.Color
        else -> ThemeMode.Hyper
    }

val LocalTeakThemeMode = staticCompositionLocalOf { deviceThemeMode() }
