package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.chrome.LocalProgressiveTopBarMaterialHosted
import com.aritxonly.teakui.chrome.LocalTeakTopOverlayRevealed
import com.aritxonly.teakui.chrome.LocalTopBarButtonMaterialProgress
import com.aritxonly.teakui.chrome.TeakPageScrollState
import com.aritxonly.teakui.chrome.TeakRootBarSlots
import com.aritxonly.teakui.chrome.TeakTopBarScrollToTop
import io.github.suqi8.coui.kmp.basic.COUIScrollBehavior
import io.github.suqi8.coui.kmp.basic.ScrollBehavior
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar
import io.github.suqi8.coui.kmp.basic.TopAppBar
import io.github.suqi8.coui.kmp.basic.TopAppBarDefaults
import io.github.suqi8.coui.kmp.basic.TopAppBarState
import io.github.suqi8.coui.kmp.theme.COUITheme
import kotlin.math.roundToInt

private val SearchTitleRise = 14.dp

internal class ColorRootTitleState(val pinned: Boolean) {
    // 首项离开惰性列表后仍由页面持有文案，回顶、跳转、切换栏目使用同一份标题。
    var largeTitle by mutableStateOf<String?>(null)
    var subtitle by mutableStateOf<String?>(null)
    var expandedHeight by mutableStateOf(TopAppBarDefaults.ExpandedHeight)
}

@Composable
internal fun rememberColorRootTitleState(title: String, page: TeakPageScrollState, pinned: Boolean): ColorRootTitleState {
    // 重建时列表可能直接恢复到中段，首项尚未进入组合，也需要恢复原生大栏的折叠样式。
    val saver = remember(pinned) {
        listSaver<ColorRootTitleState, String>(
            save = { state -> state.largeTitle?.let { listOf(it, state.subtitle.orEmpty()) }.orEmpty() },
            restore = { saved ->
                ColorRootTitleState(pinned).apply {
                    largeTitle = saved.getOrNull(0)
                    subtitle = saved.getOrNull(1)
                }
            },
        )
    }
    return rememberSaveable(title, page, pinned, saver = saver) { ColorRootTitleState(pinned) }
}

internal val LocalColorRootTitle = staticCompositionLocalOf<ColorRootTitleState?> { null }

@Composable
internal fun ColorRootTitlePlaceholder(
    owner: ColorRootTitleState, title: String, subtitle: String?, modifier: Modifier,
) {
    SideEffect {
        owner.largeTitle = title
        owner.subtitle = subtitle
    }
    val height = if (owner.pinned) TopAppBarDefaults.CollapsedHeight else owner.expandedHeight
    Spacer(modifier.fillMaxWidth().height(height))
}

/** bdFun 的列表自行消费滚动和状态栏留白；让 COUI 根据列表的实际位置测量、绘制标题。 */
@Composable
internal fun ColorRootTopBar(
    title: String,
    owner: ColorRootTitleState,
    pageState: TeakPageScrollState,
    onBack: (() -> Unit)?,
    slots: TeakRootBarSlots,
    glyphColor: Color?,
    searchTitle: String?,
    searchProgress: () -> Float,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val collapsed = TopAppBarDefaults.CollapsedHeight
    val defaultRange = with(density) { (TopAppBarDefaults.ExpandedHeight - collapsed).toPx() }
    val state = remember(owner, defaultRange) {
        TopAppBarState(-defaultRange, -pageState.titleOffsetPx.coerceIn(0f, defaultRange), 0f)
    }
    val behavior = COUIScrollBehavior(state, canScroll = { false }, followScroll = false)
    LaunchedEffect(pageState, state, owner) {
        snapshotFlow { pageState.titleOffsetPx to owner.expandedHeight }.collect { (offset, _) ->
            state.heightOffset = -offset.coerceAtLeast(0f)
        }
    }
    val pinned = owner.pinned || owner.largeTitle == null
    val search = searchTitle != null && searchProgress() >= 0.5f
    val windowHeight = with(density) { LocalWindowInfo.current.containerSize.height.toDp() }
    BoxWithConstraints(modifier.fillMaxWidth()) {
        val gutter = TopAppBarDefaults.horizontalPadding(maxWidth, windowHeight)
        // 材质高度随实际折叠和搜索进度连续变化。只变换前景，避免凝光和采样源一起缩放。
        Spacer(Modifier.fillMaxWidth().statusBarsPadding().layout { measurable, constraints ->
            val small = collapsed.roundToPx()
            val normal = if (pinned) small else {
                (owner.expandedHeight.roundToPx() + state.heightOffset).roundToInt().coerceAtLeast(small)
            }
            val progress = if (searchTitle == null) 0f else searchProgress()
            val height = (normal + (small - normal) * progress).roundToInt().coerceIn(constraints.minHeight, constraints.maxHeight)
            val spacer = measurable.measure(constraints.copy(minHeight = height, maxHeight = height))
            layout(spacer.width, height) { spacer.place(0, 0) }
        })
        ColorTopBarGlow {
            Box(Modifier.matchParentSize().wrapContentHeight(align = Alignment.Top, unbounded = true)
                .graphicsLayer {
                    val p = searchProgress()
                    if (search) {
                        translationY = SearchTitleRise.toPx() * (1f - p)
                        alpha = ((p - 0.5f) * 2f).coerceIn(0f, 1f)
                    } else {
                        scaleX = 1f - 0.1f * p
                        scaleY = scaleX
                        transformOrigin = TransformOrigin(0.5f, 0.35f)
                        val fade = if (searchTitle == null) p else 2f * p
                        alpha = (1f - fade).coerceIn(0f, 1f)
                    }
                }) {
                ColorRootForeground(
                    title = if (search) searchTitle.orEmpty() else title, owner = owner, pageState = pageState,
                    behavior = behavior, onBack = onBack, slots = slots, glyphColor = glyphColor,
                    pinned = pinned || search, search = search, gutter = gutter,
                )
            }
        }
    }
}

@Composable
private fun ColorRootForeground(
    title: String, owner: ColorRootTitleState, pageState: TeakPageScrollState, behavior: ScrollBehavior,
    onBack: (() -> Unit)?, slots: TeakRootBarSlots, glyphColor: Color?, pinned: Boolean, search: Boolean, gutter: Dp,
) {
    val density = LocalDensity.current
    val colors = COUITheme.colorScheme
    val collapsed = TopAppBarDefaults.CollapsedHeight
    var leadingWidth by remember { mutableIntStateOf(0) }
    var actionsWidth by remember { mutableIntStateOf(0) }
    val navigation: @Composable () -> Unit = {
        Row(Modifier.onSizeChanged { leadingWidth = it.width },
            horizontalArrangement = Arrangement.spacedBy(TopAppBarDefaults.ActionItemSpacing),
            verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) CouiToolbarBackButton(onBack, glyphColor ?: colors.labelPrimary)
            if (!search) slots.leading(this)
        }
    }
    val actions: @Composable RowScope.() -> Unit = {
        Row(Modifier.onSizeChanged { actionsWidth = it.width },
            horizontalArrangement = Arrangement.spacedBy(TopAppBarDefaults.ActionItemSpacing),
            verticalAlignment = Alignment.CenterVertically) {
            if (!search) slots.actions(this)
        }
    }
    // 材质在绘制原生标题和操作之前注册，按钮读取凝光合成后的前景采样。
    val materialProgress = remember { mutableFloatStateOf(1f) }
    CompositionLocalProvider(
        LocalTeakTopOverlayRevealed provides true,
        LocalProgressiveTopBarMaterialHosted provides true,
        LocalTopBarButtonMaterialProgress provides materialProgress,
    ) {
        if (pinned) {
            SmallTopAppBar(
                title = title,
                subtitle = if (search) "" else owner.subtitle.orEmpty(),
                color = Color.Transparent, showDivider = false,
                navigationIcon = navigation, actions = actions,
            )
        } else {
            TopAppBar(
                title = title, largeTitle = owner.largeTitle ?: title, subtitle = owner.subtitle.orEmpty(),
                color = Color.Transparent, showDivider = false, scrollBehavior = behavior,
                navigationIcon = navigation, actions = actions,
                modifier = Modifier.onSizeChanged {
                    // COUI 在测量时按副标题和系统字号求出折叠行程；列表只保留展开时的占位。
                    owner.expandedHeight = with(density) { collapsed + (-behavior.state.heightOffsetLimit).roundToInt().toDp() }
                },
            )
        }
    }
    ColorTopBarHitArea(
        pageState = pageState,
        start = if (leadingWidth > 0) gutter + with(density) { leadingWidth.toDp() } else 0.dp,
        end = if (actionsWidth > 0) gutter + with(density) { actionsWidth.toDp() } else 0.dp,
        center = if (search) null else slots.center,
    )
}

/** 原生栏会消费空白点击，先避开两侧操作，再把居中控件放在回顶热区之前。 */
@Composable
private fun ColorTopBarHitArea(
    pageState: TeakPageScrollState, start: Dp, end: Dp, center: (@Composable BoxScope.() -> Unit)?,
) {
    val collapsed = TopAppBarDefaults.CollapsedHeight
    val horizontalInsets = WindowInsets.displayCutout.union(WindowInsets.navigationBars).only(WindowInsetsSides.Horizontal)
    TeakTopBarScrollToTop(
        pageState, Modifier.windowInsetsPadding(horizontalInsets).padding(start = start, end = end),
        belowStatusBar = collapsed, requireStatusBar = false,
    )
    if (center != null) {
        Box(Modifier.fillMaxWidth().windowInsetsPadding(horizontalInsets).statusBarsPadding().height(collapsed),
            contentAlignment = Alignment.Center) {
            Box(content = center)
        }
    }
}
