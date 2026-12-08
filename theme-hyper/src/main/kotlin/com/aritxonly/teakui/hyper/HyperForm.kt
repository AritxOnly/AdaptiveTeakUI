package com.aritxonly.teakui.hyper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.*
import com.aritxonly.teakui.TeakFormControls
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.preference.*

internal object HyperForm : TeakFormControls {
    @Composable override fun Card(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) =
        top.yukonga.miuix.kmp.basic.Card(modifier = modifier, content = content)

    @Composable override fun GroupCard(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit) {
        val base = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surfaceContainer
        // 与 F1Info 原分组卡片共用 24 dp 圆弧，子项按同一轮廓裁剪。
        Column(modifier.clip(RoundedCornerShape(24.dp))
            .background(base.copy(alpha = base.alpha * containerAlpha.coerceIn(0f, 1f))), content = content)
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
        TextField(value = value, onValueChange = onValueChange, label = label, enabled = enabled, singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None, keyboardOptions = KeyboardOptions(keyboardType = if (password) KeyboardType.Password else KeyboardType.Text))
}
