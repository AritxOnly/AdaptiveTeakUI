package com.aritxonly.teakui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.TeakForm
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.chrome.TeakContinuousCornerShape
import com.aritxonly.teakui.theme.TeakUiStyle
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.CardDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 单行设置入口，Hyper 保留原 22dp 圆角，Color 使用官方卡片。 */
@Composable
fun TeakPreferenceCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    if (LocalTeakThemeMode.current == ThemeMode.Color) {
        TeakForm.Card(modifier, content)
    } else {
        val colors = MiuixTheme.colorScheme
        Card(modifier = modifier, cornerRadius = 22.dp,
            colors = CardDefaults.defaultColors(color = colors.surfaceContainer, contentColor = colors.onSurfaceContainer),
            content = content)
    }
}

/** 设置分组只调整容器 alpha，不改变内部文字和控件。 */
@Composable
fun TeakSettingsSectionSurface(alpha: Float, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    if (LocalTeakThemeMode.current == ThemeMode.Color) {
        TeakForm.GroupCard(modifier, alpha, content)
    } else {
        val color = MiuixTheme.colorScheme.surfaceContainer.copy(alpha = alpha)
        Column(modifier.teakSectionSurface(TeakUiStyle.design, TeakContinuousCornerShape(22.dp), color), content = content)
    }
}
