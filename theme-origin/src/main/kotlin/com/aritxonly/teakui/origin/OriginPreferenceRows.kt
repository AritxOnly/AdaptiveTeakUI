package com.aritxonly.teakui.origin

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.*
import androidx.compose.ui.unit.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

private val LabelInset = VerticalAlignmentLine(::minOf)

/** 图标属于应用插槽，向分组报告标签的位置，让分隔线从正文起笔。 */
internal fun Modifier.originLabelInset(hasIcon: Boolean) = layout { measurable, constraints ->
    val row = measurable.measure(constraints)
    val inset = (if (hasIcon) 56.dp else 16.dp).roundToPx()
    layout(row.width, row.height, mapOf(LabelInset to inset)) { row.placeRelative(0, 0) }
}

@Composable
internal fun OriginPreferenceRows(rows: List<Pair<Any, @Composable () -> Unit>>) {
    rows.forEachIndexed { index, (id, row) ->
        key(id) {
            Layout(content = {
                Box { row() }
                if (index > 0) HorizontalDivider(thickness = Dp.Hairline, color = MiuixTheme.colorScheme.dividerLine)
            }) { children, constraints ->
                val body = children.first().measure(constraints)
                val inset = body[LabelInset].takeUnless { it == AlignmentLine.Unspecified } ?: 16.dp.roundToPx()
                val line = children.getOrNull(1)?.measure(Constraints.fixedWidth((body.width - inset).coerceAtLeast(0)))
                layout(body.width, body.height) {
                    body.placeRelative(0, 0)
                    line?.placeRelative(inset, 0)
                }
            }
        }
    }
}
