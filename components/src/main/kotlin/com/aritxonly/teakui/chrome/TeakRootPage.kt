package com.aritxonly.teakui.chrome

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

/** 固定顶栏与其前景插槽。 */
class TeakRootBar(
    val title: String?, val onBack: () -> Unit,
    val show: Boolean = true, val showBack: Boolean = true, val backRevealed: Boolean? = null,
    val titleAlwaysVisible: Boolean = false, val blurFraction: Float = 1f,
    val materialProgress: Float? = null, val glyphColor: Color? = null,
    val slots: TeakRootBarSlots = TeakRootBarSlots(),
)

class TeakRootBarSlots(
    val leading: @Composable RowScope.() -> Unit = {},
    val center: @Composable BoxScope.() -> Unit = {},
    val actions: @Composable RowScope.() -> Unit = {},
)

/** 页面搜索切换的原始动画参数。 */
class TeakRootTransition(
    val progress: Float = 0f, val alpha: Float = 1f, val blur: Float = 0f,
    val topBarAlpha: Float = 1f, val searchTitle: String? = null, val searchTitleProgress: Float = 0f,
)

class TeakRootOverlays(
    val content: @Composable BoxScope.() -> Unit = {},
    val menu: @Composable BoxScope.() -> Unit = {},
    val top: @Composable BoxScope.() -> Unit = {},
)

/** 保持正文录层和各浮层的绘制次序，让业务页面共享同一根页面契约。 */
@Composable
fun TeakRootPage(
    bar: TeakRootBar, transition: TeakRootTransition, overlays: TeakRootOverlays,
    pageState: TeakPageScrollState, contentModifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.background, limitContentWidth: Boolean = true,
    modifier: Modifier = Modifier, content: @Composable () -> Unit,
) {
    TeakPageScaffold(
        title = bar.title, onBack = bar.onBack, modifier = modifier, pageState = pageState,
        backRevealed = bar.backRevealed, showBackButton = bar.showBack, backgroundColor = backgroundColor,
        contentModifier = contentModifier, limitContentWidth = limitContentWidth, showTopBar = bar.show,
        topBarLeading = bar.slots.leading, topBarCenter = bar.slots.center, topBarActions = bar.slots.actions,
        topBarGlyphColor = bar.glyphColor, overlay = overlays.content, menuOverlay = overlays.menu,
        topOverlay = overlays.top, underlayProgress = transition.progress, underlayAlpha = transition.alpha,
        underlayBlurProgress = transition.blur, topBarAlpha = transition.topBarAlpha,
        titleAlwaysVisible = bar.titleAlwaysVisible, barBlurFraction = bar.blurFraction,
        topBarMaterialProgress = bar.materialProgress, searchTitle = transition.searchTitle,
        searchTitleProgress = transition.searchTitleProgress, content = content,
    )
}
