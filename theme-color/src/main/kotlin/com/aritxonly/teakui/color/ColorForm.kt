package com.aritxonly.teakui.color

import com.aritxonly.teakui.TeakSectionContent
import com.aritxonly.teakui.LocalTeakFieldInSection
import com.aritxonly.teakui.TeakPlainTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.teakContainerShape
import io.github.suqi8.coui.kmp.basic.CardDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.Dp
import androidx.compose.foundation.layout.RowScope
import io.github.suqi8.coui.kmp.basic.BasicComponent
import io.github.suqi8.coui.kmp.basic.BasicComponentDefaults
import io.github.suqi8.coui.kmp.basic.Checkbox
import io.github.suqi8.coui.kmp.basic.CheckboxDefaults
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.*
import com.aritxonly.teakui.TeakFormControls
import io.github.suqi8.coui.kmp.basic.CardListGroup
import io.github.suqi8.coui.kmp.basic.TextField
import io.github.suqi8.coui.kmp.preference.*

internal object ColorForm : TeakFormControls {
    @Composable override fun ValueRow(title: String, value: String) {
        BasicComponent(title = title, endActions = {
            Text(value, color = com.aritxonly.teakui.TeakUI.colors.secondaryContent, style = COUITheme.textStyles.bodyS)
        })
    }

    @Composable override fun ActionRow(title: String, trailing: String, color: Color?, leading: (@Composable () -> Unit)?, onClick: () -> Unit) {
        ArrowPreference(title = title, startAction = leading, onClick = onClick,
            titleColor = BasicComponentDefaults.titleColor(color = color ?: com.aritxonly.teakui.TeakUI.colors.content),
            endActions = { if (trailing.isNotBlank()) Text(trailing, style = COUITheme.textStyles.bodyXS) })
    }

    @Composable override fun DropdownRow(title: String, description: String, options: List<String>, selected: Int,
        onSelected: (Int) -> Unit, modifier: Modifier, accentColor: Color?, panelWidth: Dp, closedValue: String?, onOpen: (() -> Unit)?) {
        OverlayDropdownPreference(items = options, selectedIndex = selected.coerceIn(options.indices), title = title,
            modifier = modifier, summary = description.takeIf { it.isNotBlank() }, onSelectedIndexChange = onSelected,
            onExpandedChange = { if (it) onOpen?.invoke() })
    }

    @Composable override fun RadioControl(selected: Boolean, onClick: (() -> Unit)?, modifier: Modifier, enabled: Boolean) =
        io.github.suqi8.coui.kmp.basic.RadioButton(selected, onClick, modifier, enabled = enabled)

    @Composable override fun CheckboxControl(state: ToggleableState, onClick: (() -> Unit)?, modifier: Modifier,
        enabled: Boolean, uncheckedBackground: Color?) {
        val colors = uncheckedBackground?.let { CheckboxDefaults.checkboxColors(uncheckedBackgroundColor = it) }
            ?: CheckboxDefaults.checkboxColors()
        Checkbox(state, onClick, modifier, enabled = enabled, colors = colors)
    }

    @Composable override fun PreferenceSlider(title: String, value: Float, valueText: String, valueRange: ClosedFloatingPointRange<Float>,
        keyPoints: List<Float>, magnetThreshold: Float, onValueChange: (Float) -> Unit, onValueChangeFinished: () -> Unit, enabled: Boolean) {
        SliderPreference(value, onValueChange, title = title, valueText = valueText, valueRange = valueRange,
            enabled = enabled, keyPoints = keyPoints, showKeyPoints = false, magnetThreshold = magnetThreshold,
            onValueChangeFinished = onValueChangeFinished)
    }

    @Composable override fun PreferenceRows(rows: List<Pair<Any, @Composable () -> Unit>>) {
        CardListGroup { rows.forEach { (id, row) -> item(key = id, content = row) } }
    }

    @Composable override fun NavigationPreference(title: String, selected: Boolean, modifier: Modifier, summary: String?, startAction: (@Composable () -> Unit)?, onClick: () -> Unit) =
        ArrowPreference(title = title, selected = selected, modifier = modifier, summary = summary, startAction = startAction, onClick = onClick)

    @Composable override fun ControlRow(title: String, enabled: Boolean, controls: @Composable RowScope.() -> Unit) =
        BasicComponent(title = title, enabled = enabled, endActions = controls)

    @Composable override fun Card(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) =
        io.github.suqi8.coui.kmp.basic.Card(modifier = modifier.clip(teakContainerShape(CardDefaults.CornerRadius)), cornerRadius = 0.dp, content = { TeakSectionContent { content() } })

    @Composable override fun GroupCard(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit) {
        val base = io.github.suqi8.coui.kmp.theme.COUITheme.colorScheme.cardBackground
        io.github.suqi8.coui.kmp.basic.Card(modifier = modifier.clip(teakContainerShape(CardDefaults.CornerRadius)), cornerRadius = 0.dp,
            colors = io.github.suqi8.coui.kmp.basic.CardDefaults.defaultColors(color = base.copy(alpha = base.alpha * containerAlpha.coerceIn(0f, 1f))),
            content = { TeakSectionContent { content() } })
    }

    @Composable override fun Link(title: String, summary: String?, enabled: Boolean, onClick: () -> Unit) =
        ArrowPreference(title = title, summary = summary, enabled = enabled, onClick = onClick)

    @Composable override fun Dropdown(title: String, items: List<String>, selectedIndex: Int, onSelectedIndexChange: (Int) -> Unit, summary: String?, enabled: Boolean, showValue: Boolean) =
        OverlayDropdownPreference(title = title, items = items, selectedIndex = selectedIndex, onSelectedIndexChange = onSelectedIndexChange, summary = summary, enabled = enabled, showValue = showValue)

    @Composable override fun Toggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String?, enabled: Boolean) =
        SwitchPreference(title = title, checked = checked, onCheckedChange = onCheckedChange, summary = summary, enabled = enabled)

    @Composable override fun Check(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String?, enabled: Boolean) =
        CheckboxPreference(title = title, checked = checked, onCheckedChange = onCheckedChange, summary = summary, enabled = enabled)

    @Composable override fun Radio(title: String, selected: Boolean, onClick: () -> Unit, summary: String?) =
        RadioButtonPreference(title = title, selected = selected, onClick = onClick, summary = summary)

    @Composable override fun Slider(value: Float, onValueChange: (Float) -> Unit, title: String, valueText: String, valueRange: ClosedFloatingPointRange<Float>, steps: Int) =
        SliderPreference(value = value, onValueChange = onValueChange, title = title, valueText = valueText, valueRange = valueRange, steps = steps)

    @Composable override fun Input(value: String, onValueChange: (String) -> Unit, label: String, enabled: Boolean, password: Boolean) =
        if (LocalTeakFieldInSection.current) TeakPlainTextField(value, onValueChange, label, enabled = enabled, password = password)
        else TextField(value = value, onValueChange = onValueChange, label = label, enabled = enabled, singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None, keyboardOptions = KeyboardOptions(keyboardType = if (password) KeyboardType.Password else KeyboardType.Text))
}
