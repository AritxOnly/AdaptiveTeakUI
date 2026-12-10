package com.aritxonly.teakui.origin

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.triStateToggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun OriginCheckbox(state: ToggleableState, click: (() -> Unit)?, modifier: Modifier = Modifier,
    enabled: Boolean = true, uncheckedBackground: Color? = null) {
    val colors = MiuixTheme.colorScheme
    val outline = colors.onBackground.copy(alpha = .16f)
    val target = if (click == null) Modifier else Modifier
        .triStateToggleable(state, enabled, Role.Checkbox, onClick = click).sizeIn(minWidth = 48.dp, minHeight = 48.dp)
    Box(modifier.then(target).alpha(if (enabled) 1f else .38f), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(18.dp)) {
            val radius = CornerRadius(2.dp.toPx())
            if (state == ToggleableState.Off) {
                uncheckedBackground?.let { drawRoundRect(it, cornerRadius = radius) }
                val stroke = 1.8.dp.toPx()
                drawRoundRect(outline, Offset(stroke / 2, stroke / 2), Size(size.width - stroke, size.height - stroke),
                    radius, style = Stroke(stroke))
            } else {
                drawRoundRect(colors.primary, cornerRadius = radius)
                val mark = Path().apply {
                    if (state == ToggleableState.On) {
                        moveTo(size.width * .25f, size.height * .5f)
                        lineTo(size.width * .43f, size.height * .68f)
                        lineTo(size.width * .75f, size.height * .34f)
                    } else {
                        moveTo(size.width * .25f, center.y)
                        lineTo(size.width * .75f, center.y)
                    }
                }
                drawPath(mark, Color.White, style = Stroke(1.8.dp.toPx()))
            }
        }
    }
}

@Composable
internal fun OriginRadioMark(selected: Boolean) {
    val colors = MiuixTheme.colorScheme
    Spacer(Modifier.size(18.dp).border(if (selected) 4.dp else 1.8.dp,
        if (selected) colors.primary else colors.onBackground.copy(alpha = .16f), CircleShape))
}
