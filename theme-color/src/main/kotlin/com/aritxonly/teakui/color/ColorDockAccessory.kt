@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.Dp
import com.aritxonly.teakui.ActionTone
import com.aritxonly.teakui.TeakAction
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarAccessory
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarDefaults
import io.github.suqi8.coui.kmp.basic.fabBackdropSpec
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.theme.COUITheme

@Composable
internal fun ColorDockAccessory(action: TeakAction, shadowRadius: Dp = FloatingNavigationBarDefaults.ShadowElevation) {
    if (action.tone == ActionTone.Neutral) {
        FloatingNavigationBarAccessory(action.onClick, action.icon, action.label, shadowElevation = shadowRadius)
        return
    }
    val colors = COUITheme.colorScheme
    val primary = colors.primary
    val dark = colors.isDark
    val backdrop = LocalMaterialBackdrop.current
    // 保留强调按钮的 COUI 主题色玻璃；形变、轮廓和投影均由同一个原生独立按钮绘制。
    val tintedBackdrop = remember(backdrop, primary, dark) {
        backdrop?.let { source ->
            val fill = fabBackdropSpec(dark, enabled = true, fill = primary, disabledFill = primary, themeFill = true)
            MaterialBackdropProvider { _, shape -> source.materialBackdrop(fill, shape) }
        }
    }
    CompositionLocalProvider(LocalMaterialBackdrop provides tintedBackdrop) {
        FloatingNavigationBarAccessory(action.onClick, action.icon, action.label, color = primary,
            iconTint = colors.onPrimary, shadowElevation = shadowRadius)
    }
}
