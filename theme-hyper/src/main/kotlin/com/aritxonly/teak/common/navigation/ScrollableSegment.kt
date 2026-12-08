@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)
package com.aritxonly.teak.common.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import com.aritxonly.teak.common.chrome.TeakMotion
import com.aritxonly.teak.common.material.*
import com.aritxonly.teak.common.theme.TeakUiStyle
import com.aritxonly.teakui.adapter.segment.*
import com.kyant.shapes.Capsule
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal fun normalizedTabLimit(value: Int): Int = value.coerceAtLeast(1).let {
    if (it % 2 == 0) it - 1 else it
}

@Composable
internal fun ScrollableSegment(
    options: List<String>, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier,
    itemWidth: Dp, materialAlpha: Float, position: State<Float>?, maxVisibleItems: Int,
) {
    val classic = TeakUiStyle.isClassic
    val colors = MiuixTheme.colorScheme
    val style = ChannelSegmentStyle(
        if (classic) colors.primary else Color.White, colors.onBackgroundVariant,
        Modifier.background(colors.primary.copy(alpha = if (classic) 1f else .92f), Capsule()),
        motionEnabled = TeakMotion.enabled, underline = classic,
    )
    val content: @Composable () -> Unit = {
        Box(Modifier.padding(if (classic) 0.dp else 4.dp)) {
            ChannelSegmentContent(options, selected, onSelect, itemWidth, position, maxVisibleItems, style)
        }
    }
    if (classic) {
        Box(modifier.height(40.dp).clipToBounds()) { content() }
    } else {
        TeakGlassSurface(
            modifier = modifier.height(40.dp), shape = Capsule(), materialAlpha = materialAlpha,
            flatBackgroundAlpha = TeakGlassDefaults.flatBackgroundAlpha(),
            recipe = TeakGlassRecipes.floatingNavigation(LocalTeakMaterialSpec.current.fineTuning),
            backdrop = LocalTeakBackdrop.current,
        ) { content() }
    }
}
