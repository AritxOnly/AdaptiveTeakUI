package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aritxonly.teakui.TeakBarAction
import com.aritxonly.teakui.TeakHeaderSegments
import io.github.suqi8.coui.kmp.basic.*
import io.github.suqi8.coui.kmp.theme.COUITheme

@Composable
internal fun SegmentedPage(
    title: String, segments: TeakHeaderSegments, dock: @Composable () -> Unit,
    overlays: @Composable () -> Unit, listState: androidx.compose.foundation.lazy.LazyListState?, background: @Composable () -> Unit,
    edgeToEdgeContent: Boolean, content: LazyListScope.() -> Unit,
) {
    CouiPage(title = "", background = background, topBarStyle = CouiTopBarStyle.Small, bottomBar = dock, overlays = overlays,
        listState = listState ?: key(segments.selected) { rememberLazyListState() },
        edgeToEdgeContent = edgeToEdgeContent,
        topBarContainer = { bar ->
            Box {
                bar()
                BoxWithConstraints(Modifier.fillMaxWidth().statusBarsPadding().height(TopAppBarDefaults.CollapsedHeight)
                    .padding(horizontal = 12.dp)) {
                    HeaderButton(segments.leading, Modifier.align(Alignment.CenterStart))
                    val slots = minOf(segments.maxDisplay.count, segments.labels.size)
                    val available = (maxWidth - 96.dp).coerceAtLeast(1.dp)
                    val width = if (slots < segments.labels.size) {
                        minOf(available, 64.dp * slots + 8.dp)
                    } else {
                        val measurer = rememberTextMeasurer()
                        val density = LocalDensity.current
                        val slot = remember(segments.labels, measurer, density) {
                            val widest = segments.labels.maxOfOrNull {
                                measurer.measure(it, TextStyle(fontSize = 14.sp), maxLines = 1).size.width
                            } ?: 0
                            with(density) { widest.toDp() } + 40.dp
                        }
                        val minimum = if (slots <= 2) minOf(maxWidth * .5f, 240.dp) else 64.dp * slots
                        minOf(available, maxOf(minimum, slot * slots + 8.dp))
                    }
                    com.aritxonly.teakui.TeakSegmentedBar(segments.labels, segments.selected, segments.onSelect,
                        Modifier.align(Alignment.Center).width(width).then(segments.modifier), segments.position, segments.maxDisplay)
                    HeaderButton(segments.trailing, Modifier.align(Alignment.CenterEnd))
                }
            }
        }) {
        item { Text(title, Modifier.padding(start = 20.dp, bottom = 12.dp),
            color = COUITheme.colorScheme.labelPrimary, fontSize = 32.sp) }
        content()
    }
}

@Composable
private fun HeaderButton(action: TeakBarAction, modifier: Modifier) {
    ColorToolbarButton(onClick = action.onClick, modifier = modifier) { Icon(action.icon, action.label) }
}
