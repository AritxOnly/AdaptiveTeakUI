package com.aritxonly.teakui.origin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.AdaptiveDockItem
import com.aritxonly.teakui.LocalAdaptiveDockHeight
import com.aritxonly.teakui.material.LocalTeakMaterialSpec
import com.aritxonly.teakui.navigation.TeakFloatingTabBarDefaults
import com.aritxonly.teakui.origin.liquid.LiquidBottomTab
import com.aritxonly.teakui.origin.liquid.LiquidBottomTabs
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal fun originTabPosition(x: Float, width: Float, count: Int, rtl: Boolean): Float {
    if (count <= 1 || width <= 0) return 0f
    val physical = (x * count / width - .5f).coerceIn(0f, count - 1f)
    return if (rtl) count - 1f - physical else physical
}

@Composable
internal fun OriginDock(items: List<AdaptiveDockItem>, selected: String, select: (String) -> Unit,
    modifier: Modifier, selectedColor: Color, action: (@Composable () -> Unit)?,
    dragSelect: (String) -> Unit = select) {
    if (items.isEmpty()) return
    val index = items.indexOfFirst { it.key == selected }.coerceAtLeast(0)
    val accent = if (selectedColor == Color.Unspecified) MiuixTheme.colorScheme.primary else selectedColor
    val colors = MiuixTheme.colorScheme
    val spec = LocalTeakMaterialSpec.current
    val light = colors.isLightOrigin
    val railMaxWidth = TeakFloatingTabBarDefaults.maximumDockWidth(items.size)
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        LiquidBottomTabs(
            selectedTabIndex = index,
            onTabClick = { target ->
                val item = items[target]
                if (item.enabled) select(item.key)
            },
            onTabSelected = { target ->
                val item = items[target]
                if (item.enabled) dragSelect(item.key)
                item.enabled
            },
            backdrop = rememberOriginBackdrop(),
            tabsCount = items.size,
            accentColor = accent,
            isLightTheme = light,
            containerColor = originGlassTint(colors, light),
            refractionEnabled = spec.textureBlurEnabled && spec.fineTuning.refractionEnabled,
            height = LocalAdaptiveDockHeight.current.coerceAtLeast(52.dp),
            modifier = Modifier.weight(1f, fill = false).widthIn(max = railMaxWidth).fillMaxWidth().selectableGroup(),
        ) {
            items.forEachIndexed { i, item ->
                LiquidBottomTab(selected = i == index, enabled = item.enabled, onClick = { select(item.key) }) {
                    val glyphColor = androidx.compose.ui.graphics.lerp(colors.background, colors.onBackground, .72f)
                        .copy(alpha = if (item.enabled) 1f else .38f)
                    Box {
                        Icon(if (i == index) item.selectedIcon else item.icon, null,
                            Modifier.size(24.dp * item.iconScale), tint = glyphColor)
                        item.badge?.let { label ->
                            Badge(Modifier.align(Alignment.TopEnd)) { if (label.isNotEmpty()) Text(label) }
                        }
                    }
                    Text(item.label, color = glyphColor, fontSize = 10.sp, lineHeight = 12.sp,
                        fontWeight = FontWeight.SemiBold, maxLines = 1)
                }
            }
        }
        action?.invoke()
    }
}
