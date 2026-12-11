// Copyright 2026, compose-coui-ui contributors
// SPDX-License-Identifier: Apache-2.0
@file:OptIn(ExperimentalScrollBarApi::class)

package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.aritxonly.teakui.chrome.TeakScrollContainer
import io.github.suqi8.coui.kmp.basic.COUIScrollBehavior
import io.github.suqi8.coui.kmp.basic.FabPosition
import io.github.suqi8.coui.kmp.basic.Icon
import androidx.compose.foundation.shape.CircleShape
import io.github.suqi8.coui.kmp.basic.IconButton
import io.github.suqi8.coui.kmp.basic.Scaffold
import io.github.suqi8.coui.kmp.basic.ScrollBehavior
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar
import io.github.suqi8.coui.kmp.basic.SnackbarHost
import io.github.suqi8.coui.kmp.basic.SnackbarHostState
import io.github.suqi8.coui.kmp.basic.ToolbarPosition
import io.github.suqi8.coui.kmp.basic.TopAppBar
import io.github.suqi8.coui.kmp.basic.TopAppBarDefaults
import io.github.suqi8.coui.kmp.basic.TopAppBarSearchState
import io.github.suqi8.coui.kmp.basic.VerticalScrollBar
import io.github.suqi8.coui.kmp.basic.glowScrollOffsetPx
import io.github.suqi8.coui.kmp.basic.rememberScrollBarAdapter
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.TopAppBarGlow
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.LocalPopupMaterialBlur
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.Back
import io.github.suqi8.coui.kmp.interfaces.ExperimentalScrollBarApi
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.utils.overScrollVertical
import io.github.suqi8.coui.kmp.utils.rememberCOUIFlingBehavior
import io.github.suqi8.coui.kmp.utils.scrollEndHaptic

private val LocalCouiListState = compositionLocalOf<LazyListState?> { null }
internal val LocalCouiPageHorizontalInset = compositionLocalOf { 0.dp }

/** The top bar layouts a [CouiPageScaffold] can use. */
enum class CouiTopBarStyle {
    /** A collapsing large title; with `wide = true` the pinned small bar of wide windows. */
    Large,

    /** Always the pinned small bar. */
    Small,

    /** The ColorOS Settings home bar: 116dp tall, 40sp title, 24dp / 18dp margins. */
    SettingsHome,
}

/** What page content needs to lay out under the page chrome. */
@Stable
class CouiPageContentScope(
    val contentPadding: PaddingValues,
    val scrollBehavior: ScrollBehavior,
    val backdrop: LayerBackdrop?,
)

/** The scroll modifiers every page list uses: scroll-end haptic, COUI over-scroll, top bar nested scroll. */
fun Modifier.couiPageScroll(scope: CouiPageContentScope): Modifier = this
    .scrollEndHaptic()
    .overScrollVertical()
    .nestedScroll(scope.scrollBehavior.nestedScrollConnection)
    .fillMaxHeight()

/** Whether the window is wide enough for the pinned small top bar: 840dp, or 600dp in landscape. */
@Composable
fun isWideWindow(): Boolean {
    val size = LocalWindowInfo.current.containerSize
    return with(LocalDensity.current) {
        val width = size.width.toDp()
        val height = size.height.toDp()
        width >= 840.dp || (width >= 600.dp && height < width)
    }
}

/**
 * A COUI page: top bar with the COUI 17 glow, the page recorded into [LocalPageBackdrop] (so
 * overlays blur it), and bar / FAB / toolbar slots that get the page as their material backdrop.
 */
@Composable
fun CouiPageScaffold(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    topBarStyle: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    topBarBottomContent: @Composable () -> Unit = {},
    topBarContainer: @Composable (topBar: @Composable () -> Unit) -> Unit = { topBar -> topBar() },
    topBarSearchState: TopAppBarSearchState? = null,
    snackbarHostState: SnackbarHostState? = null,
    bottomBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    floatingToolbar: @Composable () -> Unit = {},
    floatingToolbarPosition: ToolbarPosition = ToolbarPosition.BottomCenter,
    background: @Composable () -> Unit = {},
    content: @Composable (CouiPageContentScope) -> Unit,
) {
    val backdrop = rememberPageBackdrop()
    val scrollBehavior = COUIScrollBehavior()
    val materialBackdrop = rememberMaterialBackdropProvider(backdrop)
    val popupBlur = rememberPopupMaterialBlur(backdrop)
    Scaffold(
        modifier = modifier,
        topBar = {
            CompositionLocalProvider(LocalPageBackdrop provides backdrop) {
                CouiTopBarWithContainer(
                    title, scrollBehavior, backdrop, Modifier, subtitle, onBack, topBarStyle, wide,
                    actions, topBarSearchState, topBarBottomContent, topBarContainer,
                )
            }
        },
        // The slots sit outside the page recording, so their material can blur the page.
        bottomBar = {
            CompositionLocalProvider(
                LocalPageBackdrop provides backdrop,
                LocalMaterialBackdrop provides materialBackdrop,
            ) { bottomBar() }
        },
        floatingActionButton = {
            CompositionLocalProvider(
                LocalPageBackdrop provides backdrop,
                LocalMaterialBackdrop provides materialBackdrop,
            ) { floatingActionButton() }
        },
        floatingActionButtonPosition = floatingActionButtonPosition,
        floatingToolbar = {
            CompositionLocalProvider(
                LocalPageBackdrop provides backdrop,
                LocalMaterialBackdrop provides materialBackdrop,
            ) { floatingToolbar() }
        },
        floatingToolbarPosition = floatingToolbarPosition,
        snackbarHost = { if (snackbarHostState != null) SnackbarHost(state = snackbarHostState) },
    ) { innerPadding ->
        val navBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        // Read the scaffold padding while the list lays out, not here: reading it during
        // composition makes the list trail the collapsing top bar by one frame.
        val padding = remember(innerPadding, navBottom) { PageContentPadding(innerPadding, navBottom) }
        val scope = remember(padding, scrollBehavior, backdrop) {
            CouiPageContentScope(padding, scrollBehavior, backdrop)
        }
        Box(Modifier.fillMaxSize().then(if (backdrop != null) Modifier.layerBackdrop(backdrop) else Modifier)) {
            CompositionLocalProvider(
                LocalPageBackdrop provides backdrop,
                LocalPopupMaterialBlur provides popupBlur,
                LocalMaterialBackdrop provides null,
            ) {
                background()
                content(scope)
            }
        }
    }
}

/** The page content padding: the scaffold padding plus a 12dp top gap, read lazily. */
@Stable
private class PageContentPadding(
    private val innerPadding: PaddingValues,
    private val navBottom: Dp,
) : PaddingValues {
    override fun calculateLeftPadding(layoutDirection: LayoutDirection): Dp = innerPadding.calculateLeftPadding(layoutDirection)

    override fun calculateTopPadding(): Dp = innerPadding.calculateTopPadding() + 12.dp

    override fun calculateRightPadding(layoutDirection: LayoutDirection): Dp = innerPadding.calculateRightPadding(layoutDirection)

    override fun calculateBottomPadding(): Dp = max(innerPadding.calculateBottomPadding(), navBottom)
}

@Stable
private class PageHorizontalInsetPadding(
    private val inner: PaddingValues,
    private val inset: Dp,
) : PaddingValues {
    override fun calculateLeftPadding(layoutDirection: LayoutDirection): Dp =
        inner.calculateLeftPadding(layoutDirection) + inset

    override fun calculateRightPadding(layoutDirection: LayoutDirection): Dp =
        inner.calculateRightPadding(layoutDirection) + inset

    override fun calculateTopPadding(): Dp = inner.calculateTopPadding()
    override fun calculateBottomPadding(): Dp = inner.calculateBottomPadding()
}

/**
 * A [CouiPageScaffold] whose content is a lazy list with the page scroll behaviour and a scroll bar.
 *
 * @param wide Use the pinned small bar of wide windows, e.g. `wide = isWideWindow()`.
 * @param overlays Dialogs and bottom sheets of the page. They live here, beside the list, so they
 *   keep the page backdrop and are not disposed when a lazy item scrolls out of view.
 * @param edgeToEdgeContent Omit the page-level horizontal inset.
 * @param limitContentWidth Center the list in the shared wide-window viewport.
 */
@Composable
fun CouiPage(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    topBarStyle: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    topBarBottomContent: @Composable () -> Unit = {},
    snackbarHostState: SnackbarHostState? = null,
    bottomBar: @Composable () -> Unit = {},
    topBarContainer: @Composable (@Composable () -> Unit) -> Unit = { it() },
    listState: LazyListState = rememberLazyListState(),
    overlays: @Composable () -> Unit = {},
    background: @Composable () -> Unit = {},
    edgeToEdgeContent: Boolean = true,
    limitContentWidth: Boolean = true,
    content: LazyListScope.() -> Unit,
) {
    CouiPageScaffold(
        title = title,
        background = background,
        modifier = modifier,
        subtitle = subtitle,
        onBack = onBack,
        topBarStyle = topBarStyle,
        wide = wide,
        actions = actions,
        topBarBottomContent = topBarBottomContent,
        topBarContainer = { bar ->
            CompositionLocalProvider(LocalCouiListState provides listState) { topBarContainer(bar) }
        },
        snackbarHostState = snackbarHostState,
        bottomBar = bottomBar,
    ) { scope ->
        val horizontalInset = if (edgeToEdgeContent) 0.dp else 16.dp
        val padding = remember(scope.contentPadding, horizontalInset) {
            PageHorizontalInsetPadding(scope.contentPadding, horizontalInset)
        }
        // 侧边留白的手势也需要经过页面的 nested scroll，才能折叠和展开顶栏。
        Box(Modifier.fillMaxSize().couiPageScroll(scope)) {
            CompositionLocalProvider(LocalCouiPageHorizontalInset provides horizontalInset) {
                if (limitContentWidth) {
                    TeakScrollContainer(listState, Modifier.fillMaxSize()) {
                        CouiPageLazyList(listState, padding, content)
                    }
                } else CouiPageLazyList(listState, padding, content)
            }
            VerticalScrollBar(
                adapter = rememberScrollBarAdapter(listState),
                modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight(),
                trackPadding = scope.contentPadding,
            )
            overlays()
        }
    }
}

@Composable
private fun CouiPageLazyList(state: LazyListState, padding: PaddingValues, content: LazyListScope.() -> Unit) {
    LazyColumn(state = state, modifier = Modifier.fillMaxHeight(), contentPadding = padding,
        flingBehavior = rememberCOUIFlingBehavior()) {
        content()
        item(key = "coui_page_tail") { Spacer(Modifier.height(32.dp)) }
    }
}

/** 顶栏按钮与相邻的 Segment 共用前景采样和阴影，点击语义由 COUI 按钮提供。 */
@Composable
internal fun ColorToolbarButton(onClick: () -> Unit, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    IconButton(onClick = onClick, modifier = modifier.then(colorSystemMaterial(CircleShape, interactive = true)), material = false) {
        content()
    }
}

/** ColorOS 标题栏的返回按钮，整颗按钮和图标共享一个可访问性名称。 */
@Composable
fun CouiToolbarBackButton(onBack: () -> Unit, tint: Color = COUITheme.colorScheme.labelPrimary) {
    ColorToolbarButton(onClick = onBack) {
        Icon(imageVector = COUIIcons.Back, contentDescription = "返回", tint = tint)
    }
}

/** The page top bar, with the COUI 17 condensed-light glow when the page is recorded into [backdrop]. */
@Composable
fun CouiPageTopBar(
    title: String,
    scrollBehavior: ScrollBehavior,
    backdrop: LayerBackdrop?,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    style: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    searchState: TopAppBarSearchState? = null,
    bottomContent: @Composable () -> Unit = {},
) {
    CouiTopBarWithContainer(title, scrollBehavior, backdrop, modifier, subtitle, onBack, style,
        wide, actions, searchState, bottomContent) { bar -> bar() }
}

@Composable
private fun CouiTopBarWithContainer(
    title: String,
    scrollBehavior: ScrollBehavior,
    backdrop: LayerBackdrop?,
    modifier: Modifier,
    subtitle: String,
    onBack: (() -> Unit)?,
    style: CouiTopBarStyle,
    wide: Boolean,
    actions: @Composable RowScope.() -> Unit,
    searchState: TopAppBarSearchState?,
    bottomContent: @Composable () -> Unit,
    container: @Composable (@Composable () -> Unit) -> Unit,
) {
    val colors = COUITheme.colorScheme
    val glowBackdrop = if (backdrop != null) rememberColorOverlayBackdrop() else null
    val foregroundBackdrop = rememberMaterialBackdropProvider(rememberCombinedColorBackdrop(backdrop, glowBackdrop))
    // A transparent bar with a glow suppresses the divider like COUI 17; a null glow keeps a solid bar.
    val barColor = if (backdrop != null) Color.Transparent else colors.backgroundWithCard
    val glow: (@Composable BoxScope.() -> Unit)? = if (backdrop != null) {
        {
            Box(Modifier.fillMaxSize().then(if (glowBackdrop != null) Modifier.layerBackdrop(glowBackdrop) else Modifier)) {
                TopAppBarGlow(
                    backdrop = backdrop,
                    scrollOffsetPx = if (style == CouiTopBarStyle.Small || (wide && style == CouiTopBarStyle.Large))
                        pinnedGlowOffsetPx(scrollBehavior) else scrollBehavior.glowScrollOffsetPx(),
                    isDark = colors.isDark,
                    baseColor = colors.backgroundWithCard,
                    enabled = true,
                )
            }
        }
    } else {
        null
    }
    val navigationIcon: @Composable () -> Unit = {
        if (onBack != null) {
            CouiToolbarBackButton(onBack)
        }
    }
    CompositionLocalProvider(LocalMaterialBackdrop provides foregroundBackdrop) {
        // 叠加在原生顶栏上的分段与按钮也需要读取凝光之后的画面。
        container {
            if (style == CouiTopBarStyle.Small || (wide && style == CouiTopBarStyle.Large)) {
                SmallTopAppBar(
                    title = title,
                    modifier = modifier,
                    subtitle = subtitle,
                    color = barColor,
                    scrollBehavior = scrollBehavior,
                    glow = glow,
                    navigationIcon = navigationIcon,
                    actions = actions,
                    bottomContent = bottomContent,
                )
            } else {
                // The settings home bar keeps the default title morph, so the small title stays pinned.
                val home = style == CouiTopBarStyle.SettingsHome
                TopAppBar(
                    title = title,
                    modifier = modifier,
                    subtitle = subtitle,
                    color = barColor,
                    scrollBehavior = scrollBehavior,
                    expandedHeight = if (home) 116.dp else TopAppBarDefaults.ExpandedHeight,
                    largeTitleFontSize = if (home) 40.sp else TopAppBarDefaults.largeTitleFontSize(),
                    titlePadding = if (home) 24.dp else Dp.Unspecified,
                    largeTitleBottomMargin = if (home) 18.dp else Dp.Unspecified,
                    glow = glow,
                    navigationIcon = navigationIcon,
                    actions = actions,
                    searchState = searchState,
                    bottomContent = bottomContent,
                )
            }
        }
    }
}

// 固定栏不折叠。直接读取列表位置，跳转、恢复、切换分段和手势滚动都能得到同一凝光强度。
@Composable
private fun pinnedGlowOffsetPx(behavior: ScrollBehavior): Float {
    val list = LocalCouiListState.current ?: return behavior.glowScrollOffsetPx()
    val threshold = with(LocalDensity.current) {
        io.github.suqi8.coui.kmp.blur.TopAppBarGlowDefaults.AlphaScrollThreshold.toPx()
    }
    return remember(list, threshold) {
        derivedStateOf {
            if (list.firstVisibleItemIndex > 0) threshold
            else list.firstVisibleItemScrollOffset.toFloat().coerceAtMost(threshold)
        }
    }.value
}
