package com.aritxonly.teakui.origin

import com.aritxonly.teakui.theme.OriginTextStyles

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun OriginSwitch(checked: Boolean, change: ((Boolean) -> Unit)?, modifier: Modifier = Modifier) {
    val fraction by animateFloatAsState(if (checked) 1f else 0f, spring(stiffness = 650f), label = "Origin switch")
    val colors = MiuixTheme.colorScheme
    val edge = androidx.compose.ui.graphics.lerp(Color(0xffbcbcc0), colors.primary, fraction)
    val gesture = if (change == null) Modifier else Modifier.toggleable(checked, role = Role.Switch, onValueChange = change)
    Box(modifier.then(gesture).sizeIn(minWidth = 48.dp, minHeight = if (change == null) 24.dp else 48.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.size(46.dp, 23.dp), contentAlignment = Alignment.CenterStart) {
            Spacer(Modifier.fillMaxWidth().height(21.dp).background(colors.primary.copy(alpha = .20f * fraction), OriginCapsule)
                .border(2.dp, edge.copy(alpha = .28f * (1f - fraction)), OriginCapsule))
            Spacer(Modifier.offset(x = 23.dp * fraction).size(23.dp).background(colors.surfaceContainer, CircleShape)
                .border(3.dp, edge, CircleShape))
        }
    }
}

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
        Canvas(Modifier.padding(start = 8.dp).size(9.dp, 16.dp)) {
            val path = androidx.compose.ui.graphics.Path().apply {
                moveTo(size.width * .18f, size.height * .14f)
                lineTo(size.width * .82f, size.height / 2f)
                lineTo(size.width * .18f, size.height * .86f)
            }
            drawPath(path, ink.copy(alpha = .62f), style = androidx.compose.ui.graphics.drawscope.Stroke(1.8.dp.toPx()))
        }
    }
}
