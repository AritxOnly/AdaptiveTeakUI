package com.aritxonly.teakui.origin

import com.aritxonly.teakui.theme.OriginTextStyles

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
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
    val small = bar.showBack || page.collapse > .5f || search
    Box(modifier.fillMaxWidth().background(colors.background.copy(alpha = page.materialProgress.coerceIn(0f, 1f)))) {
        TeakStatusBarScrollToTop(page, belowStatusBar = 60.dp)
        Box(Modifier.fillMaxWidth().statusBarsPadding().height(60.dp).padding(horizontal = 18.dp)) {
            Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
                if (bar.showBack) {
                    TeakTopGlassButton(bar.onBack, Modifier.semantics { contentDescription = "返回" }) {
                        Canvas(Modifier.size(20.dp)) {
                            val mid = Offset(size.width * .32f, size.height * .5f)
                            drawLine(ink, Offset(size.width * .68f, size.height * .14f), mid, 2.6.dp.toPx(), StrokeCap.Round)
                            drawLine(ink, mid, Offset(size.width * .68f, size.height * .86f), 2.6.dp.toPx(), StrokeCap.Round)
                        }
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
