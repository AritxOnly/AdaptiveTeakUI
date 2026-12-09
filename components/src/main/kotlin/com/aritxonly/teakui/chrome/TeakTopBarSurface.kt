package com.aritxonly.teakui.chrome

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.theme.TeakUiStyle
import io.github.suqi8.coui.kmp.basic.TopAppBarDefaults as ColorTopAppBarDefaults
import top.yukonga.miuix.kmp.basic.TopAppBarDefaults as HyperTopAppBarDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 固定标题栏占据的正文高度。自绘的 Hyper 操作行可传实际高度，系统状态栏由页面另行消费。 */
@Composable
fun teakPinnedTitleBarHeight(
    hyperHeight: Dp = if (isWideFoldTopBar()) HyperTopAppBarDefaults.CollapsedHeight else TeakChromeDefaults.TopOverlayHeight,
): Dp = if (LocalTeakThemeMode.current == ThemeMode.Color) ColorTopAppBarDefaults.CollapsedHeight else hyperHeight

/** 保留分段、搜索等自定义前景的布局，让操作控件采样本页顶栏的材质。 */
@Composable
fun TeakTopBarSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier) {
        if (LocalTeakThemeMode.current == ThemeMode.Color) {
            if (LocalProgressiveTopBarMaterialHosted.current) content() else TeakColorTopBarGlow(content = content)
        } else {
            HyperTopBarBackground(TeakUiStyle.isClassic)
            content()
        }
    }
}

@Composable
private fun BoxScope.HyperTopBarBackground(classic: Boolean) {
    Box(
        modifier = Modifier
            .matchParentSize()
            .then(
                if (classic) {
                    // 经典顶栏常驻，整条走 Miuix 玻璃模糊；不再画分割线。
                    Modifier.teakClassicBarGlass()
                } else {
                    Modifier.teakProgressiveBarBlur()
                },
            ),
    )
    if (classic) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(MiuixTheme.colorScheme.surfaceContainer.copy(alpha = 0.62f)),
        )
    }
}
