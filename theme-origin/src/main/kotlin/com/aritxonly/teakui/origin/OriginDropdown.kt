package com.aritxonly.teakui.origin

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.aritxonly.teakui.theme.OriginTextStyles
import com.kyant.shapes.RoundedRectangle
import top.yukonga.miuix.kmp.theme.MiuixTheme

private val PanelShape = RoundedRectangle(28.dp)

private class EndMenuPosition(val inset: Int) : PopupPositionProvider {
    override fun calculatePosition(anchorBounds: IntRect, windowSize: IntSize, layoutDirection: LayoutDirection,
        popupContentSize: IntSize): IntOffset {
        val x = if (layoutDirection == LayoutDirection.Ltr) anchorBounds.right - popupContentSize.width - inset
            else anchorBounds.left + inset
        val below = anchorBounds.center.y + inset
        val above = anchorBounds.center.y - inset - popupContentSize.height
        val maxY = (windowSize.height - popupContentSize.height).coerceAtLeast(0)
        val y = if (below > maxY && (above >= 0 || anchorBounds.center.y > windowSize.height / 2)) above else below
        return IntOffset(x.coerceIn(0, (windowSize.width - popupContentSize.width).coerceAtLeast(0)), y.coerceIn(0, maxY))
    }
}

@Composable
internal fun OriginDropdown(title: String, description: String, options: List<String>, selected: Int,
    onSelected: (Int) -> Unit, modifier: Modifier, accentColor: Color?, panelWidth: Dp,
    closedValue: String?, onOpen: (() -> Unit)?) {
    var expanded by remember { mutableStateOf(false) }
    var anchor by remember { mutableStateOf<LayoutCoordinates?>(null) }
    val ink = MiuixTheme.colorScheme.onBackgroundVariant
    Box(modifier.onGloballyPositioned { anchor = it }) {
        OriginRow(title, Modifier.clickable { expanded = true; onOpen?.invoke() }, summary = description) {
            val color = ink.copy(alpha = if (expanded) .35f else .8f)
            Text(closedValue ?: options.getOrNull(selected).orEmpty(), style = OriginTextStyles.summary,
                color = color, modifier = Modifier.widthIn(max = panelWidth), maxLines = 2)
            Canvas(Modifier.padding(start = 8.dp).size(10.dp, 16.dp)) {
                val w = size.width
                val h = size.height
                fun segment(x: Float, y: Float, x2: Float, y2: Float) =
                    drawLine(color, Offset(x*w, y*h), Offset(x2*w, y2*h), 1.6.dp.toPx(), StrokeCap.Round)
                segment(.15f,.35f,.5f,.12f)
                segment(.5f,.12f,.85f,.35f)
                segment(.15f,.65f,.5f,.88f)
                segment(.5f,.88f,.85f,.65f)
            }
        }
        if (expanded && options.isNotEmpty()) {
            val inset = with(LocalDensity.current) { 4.dp.roundToPx() }
            Popup(remember(inset) { EndMenuPosition(inset) }, onDismissRequest = { expanded = false },
                properties = PopupProperties(focusable = true)) {
                OriginOptionPanel(options, selected, accentColor ?: MiuixTheme.colorScheme.primary, panelWidth, anchor) {
                    expanded = false
                    onSelected(it)
                }
            }
        }
    }
}

@Composable
private fun OriginOptionPanel(options: List<String>, selected: Int, accent: Color, width: Dp,
    anchor: LayoutCoordinates?, onSelected: (Int) -> Unit) {
    val colors = MiuixTheme.colorScheme
    Column(Modifier.padding(12.dp).width(width).heightIn(max = 450.dp)
        .originShadow(PanelShape)
        .then(originGlass(neutral = true, shape = PanelShape, blurRadius = 14.dp, surfaceAlpha = .74f, popupAnchor = anchor))
        .clip(PanelShape).verticalScroll(rememberScrollState()).selectableGroup()) {
        options.forEachIndexed { index, label ->
            if (index > 0) HorizontalDivider(thickness = Dp.Hairline, color = colors.onBackground.copy(alpha = .16f))
            Row(Modifier.fillMaxWidth().selectable(selected == index, role = Role.RadioButton, onClick = { onSelected(index) })
                .heightIn(min = 54.dp).padding(horizontal = 18.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(label, Modifier.weight(1f), style = OriginTextStyles.body, color = if (index == selected) accent else colors.onBackground)
                if (index == selected) Canvas(Modifier.padding(start = 8.dp).size(14.dp)) {
                    val joint = Offset(size.width * .35f, size.height * .76f)
                    drawLine(accent, Offset(size.width * .08f, size.height * .5f), joint, 1.8.dp.toPx(), StrokeCap.Round)
                    drawLine(accent, joint, Offset(size.width * .92f, size.height * .19f), 1.8.dp.toPx(), StrokeCap.Round)
                }
            }
        }
    }
}
