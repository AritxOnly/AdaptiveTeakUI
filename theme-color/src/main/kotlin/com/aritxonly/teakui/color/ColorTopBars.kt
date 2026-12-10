package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.aritxonly.teakui.adapter.ThemeImplementation
import com.aritxonly.teakui.adapter.TopBarRenderer
import com.aritxonly.teakui.chrome.LocalProgressiveTopBarMaterialHosted
import com.aritxonly.teakui.chrome.TeakPageScrollState
import com.aritxonly.teakui.chrome.TeakRootBar
import com.aritxonly.teakui.chrome.TeakRootTransition
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar
import io.github.suqi8.coui.kmp.basic.TopAppBarDefaults

@OptIn(ThemeImplementation::class)
internal object ColorTopBars : TopBarRenderer {
    override val toolMaterialFollowsScroll = false

    @Composable override fun progressiveTopBarLayers() = rememberColorProgressiveTopBar()

    @Composable
    override fun BoxScope.OverlayTopBarMaterial(
        baseColor: Color?, dark: Boolean?, fallback: @Composable BoxScope.() -> Unit,
        content: @Composable BoxScope.() -> Unit,
    ) {
        if (LocalProgressiveTopBarMaterialHosted.current) content()
        else ColorTopBarGlow(baseColor, dark, content = content)
    }

    @Composable
    override fun ProvideTopBar(title: String?, pageState: TeakPageScrollState, pinned: Boolean, content: @Composable () -> Unit) {
        val owner = title?.let { rememberColorRootTitleState(it, pageState, pinned) }
        CompositionLocalProvider(LocalColorRootTitle provides owner, content = content)
    }

    @Composable
    override fun TitlePlaceholder(title: String, subtitle: String?, modifier: Modifier): Boolean {
        val owner = LocalColorRootTitle.current ?: return false
        ColorRootTitlePlaceholder(owner, title, subtitle, modifier)
        return true
    }

    @Composable
    override fun TopBar(bar: TeakRootBar, pageState: TeakPageScrollState, transition: TeakRootTransition, modifier: Modifier) {
        if (!bar.show) return
        val title = bar.title.orEmpty()
        val owner = LocalColorRootTitle.current ?: rememberColorRootTitleState(title, pageState, pinned = true)
        ColorRootTopBar(title, owner, pageState, bar.onBack.takeIf { bar.showBack }, bar.slots, bar.glyphColor,
            transition.searchTitle, transition::searchProgress, modifier)
    }

    @Composable
    override fun ActionTopBar(modifier: Modifier, actions: @Composable RowScope.() -> Unit) {
        SmallTopAppBar(title = "", modifier = modifier, color = Color.Transparent, showDivider = false, actions = actions)
    }

    @Composable
    override fun TopBarSurface(modifier: Modifier, content: @Composable BoxScope.() -> Unit) {
        Box(modifier) {
            if (LocalProgressiveTopBarMaterialHosted.current) content() else ColorTopBarGlow(content = content)
        }
    }

    @Composable
    override fun OverlayTitleInset(): Dp =
        WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + TopAppBarDefaults.CollapsedHeight

    @Composable
    override fun PinnedTopBarHeight(preferred: Dp): Dp = TopAppBarDefaults.CollapsedHeight
}
