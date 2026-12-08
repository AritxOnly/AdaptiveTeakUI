package com.aritxonly.teakui.color

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import com.aritxonly.teakui.adapter.*
import io.github.suqi8.coui.kmp.basic.*
import io.github.suqi8.coui.kmp.preference.*
import io.github.suqi8.coui.kmp.theme.*

@ThemeImplementation
object ColorAdapter : ThemeAdapter, com.aritxonly.teakui.TeakFormControls by ColorForm, MaterialRenderer by ColorMaterial, ControlRenderer by ColorControls, OverlayRenderer by ColorControls {
    @Composable override fun Segment(labels: List<String>, selected: Int, select: (Int) -> Unit,
        modifier: Modifier, material: Boolean, position: androidx.compose.runtime.State<Float>?, overflowSlots: Int?) {
        ColorSegment(labels, selected, select, modifier, material, position, overflowSlots)
    }

    override val colors: com.aritxonly.teakui.TeakColors @Composable get() = COUITheme.colorScheme.let {
        com.aritxonly.teakui.TeakColors(it.primary, it.backgroundWithCard, it.labelPrimary, it.labelSecondary)
    }
    override val body: androidx.compose.ui.text.TextStyle @Composable get() = COUITheme.textStyles.bodyM

    @Composable override fun Theme(dark: Boolean, content: @Composable () -> Unit) {
        val accent = remember { COUIThemeColor.fromColor(TeakPalette.HyperBlue) }
        COUITheme(colors = if (dark) darkColorScheme(accent) else lightColorScheme(accent), content = content)
    }

    @Composable override fun CustomPage(title: String, scroll: TeakPageScroll?, back: (() -> Unit)?, content: @Composable (PaddingValues) -> Unit,
        background: @Composable () -> Unit) {
        CouiPageScaffold(title = title, background = background, onBack = back, wide = isWideWindow()) { scope ->
            Box(if (scroll == null) Modifier.fillMaxSize() else Modifier.fillMaxSize().couiPageScroll(scope)) { content(scope.contentPadding) }
        }
    }

    @Composable override fun Page(title: String, back: (() -> Unit)?, dock: @Composable () -> Unit, overlays: @Composable () -> Unit, action: com.aritxonly.teakui.TeakBarAction?, segments: TeakHeaderSegments?, listState: androidx.compose.foundation.lazy.LazyListState?, content: LazyListScope.() -> Unit,
        background: @Composable () -> Unit, edgeToEdgeContent: Boolean) {
        if (segments != null) {
            SegmentedPage(title, segments, dock, overlays, listState, background, content)
            return
        }
        CouiPage(title = title, background = background, topBarStyle = if (title.isEmpty()) CouiTopBarStyle.Small else CouiTopBarStyle.Large, onBack = back, listState = listState ?: androidx.compose.foundation.lazy.rememberLazyListState(), wide = isWideWindow(), bottomBar = dock, overlays = overlays,
            actions = { if (action != null) IconButton(onClick = action.onClick) { Icon(action.icon, action.label) } },
            content = content)
    }

    @Composable override fun Group(title: String, rows: List<@Composable () -> Unit>) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)) {
            PreferenceCategory(title)
            Card { CardListGroup { rows.forEach { row -> item { row() } } } }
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
        if (click == null) BasicComponent(title = title, endActions = { Text(value) })
        else ArrowPreference(title = title, startAction = leading, endActions = { Text(value) }, onClick = click)
    }
    @Composable override fun Input(title: String, value: String, change: (String) -> Unit) =
        TextField(value = value, onValueChange = change, label = title, modifier = Modifier.fillMaxWidth())

    @Composable override fun Rail(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?) {
        NavigationRail(header = if (action == null) null else { { DetachedAction(action) } }) {
            tabs.forEach { tab -> NavigationRailItem(selected == tab.key, { select(tab.key) }, tab.icon, tab.label) }
        }
    }

    @Composable override fun Dock(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?) {
        val defaults = FloatingNavigationBarDefaults
        val capsuleWidth = defaults.HorizontalPadding * 2 + defaults.ItemMaxWidth * tabs.size +
            defaults.ItemSpacing * (tabs.size - 1)
        val accessoryWidth = if (action == null) 0.dp else defaults.ExpansionSlotSize + defaults.ExpansionSpacing
        Box(
            Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            // COUI 在窄屏将胶囊和附件分置容器两端，用组合的实际宽度保持官方附件间距。
            FloatingNavigationBar(
                modifier = Modifier.width(capsuleWidth + accessoryWidth),
                horizontalOutSidePadding = 0.dp,
                defaultWindowInsetsPadding = false,
                expansion = action?.let { { DetachedAction(it) } },
            ) {
                tabs.forEach { tab -> FloatingNavigationBarItem(selected == tab.key, { select(tab.key) }, tab.icon, tab.label) }
            }
        }
    }

    @Composable private fun DetachedAction(action: TeakAction) {
        if (action.tone == ActionTone.Neutral) {
            FloatingNavigationBarAccessory(onClick = action.onClick, icon = action.icon, contentDescription = action.label)
        } else {
            val colors = COUITheme.colorScheme
            FloatingActionButton(onClick = action.onClick, containerColor = colors.primary, contentColor = colors.onPrimary) {
                Icon(action.icon, action.label, tint = colors.onPrimary)
            }
        }
    }
}
