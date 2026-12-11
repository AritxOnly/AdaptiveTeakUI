package com.aritxonly.teakui.color

import androidx.compose.ui.graphics.vector.ImageVector
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.Back
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.Constraints
import com.aritxonly.teakui.*
import com.aritxonly.teakui.adapter.*
import com.aritxonly.teakui.chrome.TeakScrollContainer
import io.github.suqi8.coui.kmp.basic.*
import io.github.suqi8.coui.kmp.preference.*
import io.github.suqi8.coui.kmp.theme.*

@ThemeImplementation
object ColorAdapter : ThemeAdapter, TopBarRenderer by ColorTopBars, com.aritxonly.teakui.TeakFormControls by ColorForm, MaterialRenderer by ColorMaterial, ControlRenderer by ColorControls, OverlayRenderer by ColorControls {
    override fun backIcon(fallback: ImageVector): ImageVector = COUIIcons.Back

    override val actionMenuCornerRadius get() = 28.dp
    @Composable override fun actionMenuSurface(shape: androidx.compose.ui.graphics.Shape, useMaterial: Boolean) =
        if (useMaterial) Modifier.colorChromePopupSurface(shape) else Modifier.background(COUITheme.colorScheme.bar, shape)

    @Composable override fun Segment(labels: List<String>, selected: Int, select: (Int) -> Unit,
        modifier: Modifier, material: Boolean, position: androidx.compose.runtime.State<Float>?, overflowSlots: Int?) {
        ColorSegment(labels, selected, select, modifier, material, position, overflowSlots)
    }

    override val colors: com.aritxonly.teakui.TeakColors @Composable get() = COUITheme.colorScheme.let {
        com.aritxonly.teakui.TeakColors(it.primary, it.backgroundWithCard, it.labelPrimary, it.labelSecondary)
    }
    override val body: androidx.compose.ui.text.TextStyle @Composable get() = COUITheme.textStyles.bodyXL

    @Composable override fun CustomPage(title: String, scroll: TeakPageScroll?, back: (() -> Unit)?, content: @Composable (PaddingValues) -> Unit,
        background: @Composable () -> Unit) {
        CouiPageScaffold(title = title, background = background, onBack = back, wide = isWideWindow()) { scope ->
            val layout = if (scroll == null) Modifier.fillMaxSize() else Modifier.fillMaxSize().couiPageScroll(scope)
            TeakScrollContainer(scroll.scrollableState(), layout) { content(scope.contentPadding) }
        }
    }

    @Composable override fun Page(title: String, back: (() -> Unit)?, dock: @Composable () -> Unit, overlays: @Composable () -> Unit, action: com.aritxonly.teakui.TeakBarAction?, segments: TeakHeaderSegments?, listState: androidx.compose.foundation.lazy.LazyListState?, content: LazyListScope.() -> Unit,
        background: @Composable () -> Unit, edgeToEdgeContent: Boolean) {
        if (segments != null) {
            SegmentedPage(title, segments, dock, overlays, listState, background, edgeToEdgeContent, content)
            return
        }
        CouiPage(title = title, background = background, topBarStyle = if (title.isEmpty()) CouiTopBarStyle.Small else CouiTopBarStyle.Large, onBack = back, listState = listState ?: androidx.compose.foundation.lazy.rememberLazyListState(), wide = isWideWindow(), bottomBar = dock, overlays = overlays,
            edgeToEdgeContent = edgeToEdgeContent,
            actions = { if (action != null) ColorToolbarButton(onClick = action.onClick) { Icon(action.icon, action.label) } },
            content = content)
    }

    @Composable override fun Group(title: String, rows: List<@Composable () -> Unit>) {
        val groupInset = (16.dp - LocalCouiPageHorizontalInset.current).coerceAtLeast(0.dp)
        Column(Modifier.fillMaxWidth().padding(horizontal = groupInset, vertical = 6.dp)) {
            PreferenceCategory(title)
            ColorForm.Card(Modifier) { CardListGroup { rows.forEach { row -> item { row() } } } }
        }
    }

    @Composable override fun Switch(title: String, description: String?, checked: Boolean, change: (Boolean) -> Unit) =
        SwitchPreference(title = title, summary = description, checked = checked, onCheckedChange = change)
    @Composable override fun Picker(title: String, labels: List<String>, index: Int, change: (Int) -> Unit) =
        OverlayDropdownPreference(items = labels, selectedIndex = index, title = title, onSelectedIndexChange = change)
    @Composable override fun Action(title: String, value: String, click: () -> Unit) {
        io.github.suqi8.coui.kmp.basic.BasicComponent(title = title, onClick = click, endActions = { io.github.suqi8.coui.kmp.basic.Text(value) })
    }

    @Composable override fun Row(title: String, value: String, click: (() -> Unit)?, leading: (@Composable () -> Unit)?) {
        if (click == null) BasicComponent(title = title, endActions = { Text(value, style = COUITheme.textStyles.bodyS) })
        else ArrowPreference(title = title, startAction = leading, endActions = { Text(value, style = COUITheme.textStyles.bodyXS) }, onClick = click)
    }
    @Composable override fun Input(title: String, value: String, change: (String) -> Unit) =
        if (com.aritxonly.teakui.LocalTeakFieldInSection.current) com.aritxonly.teakui.TeakPlainTextField(value, change, title)
        else TextField(value = value, onValueChange = change, label = title, modifier = Modifier.fillMaxWidth())

    @Composable override fun AdaptiveDock(items: List<com.aritxonly.teakui.AdaptiveDockItem>, selected: String,
        select: (String) -> Unit, modifier: Modifier, selectedColor: androidx.compose.ui.graphics.Color,
        action: (@Composable () -> Unit)?) {
        val defaults = FloatingNavigationBarDefaults
        val capsuleWidth = defaults.HorizontalPadding * 2 + defaults.ItemMaxWidth * items.size +
            defaults.ItemSpacing * (items.size - 1).coerceAtLeast(0)
        Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically) {
            ColorDockTrack(Modifier.weight(1f, fill = false)) { shadowRadius ->
                    FloatingNavigationBar(modifier = Modifier.width(capsuleWidth),
                        horizontalOutSidePadding = 0.dp, defaultWindowInsetsPadding = false, shadowElevation = shadowRadius) {
                        items.forEach { tab ->
                            FloatingNavigationBarItem(selected == tab.key, { select(tab.key) },
                                if (selected == tab.key) tab.selectedIcon else tab.icon, tab.label,
                                enabled = tab.enabled, badge = tab.badge?.let { if (it == "99+") 100 else it.toIntOrNull() ?: 0 },
                                colors = defaults.itemColors(selectedColor = if (selectedColor == androidx.compose.ui.graphics.Color.Unspecified) COUITheme.colorScheme.primary else selectedColor))
                        }
                    }
            }
            if (action != null) action()
        }
    }

    @Composable override fun Rail(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?) {
        NavigationRail(header = if (action == null) null else { { ColorDockAccessory(action) } }) {
            tabs.forEach { tab -> NavigationRailItem(selected == tab.key, { select(tab.key) }, tab.icon, tab.label) }
        }
    }

    @Composable override fun Dock(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?) {
        val defaults = FloatingNavigationBarDefaults
        val width = defaults.HorizontalPadding * 2 + defaults.ItemMaxWidth * tabs.size +
            defaults.ItemSpacing * (tabs.size - 1).coerceAtLeast(0) +
            if (action == null) 0.dp else defaults.ExpansionSlotSize + defaults.ExpansionSpacing
        Box(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center) {
            ColorDockTrack { shadowRadius ->
                FloatingNavigationBar(modifier = Modifier.width(width), horizontalOutSidePadding = 0.dp,
                    defaultWindowInsetsPadding = false, shadowElevation = shadowRadius,
                    expansion = action?.let { { ColorDockAccessory(it, shadowRadius) } }) {
                    tabs.forEach { tab -> FloatingNavigationBarItem(selected == tab.key, { select(tab.key) }, tab.icon, tab.label) }
                }
            }
        }
    }

}

/** COUI 原生胶囊高 56dp，连同外边距等比缩放，并向布局报告轨道的可见高度。 */
@Composable
private fun ColorDockTrack(modifier: Modifier = Modifier, content: @Composable (shadowRadius: Dp) -> Unit) {
    val targetHeight = LocalAdaptiveDockHeight.current
    val scale = dockCapsuleScale(targetHeight.value, FloatingNavigationBarDefaults.Height.value)
    val density = LocalDensity.current
    val scaledDensity = Density(density.density * scale, density.fontScale)
    Box(modifier.layout { measurable, constraints ->
        val child = measurable.measure(constraints.copy(minHeight = 0, maxHeight = Constraints.Infinity))
        val height = constraints.constrainHeight(targetHeight.roundToPx())
        layout(child.width, height) { child.placeRelative(0, dockChildOffset(height, child.height)) }
    }) {
        CompositionLocalProvider(LocalDensity provides scaledDensity) {
            // 原生胶囊跟随槽位缩放，投影仍与相邻控件共用窗口密度。
            content(colorFloatingShadowRadius / scale)
        }
    }
}

private fun TeakPageScroll?.scrollableState(): ScrollableState? = when (this) {
    is TeakPageScroll.Column -> state
    is TeakPageScroll.List -> state
    is TeakPageScroll.Grid -> state
    null -> null
}
