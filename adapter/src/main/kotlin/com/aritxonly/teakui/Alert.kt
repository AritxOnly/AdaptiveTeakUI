@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

enum class PresetButtonRole { PRIMARY, NORMAL, WARNING, ERROR }

data class PresetButtonColors(val containerColor: Color, val contentColor: Color)

data class PresetButton(
    val name: String,
    val role: PresetButtonRole = PresetButtonRole.PRIMARY,
    val color: PresetButtonColors? = null,
    val onClick: () -> Unit,
)

/** 按钮派发动作，调用方控制 visible。点遮罩或系统返回默认执行取消动作。 */
@Composable
fun TeakAlert(
    confirmButton: PresetButton,
    dismissButton: PresetButton,
    actionButtons: List<PresetButton> = emptyList(),
    title: String,
    content: String,
    visible: Boolean = true,
    onDismissRequest: () -> Unit = dismissButton.onClick,
) = PresetAlert(confirmButton, dismissButton, actionButtons, title, content, visible, onDismissRequest, null)

@Composable
fun TeakAlert(
    confirmButton: PresetButton,
    dismissButton: PresetButton,
    actionButtons: List<PresetButton> = emptyList(),
    title: String,
    visible: Boolean = true,
    onDismissRequest: () -> Unit = dismissButton.onClick,
    content: @Composable () -> Unit,
) = PresetAlert(confirmButton, dismissButton, actionButtons, title, null, visible, onDismissRequest, content)

@Composable
private fun PresetAlert(
    confirm: PresetButton, dismiss: PresetButton, actions: List<PresetButton>,
    title: String, message: String?, visible: Boolean, onDismiss: () -> Unit, body: (@Composable () -> Unit)?,
) {
    val adapter = LocalThemeAdapter.current
    adapter.Alert(visible, title, message, onDismiss, body) {
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (actions.isNotEmpty()) {
                Column(Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    actions.forEach { adapter.AlertButton(it, Modifier.fillMaxWidth()) }
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                adapter.AlertButton(dismiss, Modifier.weight(1f))
                adapter.AlertButton(confirm, Modifier.weight(1f))
            }
        }
    }
}
