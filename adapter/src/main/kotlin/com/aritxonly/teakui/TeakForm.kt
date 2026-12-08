package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.ColumnScope
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

/** 可直接嵌入业务卡片和自定义列表的主题控件。 */
val TeakForm: TeakFormControls
    @OptIn(ThemeImplementation::class)
    @Composable get() = LocalThemeAdapter.current

interface TeakFormControls {
    @Composable fun Card(modifier: Modifier, content: @Composable ColumnScope.() -> Unit)
    @Composable fun GroupCard(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit)
    @Composable fun Link(title: String, summary: String? = null, enabled: Boolean = true, onClick: () -> Unit)
    @Composable fun Dropdown(title: String, items: List<String>, selectedIndex: Int, onSelectedIndexChange: (Int) -> Unit, summary: String? = null, enabled: Boolean = true, showValue: Boolean = true)
    @Composable fun Toggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String? = null, enabled: Boolean = true)
    @Composable fun Check(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String? = null, enabled: Boolean = true)
    @Composable fun Radio(title: String, selected: Boolean, onClick: () -> Unit, summary: String? = null)
    @Composable fun Slider(value: Float, onValueChange: (Float) -> Unit, title: String, valueText: String, valueRange: ClosedFloatingPointRange<Float> = 0f..1f, steps: Int = 0)
    @Composable fun Input(value: String, onValueChange: (String) -> Unit, label: String, enabled: Boolean = true, password: Boolean = false)
}
