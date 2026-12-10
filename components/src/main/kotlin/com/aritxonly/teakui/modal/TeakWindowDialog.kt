package com.aritxonly.teakui.modal

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.Modifier
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.color.panelBlur
import io.github.suqi8.coui.kmp.layout.DialogDefaults
import io.github.suqi8.coui.kmp.blur.MaterialBlurDefaults
import io.github.suqi8.coui.kmp.window.WindowDialog as ColorDialog
import top.yukonga.miuix.kmp.window.WindowDialog as HyperDialog

/** 独立窗口弹层，适用于播放器全屏等需要保留原生窗口行为的页面。 */
@Composable
fun TeakWindowDialog(
    show: Boolean,
    title: String,
    summary: String? = null,
    onDismissRequest: () -> Unit,
    insideMargin: DpSize? = null,
    content: @Composable () -> Unit,
) {
    if (LocalTeakThemeMode.current == ThemeMode.Color) {
        val material = panelBlur(MaterialBlurDefaults::dialog)
        ColorDialog(show = show, title = title, summary = summary, onDismissRequest = onDismissRequest,
            backgroundModifier = material?.backgroundModifier ?: Modifier,
            backgroundColor = material?.backgroundColor ?: DialogDefaults.backgroundColor(),
            materialStroke = material != null, insideMargin = insideMargin ?: DialogDefaults.insideMargin, content = content)
    } else if (LocalTeakThemeMode.current == ThemeMode.Origin) {
        MiuixDialog(show, onDismissRequest, title, summary, insideMargin = insideMargin, content = content)
    } else {
        HyperDialog(show = show, title = title, summary = summary, onDismissRequest = onDismissRequest,
            insideMargin = insideMargin ?: top.yukonga.miuix.kmp.layout.DialogDefaults.insideMargin, content = content)
    }
}
