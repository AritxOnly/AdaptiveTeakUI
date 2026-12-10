package com.aritxonly.teakui.navigation

import androidx.compose.runtime.Composable
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.adapter.segment.SegmentSelection
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun originSegmentSelection(fallback: SegmentSelection): SegmentSelection {
    if (LocalTeakThemeMode.current != ThemeMode.Origin) return fallback
    val colors = MiuixTheme.colorScheme
    return SegmentSelection(colors.primary.copy(alpha = 1f), colors.onPrimary)
}
