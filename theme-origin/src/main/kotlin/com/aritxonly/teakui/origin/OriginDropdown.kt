package com.aritxonly.teakui.origin

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.*
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInWindow
import top.yukonga.miuix.kmp.glass.*
import top.yukonga.miuix.kmp.utils.MiuixPopupUtils.Companion.PopupLayout
import com.aritxonly.teakui.theme.OriginTextStyles
import com.kyant.shapes.RoundedRectangle
import top.yukonga.miuix.kmp.theme.MiuixTheme

private val PanelShape = RoundedRectangle(28.dp)

@Composable
internal fun OriginDropdown(title: String, description: String, options: List<String>, selected: Int,
    onSelected: (Int) -> Unit, modifier: Modifier, accentColor: Color?, panelWidth: Dp,
    closedValue: String?, onOpen: (() -> Unit)?, enabled: Boolean = true, showValue: Boolean = true) {
    var expanded by remember { mutableStateOf(false) }
    val mounted = remember { mutableStateOf(false) }
    val anchor = rememberGlassPopupAnchor()
    var bounds by remember { mutableStateOf(Rect.Zero) }
    val ink = MiuixTheme.colorScheme.onBackgroundVariant
    Box(modifier) {
        OriginRow(title, Modifier.alpha(if (enabled) 1f else .38f).clickable(enabled = enabled && options.isNotEmpty()) { mounted.value = true; expanded = true; onOpen?.invoke() }, summary = description) {
            Row(Modifier.glassPopupAnchorValue(anchor).onGloballyPositioned { bounds = it.boundsInWindow() },
                verticalAlignment = Alignment.CenterVertically) {
                val color = ink.copy(alpha = .8f)
                if (showValue) Text(closedValue ?: options.getOrNull(selected).orEmpty(), style = OriginTextStyles.summary,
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
        }
        if (mounted.value) {
            val material = originGlass(neutral = true, shape = PanelShape, blurRadius = 14.dp, panel = true)
            PopupLayout(visible = mounted, enableWindowDim = false, enableBackHandler = false,
                renderInRootScaffold = false, enterTransition = EnterTransition.None, exitTransition = ExitTransition.None) {
                Box(Modifier.fillMaxSize()) {
                    GlassDropdownPopup(show = expanded, onDismissRequest = { expanded = false },
                        anchor = anchor, anchorBounds = bounds, backdrop = null, cornerRadius = 28.dp,
                        visuals = GlassPopupDefaults.visuals(containerColor = Color.Transparent, stroke = null),
                        sizing = GlassPopupSizing(minWidth = panelWidth, maxWidth = panelWidth, maxHeight = 450.dp),
                        contentPadding = PaddingValues(0.dp)) {
                        // MIUIX 在退场弹簧结束后移除内容，此时释放宿主即可保留完整退场。
                        DisposableEffect(Unit) { onDispose { if (!expanded) mounted.value = false } }
                        OriginOptionPanel(options, selected, accentColor ?: MiuixTheme.colorScheme.primary, material) {
                            if (expanded) { expanded = false; onSelected(it) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OriginOptionPanel(options: List<String>, selected: Int, accent: Color, material: Modifier,
    onSelected: (Int) -> Unit) {
    val colors = MiuixTheme.colorScheme
    Column(Modifier.fillMaxWidth().then(material).selectableGroup()) {
        options.forEachIndexed { index, label ->
            if (index > 0) HorizontalDivider(thickness = Dp.Hairline, color = colors.onBackground.copy(alpha = .16f))
            OriginMenuRow(label, index == selected, if (index == selected) accent else colors.onBackground,
                Modifier.selectable(selected == index, role = Role.RadioButton, onClick = { onSelected(index) }))
        }
    }
}

@Composable
internal fun OriginMenuAction(text: String, onClick: () -> Unit, enabled: Boolean, selected: Boolean, contentColor: Color?) {
    val colors = MiuixTheme.colorScheme
    val ink = contentColor?.takeUnless { it == Color.Unspecified } ?: if (selected) colors.primary else colors.onBackground
    Column {
        OriginMenuRow(text, selected, ink, Modifier.alpha(if (enabled) 1f else .38f)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick))
        HorizontalDivider(thickness = Dp.Hairline, color = colors.onBackground.copy(alpha = .16f))
    }
}

@Composable
private fun OriginMenuRow(label: String, selected: Boolean, ink: Color, modifier: Modifier) {
    Row(modifier.fillMaxWidth().heightIn(min = 54.dp).padding(horizontal = 18.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = OriginTextStyles.body, color = ink)
        if (selected) Canvas(Modifier.padding(start = 8.dp).size(14.dp)) {
            val joint = Offset(size.width * .35f, size.height * .76f)
            drawLine(ink, Offset(size.width * .08f, size.height * .5f), joint, 1.8.dp.toPx(), StrokeCap.Round)
            drawLine(ink, joint, Offset(size.width * .92f, size.height * .19f), 1.8.dp.toPx(), StrokeCap.Round)
        }
    }
}
