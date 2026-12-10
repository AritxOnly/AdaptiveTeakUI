package com.aritxonly.teakui.origin

import com.aritxonly.teakui.icons.AdaptiveTeakUIIcons
import com.aritxonly.teakui.icons.AppGlyph
import com.aritxonly.teakui.theme.OriginTextStyles

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun OriginButton(button: PresetButton, modifier: Modifier, enabled: Boolean = true) {
    com.aritxonly.teakui.modal.OriginButtonSurface(button.onClick, modifier, enabled,
        primary = button.role == PresetButtonRole.PRIMARY,
        destructive = button.role in setOf(PresetButtonRole.ERROR, PresetButtonRole.WARNING), colors = button.color) {
        Text(button.name)
    }
}

@Composable
internal fun OriginRow(title: String, modifier: Modifier = Modifier, summary: String? = null,
    leading: (@Composable () -> Unit)? = null, ink: Color? = null, end: @Composable () -> Unit = {}) {
    val colors = MiuixTheme.colorScheme
    Row(modifier.originLabelInset(leading != null).fillMaxWidth().heightIn(min = if (summary.isNullOrBlank()) 54.dp else 66.dp)
        .padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        if (leading != null) {
            Box(Modifier.size(28.dp), contentAlignment = Alignment.Center) { leading() }
            Spacer(Modifier.width(12.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, style = OriginTextStyles.body, color = ink ?: colors.onBackground)
            if (!summary.isNullOrBlank()) Text(summary, style = OriginTextStyles.summary, color = colors.onBackgroundVariant)
        }
        Spacer(Modifier.width(8.dp))
        end()
    }
}

@Composable
internal fun OriginTrailing(value: String = "", arrow: Boolean = true) {
    val ink = MiuixTheme.colorScheme.onBackgroundVariant
    if (value.isNotEmpty()) Text(value, style = OriginTextStyles.summary, color = ink)
    if (arrow) {
        AppGlyph(AdaptiveTeakUIIcons.current.ChevronForward, ink.copy(alpha = .62f),
            Modifier.padding(start = 8.dp), size = 16.dp)
    }
}
