@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)
package com.aritxonly.teakui.origin

import com.aritxonly.teakui.TeakContainer
import com.aritxonly.teakui.teakContainerShape
import com.aritxonly.teakui.theme.OriginTextStyles

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import com.aritxonly.teakui.material.originGlassShadow
import com.aritxonly.teakui.material.originGlassWhiteOverlay
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.*
import com.aritxonly.teakui.adapter.*
import com.aritxonly.teakui.chrome.*
import com.aritxonly.teakui.hyper.HyperAdapter
import top.yukonga.miuix.kmp.theme.MiuixTheme

@ThemeImplementation
object OriginAdapter : ThemeAdapter by HyperAdapter {
    override val body: androidx.compose.ui.text.TextStyle @Composable get() = OriginTextStyles.body
    override val toolMaterialFollowsScroll = false
    override val actionMenuCornerRadius get() = 28.dp
    @Composable override fun actionMenuSurface(shape: Shape, useMaterial: Boolean) =
        if (useMaterial) originGlass(neutral = true, shape = shape, blurRadius = 14.dp, panel = true)
        else Modifier.background(MiuixTheme.colorScheme.surfaceContainer, shape)
    @Composable override fun MenuItem(text: String, onClick: () -> Unit, enabled: Boolean, selected: Boolean, contentColor: Color?) =
        OriginMenuAction(text, onClick, enabled, selected, contentColor)

    @Composable override fun glassSurface(shape: Shape, source: TeakPageMaterialSource?, tint: Color?,
        neutral: Boolean, panel: Boolean, recipe: @Composable () -> Modifier) = originGlass(
        shape = shape, neutral = neutral, panel = panel,
        tint = tint?.let { if (neutral) it else it.copy(alpha = it.alpha.coerceAtMost(.80f)) },
        blurRadius = if (panel) 14.dp else 8.dp,
        backdrop = rememberOriginBackdrop(rememberMiuixMaterialSource(source)),
        showShadow = false,
    )

    @Composable override fun RecordPageMaterial(content: @Composable () -> Unit) {
        // 正文正在写入底片，玻璃只能采样由内层页面显式提供的独立录层。
        CompositionLocalProvider(
            com.aritxonly.teakui.material.LocalTeakBackdrop provides null,
            com.aritxonly.teakui.material.LocalSystemGlassBackdrop provides null,
            content = content,
        )
    }

    @Composable override fun videoOverlaySurface(shape: Shape, scrim: Color): Modifier {
        val light = MiuixTheme.colorScheme.isLightOrigin
        val edge = Color.White.copy(alpha = if (light) .18f else .12f)
        val rim = androidx.compose.ui.graphics.Brush.verticalGradient(listOf(
            edge, edge.copy(alpha = edge.alpha * .2f), edge.copy(alpha = edge.alpha * .5f),
        ))
        val fill = if (scrim == Color.Transparent) Color(0xD01A1B1D) else scrim
        return Modifier.originGlassShadow(shape, light)
            .background(originGlassWhiteOverlay(light).compositeOver(fill), shape)
            .border(Dp.Hairline, rim, shape)
    }

    @Composable override fun topBarToolMaterial(interactive: Boolean) =
        originGlass(interactive, neutral = true, shape = OriginCapsule)
    @Composable override fun systemMaterialSurface(shape: Shape, interactive: Boolean) =
        originGlass(interactive = interactive, neutral = true, shape = shape)

    @Composable override fun systemMaterialSurface() = originGlass()
    @Composable override fun systemMaterialInteraction() = originInteraction()
    @Composable override fun interactiveSystemMaterialSurface() = originGlass(interactive = true)
    @Composable override fun systemMaterialShadow(shape: Shape, alpha: Float, alphaProvider: (() -> Float)?) =
        Modifier.originGlassShadow(shape, MiuixTheme.colorScheme.isLightOrigin, alpha, alphaProvider)

    @Composable override fun TopBarSurface(modifier: Modifier, content: @Composable BoxScope.() -> Unit) =
        OriginTopBarFrame(modifier, content)
    @Composable override fun BoxScope.OverlayTopBarMaterial(baseColor: Color?, dark: Boolean?,
        fallback: @Composable BoxScope.() -> Unit, content: @Composable BoxScope.() -> Unit) {
        if (!LocalProgressiveTopBarMaterialHosted.current) {
            progressiveTopBarLayers().Background(
                rememberTopBarEdgeProgress(),
                Modifier.matchParentSize(),
            )
        }
        content()
    }
    @Composable override fun ProvideTopBar(title: String?, pageState: TeakPageScrollState, pinned: Boolean, content: @Composable () -> Unit) =
        ProvideOriginHeader(title, content)
    @Composable override fun TitlePlaceholder(title: String, subtitle: String?, modifier: Modifier): Boolean {
        val header = LocalOriginTitle.current ?: return false
        if (title != header.title) return false
        SideEffect { header.subtitle.value = subtitle }
        Spacer(modifier.height(68.dp))
        return true
    }
    @Composable override fun TopBar(bar: TeakRootBar, pageState: TeakPageScrollState, transition: TeakRootTransition, modifier: Modifier) =
        OriginTopBar(bar, pageState, transition, modifier)
    @Composable override fun ActionTopBar(modifier: Modifier, actions: @Composable RowScope.() -> Unit) =
        OriginTopBarFrame(modifier) { Row(Modifier.fillMaxWidth().statusBarsPadding().height(64.dp).padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.End, verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, content = actions) }
    @Composable override fun PinnedTopBarHeight(preferred: Dp) = 64.dp
    @Composable override fun OverlayTitleInset() = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 64.dp

    @Composable override fun Button(label: String, click: () -> Unit, modifier: Modifier, enabled: Boolean) =
        OriginButton(PresetButton(label, onClick = click), modifier, enabled)
    @Composable override fun AlertButton(button: PresetButton, modifier: Modifier) = OriginButton(button, modifier)
    @Composable override fun Level(value: Float, change: (Float) -> Unit, modifier: Modifier,
        range: ClosedFloatingPointRange<Float>, enabled: Boolean) = OriginSlider(value, change, modifier, range, enabled)
    @Composable override fun PreferenceSlider(title: String, value: Float, valueText: String, valueRange: ClosedFloatingPointRange<Float>,
        keyPoints: List<Float>, magnetThreshold: Float, onValueChange: (Float) -> Unit, onValueChangeFinished: () -> Unit, enabled: Boolean) =
        OriginSliderRow(title, valueText, enabled) { OriginSlider(value, onValueChange, Modifier.fillMaxWidth(), valueRange,
            enabled, keyPoints = keyPoints, magnetThreshold = magnetThreshold, finished = onValueChangeFinished) }
    @Composable override fun Slider(value: Float, onValueChange: (Float) -> Unit, title: String, valueText: String,
        valueRange: ClosedFloatingPointRange<Float>, steps: Int) = OriginSliderRow(title, valueText, true) {
        OriginSlider(value, onValueChange, Modifier.fillMaxWidth(), valueRange, true, steps)
    }

    @Composable override fun Input(title: String, value: String, change: (String) -> Unit) =
        TeakPlainTextField(value, change, title)
    @Composable override fun Input(value: String, onValueChange: (String) -> Unit, label: String, enabled: Boolean, password: Boolean) =
        TeakPlainTextField(value, onValueChange, label, enabled = enabled, password = password)

    @Composable override fun RadioControl(selected: Boolean, onClick: (() -> Unit)?, modifier: Modifier, enabled: Boolean) {
        val target = if (onClick == null) Modifier else Modifier.selectable(selected, enabled = enabled, role = Role.RadioButton, onClick = onClick)
            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
        Box(modifier.then(target).alpha(if (enabled) 1f else .38f), contentAlignment = androidx.compose.ui.Alignment.Center) {
            OriginRadioMark(selected)
        }
    }

    @Composable override fun CheckboxControl(state: androidx.compose.ui.state.ToggleableState, onClick: (() -> Unit)?,
        modifier: Modifier, enabled: Boolean, uncheckedBackground: Color?) =
        OriginCheckbox(state, onClick, modifier, enabled, uncheckedBackground)
    @Composable override fun Check(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier) =
        OriginCheckbox(androidx.compose.ui.state.ToggleableState(checked), { change(!checked) }, modifier)
    @Composable override fun Check(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String?, enabled: Boolean) =
        OriginRow(title, Modifier.alpha(if (enabled) 1f else .38f)
            .toggleable(checked, enabled = enabled, role = Role.Checkbox, onValueChange = onCheckedChange), summary) {
            OriginCheckbox(androidx.compose.ui.state.ToggleableState(checked), null)
        }
    @Composable override fun Radio(title: String, selected: Boolean, onClick: () -> Unit, summary: String?) =
        OriginRow(title, Modifier.selectable(selected, role = Role.RadioButton, onClick = onClick), summary) {
            OriginRadioMark(selected)
        }

    @Composable override fun ToggleControl(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier) =
        OriginSwitch(checked, change, modifier)
    @Composable override fun Toggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String?, enabled: Boolean) =
        OriginRow(title, Modifier.alpha(if (enabled) 1f else .45f).toggleable(checked, enabled = enabled, role = Role.Switch,
            onValueChange = onCheckedChange), summary) {
            OriginSwitch(checked, onCheckedChange, enabled = enabled, handleClick = false)
        }
    @Composable override fun Switch(title: String, description: String?, checked: Boolean, change: (Boolean) -> Unit) =
        Toggle(title, checked, change, description, true)

    @Composable override fun PreferenceSurface(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit) {
        TeakContainer(modifier, color = MiuixTheme.colorScheme.surfaceContainer.copy(alpha = containerAlpha.coerceIn(0f, 1f)),
            shape = teakContainerShape(19.dp)) {
            Column { TeakSectionContent { content() } }
        }
    }
    @Composable override fun PreferenceCard(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) = PreferenceSurface(modifier, 1f, content)
    @Composable override fun Card(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) = PreferenceCard(modifier, content)
    @Composable override fun GroupCard(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit) =
        PreferenceSurface(modifier, containerAlpha, content)
    @Composable override fun PreferenceRows(rows: List<Pair<Any, @Composable () -> Unit>>) = OriginPreferenceRows(rows)
    @Composable override fun Group(title: String, rows: List<@Composable () -> Unit>) {
        com.aritxonly.teakui.settings.TeakSettingsGroupCard(title) {
            rows.forEachIndexed { index, row -> item(index, row) }
        }
    }
    @Composable override fun NavigationPreference(title: String, selected: Boolean, modifier: Modifier, summary: String?,
        startAction: (@Composable () -> Unit)?, onClick: () -> Unit) =
        OriginRow(title, modifier.background(if (selected) MiuixTheme.colorScheme.primary.copy(alpha = .09f) else Color.Transparent)
            .clickable(onClick = onClick), summary, startAction) { OriginTrailing() }
    @Composable override fun ActionRow(title: String, trailing: String, color: Color?, leading: (@Composable () -> Unit)?, onClick: () -> Unit) =
        OriginRow(title, Modifier.clickable(onClick = onClick), leading = leading, ink = color) { OriginTrailing(trailing) }
    @Composable override fun ValueRow(title: String, value: String) = OriginRow(title) { OriginTrailing(value, false) }
    @Composable override fun Row(title: String, value: String, click: (() -> Unit)?, leading: (@Composable () -> Unit)?) {
        if (click == null) ValueRow(title, value) else ActionRow(title, value, null, leading, click)
    }
    @Composable override fun Action(title: String, value: String, click: () -> Unit) = ActionRow(title, value, null, null, click)
    @Composable override fun Dropdown(title: String, items: List<String>, selectedIndex: Int,
        onSelectedIndexChange: (Int) -> Unit, summary: String?, enabled: Boolean, showValue: Boolean) =
        OriginDropdown(title, summary.orEmpty(), items, selectedIndex, onSelectedIndexChange, Modifier, null, 160.dp,
            closedValue = null, onOpen = null, enabled = enabled, showValue = showValue)

    @Composable override fun DropdownRow(title: String, description: String, options: List<String>, selected: Int,
        onSelected: (Int) -> Unit, modifier: Modifier, accentColor: Color?, panelWidth: Dp, closedValue: String?, onOpen: (() -> Unit)?) {
        OriginDropdown(title, description, options, selected, onSelected, modifier, accentColor, panelWidth, closedValue, onOpen)
    }
    @Composable override fun AdaptiveDock(items: List<AdaptiveDockItem>, selected: String, select: (String) -> Unit,
        modifier: Modifier, selectedColor: Color, action: (@Composable () -> Unit)?) =
        OriginDock(items, selected, select, modifier, selectedColor, action)
    @Composable override fun AdaptiveDock(items: List<AdaptiveDockItem>, selected: String, select: (String) -> Unit,
        modifier: Modifier, selectedColor: Color, dragSelect: (String) -> Unit, action: (@Composable () -> Unit)?) =
        OriginDock(items, selected, select, modifier, selectedColor, action, dragSelect)
    @Composable override fun Dock(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?) =
        OriginDock(tabs.map { AdaptiveDockItem(it.key, it.label, it.icon) }, selected, select,
            Modifier.navigationBarsPadding().padding(horizontal = 16.dp, vertical = 8.dp), Color.Unspecified,
            action?.let { { OriginDockAccessory(it) } })
}

@Composable
private fun OriginDockAccessory(action: TeakAction) {
    val colors = MiuixTheme.colorScheme
    val customFill = action.glassColor?.takeIf { it.isSpecified }
    val accent = action.tone == ActionTone.Accent || customFill != null
    val ink = when {
        customFill != null -> if (customFill.luminance() > .179f) Color.Black else Color.White
        accent -> colors.onPrimary
        else -> colors.onSurface
    }
    val fill = customFill ?: colors.primary.copy(alpha = .78f).takeIf { accent }
    val dockHeight = LocalAdaptiveDockHeight.current.coerceAtLeast(52.dp)
    Box(
        Modifier.size(dockHeight)
            .then(originGlass(interactive = true, neutral = !accent, tint = fill))
            .clickable(interactionSource = null, indication = null, role = Role.Button, onClick = action.onClick),
        contentAlignment = androidx.compose.ui.Alignment.Center,
    ) {
        Icon(action.icon, action.label, Modifier.size(22.dp), tint = ink)
    }
}
