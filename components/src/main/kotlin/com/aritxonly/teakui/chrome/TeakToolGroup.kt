package com.aritxonly.teakui.chrome

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

@OptIn(ThemeImplementation::class)
@Composable
internal fun topBarToolMaterial(interactive: Boolean = true) =
    LocalThemeAdapter.current.topBarToolMaterial(interactive)

enum class TeakToolArrangement { Joined, Separate }

internal val LocalJoinedTools = compositionLocalOf { false }

/** 在顶栏 actions 或 leading 插槽里组织工具，每个按钮保留各自的动作和语义。 */
@Composable
fun TeakToolGroup(arrangement: TeakToolArrangement = TeakToolArrangement.Joined,
    content: @Composable RowScope.() -> Unit) {
    val joined = LocalTeakThemeMode.current == ThemeMode.Origin && arrangement == TeakToolArrangement.Joined
    CompositionLocalProvider(LocalJoinedTools provides joined) {
        Row(if (joined) topBarToolMaterial() else Modifier,
            horizontalArrangement = Arrangement.spacedBy(if (joined) 0.dp else TeakChromeDefaults.TopOverlayItemSpacing),
            verticalAlignment = Alignment.CenterVertically, content = content)
    }
}
