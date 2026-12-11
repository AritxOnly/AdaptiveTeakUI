package com.aritxonly.teakui.origin

import com.aritxonly.teakui.theme.OriginTextStyles

import com.aritxonly.teakui.icons.AppGlyph
import com.aritxonly.teakui.icons.AdaptiveTeakUIIcons
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.chrome.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal class OriginHeader(val title: String, val subtitle: MutableState<String?>)
internal val LocalOriginTitle = compositionLocalOf<OriginHeader?> { null }

@Composable
internal fun ProvideOriginHeader(title: String?, content: @Composable () -> Unit) {
    val subtitle = rememberSaveable(title) { mutableStateOf<String?>(null) }
    val header = remember(title, subtitle) { title?.let { OriginHeader(it, subtitle) } }
    CompositionLocalProvider(LocalOriginTitle provides header, content = content)
}

@Composable
internal fun OriginTopBar(bar: TeakRootBar, page: TeakPageScrollState, transition: TeakRootTransition, modifier: Modifier) {
    val colors = MiuixTheme.colorScheme
    val ink = bar.glyphColor ?: colors.onBackground
    val search = transition.searchTitle != null && transition.searchProgress() >= .5f
    val title = if (search) transition.searchTitle else bar.title
    val small = bar.showBack || bar.titleAlwaysVisible || page.collapse > .5f || search
    OriginTopBarFrame(modifier.fillMaxWidth()) {
        TeakStatusBarScrollToTop(page, belowStatusBar = 64.dp)
        Box(Modifier.fillMaxWidth().statusBarsPadding().height(64.dp).padding(horizontal = 24.dp)) {
            Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
                if (bar.showBack) {
                    TeakTopGlassButton(bar.onBack, Modifier.semantics { contentDescription = "返回" }) {
                        AppGlyph(AdaptiveTeakUIIcons.current.Back, ink, size = TeakChromeDefaults.currentTopBarIconSize)
                    }
                    Spacer(Modifier.width(10.dp))
                }
                if (!search) bar.slots.leading(this)
                Column(Modifier.weight(1f)) {
                    if (!title.isNullOrBlank()) Text(title, color = ink, style = if (small) OriginTextStyles.compact else OriginTextStyles.title,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    val subtitle = LocalOriginTitle.current?.subtitle?.value
                    if (!search && !subtitle.isNullOrBlank() && page.collapse < .5f)
                        Text(subtitle, style = OriginTextStyles.summary, color = colors.onBackgroundVariant,
                            maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                if (!search) Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically, content = bar.slots.actions)
            }
            if (!search) Box(Modifier.align(Alignment.Center), content = bar.slots.center)
        }
    }
}

@Composable
internal fun OriginTopBarFrame(modifier: Modifier, content: @Composable BoxScope.() -> Unit) {
    if (LocalProgressiveTopBarMaterialHosted.current) Box(modifier, content = content)
    else ProgressiveTopBarMaterial(modifier = modifier, content = content)
}
