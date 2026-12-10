package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.animation.animateContentSize
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import com.aritxonly.teakui.adapter.*
import com.aritxonly.teakui.PresetButton
import com.aritxonly.teakui.PresetButtonRole
import com.aritxonly.teakui.PresetButtonColors
import com.aritxonly.teakui.systemMaterial
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.*
import io.github.suqi8.coui.kmp.blur.MaterialBlurDefaults
import io.github.suqi8.coui.kmp.layout.*
import androidx.compose.foundation.layout.*
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.overlay.*

@ThemeImplementation
internal object ColorControls : ControlRenderer, OverlayRenderer {
    @Composable
    override fun SearchDock(query: String, active: Boolean, hint: String, onActivate: () -> Unit,
        onQueryChange: (String) -> Unit, onSearch: (String) -> Unit, compact: Boolean, modifier: Modifier) {
        val frame = if (compact) modifier.then(colorMaterialFill(RectangleShape)).padding(horizontal = 16.dp, vertical = 6.dp)
            else modifier.padding(horizontal = 16.dp, vertical = 8.dp).systemMaterial()
        Box(frame) {
            // 输入框使用 COUI 自带的提示、清除与焦点动作；外框只绘制一份材质与阴影。
            InputField(
                query = query, onQueryChange = onQueryChange, onSearch = onSearch,
                expanded = active, onExpandedChange = { if (it && !active) onActivate() },
                modifier = Modifier.fillMaxWidth().animateContentSize().heightIn(min = if (compact) 44.dp else 48.dp),
                label = hint, material = false,
                colors = SearchBarDefaults.searchBarColors(backgroundColor = Color.Transparent),
            )
        }
    }

    @Composable override fun MenuItem(text: String, onClick: () -> Unit, enabled: Boolean, selected: Boolean, contentColor: Color?) {
        val defaults = DropdownDefaults.dropdownColors()
        val colors = if (contentColor == null || contentColor == Color.Unspecified) defaults
            else DropdownDefaults.dropdownColors(contentColor = contentColor)
        DropdownImpl(text = text, optionSize = 1, isSelected = selected, index = 0,
            dropdownColors = colors, enabled = enabled, onSelectedIndexChange = { onClick() })
    }

    @Composable override fun OverlayHost(containerColor: Color?, content: @Composable () -> Unit) {
        Scaffold(containerColor = containerColor ?: COUITheme.colorScheme.backgroundWithCard, contentWindowInsets = WindowInsets(0, 0, 0, 0)) { content() }
    }

    @Composable override fun IconAction(onClick: () -> Unit, enabled: Boolean, content: @Composable () -> Unit) =
        IconButton(onClick = onClick, enabled = enabled) { content() }

    @Composable override fun Loading(modifier: Modifier) = CircularProgressIndicator(modifier)

    @Composable override fun Refresh(refreshing: Boolean, onRefresh: () -> Unit, content: @Composable () -> Unit) =
        PullToRefresh(isRefreshing = refreshing, onRefresh = onRefresh, modifier = Modifier.fillMaxSize(),
            refreshTexts = listOf("下拉刷新", "松开刷新", "正在刷新", "刷新完成"), content = content)

    @Composable override fun Button(label: String, click: () -> Unit, modifier: Modifier, enabled: Boolean) {
        io.github.suqi8.coui.kmp.basic.Button(onClick = click, modifier = modifier, enabled = enabled) { Text(label) }
    }

    @Composable override fun Check(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier) =
        Checkbox(ToggleableState(checked), { change(!checked) }, modifier)

    @Composable override fun ToggleControl(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier) =
        Switch(checked, change, modifier)

    @Composable override fun Level(value: Float, change: (Float) -> Unit, modifier: Modifier, range: ClosedFloatingPointRange<Float>, enabled: Boolean) =
        Slider(value, change, modifier, valueRange = range, enabled = enabled)

    @Composable override fun Alert(visible: Boolean, title: String, message: String?, dismiss: () -> Unit,
        body: (@Composable () -> Unit)?, actions: @Composable () -> Unit) {
        val blur = panelBlur(MaterialBlurDefaults::dialog)
        val inset = DialogDefaults.insideMargin.width
        OverlayDialog(show = visible, title = title, summary = message, onDismissRequest = dismiss,
            backgroundModifier = blur?.backgroundModifier ?: Modifier,
            backgroundColor = blur?.backgroundColor ?: DialogDefaults.backgroundColor(), materialStroke = blur != null,
            customContent = body?.let { content -> { Box(Modifier.fillMaxWidth().padding(horizontal = inset)) { content() } } }) {
            Box(Modifier.fillMaxWidth().padding(start = inset, end = inset, bottom = 16.dp)) { actions() }
        }
    }

    @Composable override fun AlertButton(button: PresetButton, modifier: Modifier) {
        val theme = COUITheme.colorScheme
        val colors = button.color ?: when (button.role) {
            PresetButtonRole.PRIMARY -> PresetButtonColors(theme.primary, theme.onPrimary)
            PresetButtonRole.NORMAL -> PresetButtonColors(theme.secondaryButton, theme.labelPrimary)
            PresetButtonRole.WARNING -> PresetButtonColors(theme.secondaryButton, theme.error)
            PresetButtonRole.ERROR -> PresetButtonColors(theme.error, theme.onError)
        }
        io.github.suqi8.coui.kmp.basic.Button(onClick = button.onClick, modifier = modifier, materialBackdrop = false,
            colors = ButtonDefaults.buttonColors(color = colors.containerColor, contentColor = colors.contentColor)) {
            Text(button.name, color = colors.contentColor)
        }
    }

    @Composable override fun Sheet(visible: Boolean, title: String, dismiss: () -> Unit, content: @Composable () -> Unit) {
        val blur = panelBlur(MaterialBlurDefaults::bottomSheet)
        OverlayBottomSheet(show = visible, title = title, onDismissRequest = dismiss,
            backgroundModifier = blur?.backgroundModifier ?: Modifier,
            backgroundColor = blur?.backgroundColor ?: BottomSheetDefaults.backgroundColor(), materialStroke = blur != null,
            content = content) 
    }
}
