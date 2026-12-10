// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastCoerceIn
import androidx.compose.ui.util.fastRoundToInt
import androidx.compose.ui.util.lerp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.shadow.InnerShadow
import com.kyant.backdrop.shadow.Shadow
import com.kyant.shapes.RoundedCornerStyle
import com.aritxonly.teakui.origin.originTabPosition
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.unit.Dp
import com.kyant.shapes.Capsule
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.sign

@Composable
internal fun LiquidBottomTabs(
    selectedTabIndex: Int,
    onTabSelected: (index: Int) -> Boolean,
    backdrop: Backdrop,
    tabsCount: Int,
    accentColor: Color,
    isLightTheme: Boolean,
    refractionEnabled: Boolean,
    height: Dp,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    val edge = originEdgeHighlight(isLightTheme)
    val containerColor = if (isLightTheme) Color(0xFFFAFAFA).copy(alpha = .48f)
        else Color(0xFF121212).copy(alpha = .48f)
    val restingSelection = if (isLightTheme) Color.Black.copy(alpha = .11f)
        else Color.White.copy(alpha = .10f)
    val railRefraction = if (isLightTheme) 26.dp else 21.dp
    val lensRefraction = if (isLightTheme) 8.dp else 6.dp

    val currentSelect by rememberUpdatedState(onTabSelected)
    val currentSelected by rememberUpdatedState(selectedTabIndex)
    val tabsBackdrop = rememberLayerBackdrop()

    BoxWithConstraints(
        modifier,
        contentAlignment = Alignment.CenterStart
    ) {
        val density = LocalDensity.current
        val tabWidth = with(density) {
            (constraints.maxWidth.toFloat() - 8f.dp.toPx()).coerceAtLeast(1f) / tabsCount
        }

        val offsetAnimation = remember { Animatable(0f) }
        val panelOffset by remember(density, constraints.maxWidth) {
            derivedStateOf {
                val fraction = (offsetAnimation.value / constraints.maxWidth.coerceAtLeast(1)).fastCoerceIn(-1f, 1f)
                with(density) {
                    4f.dp.toPx() * fraction.sign * EaseOut.transform(abs(fraction))
                }
            }
        }

        val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
        val animationScope = rememberCoroutineScope()
        var committedDragIndex by remember(tabsCount) { mutableIntStateOf(-1) }
        val dampedDragAnimation = remember(animationScope, tabsCount, tabWidth, isLtr) {
            DampedDragAnimation(
                animationScope = animationScope,
                initialValue = selectedTabIndex.toFloat(),
                valueRange = 0f..(tabsCount - 1).toFloat(),
                visibilityThreshold = 0.001f,
                initialScale = 1f,
                pressedScale = 78f / 56f,
                onDragStarted = {},
                onDragStopped = { cancelled ->
                    val targetIndex = targetValue.fastRoundToInt().fastCoerceIn(0, tabsCount - 1)
                    val selectionChanged = !cancelled && currentSelected != targetIndex
                    if (selectionChanged) committedDragIndex = targetIndex
                    val accepted = !cancelled && currentSelect(targetIndex)
                    if (!accepted) committedDragIndex = -1
                    animateToValue(if (accepted) targetIndex.toFloat() else currentSelected.toFloat())
                    animationScope.launch {
                        offsetAnimation.animateTo(
                            0f,
                            spring(1f, 300f, 0.5f)
                        )
                    }
                },
                onDrag = { _, dragAmount ->
                    updateValue(
                        originTabPosition(
                            ((if (isLtr) targetValue else tabsCount - 1f - targetValue) + .5f) * tabWidth + dragAmount.x,
                            tabWidth * tabsCount, tabsCount, !isLtr
                        )
                    )
                    animationScope.launch {
                        offsetAnimation.snapTo(offsetAnimation.value + dragAmount.x)
                    }
                }
            )
        }
        LaunchedEffect(selectedTabIndex, dampedDragAnimation) {
            if (committedDragIndex != selectedTabIndex && dampedDragAnimation.targetValue != selectedTabIndex.toFloat()) {
                dampedDragAnimation.animateTapTo(selectedTabIndex.toFloat())
            }
            committedDragIndex = -1
        }

        val interactiveHighlight = remember(dampedDragAnimation, isLtr, tabWidth) {
            InteractiveHighlight(
                animationScope = animationScope,
                position = { size, offset ->
                    Offset(
                        if (isLtr) (dampedDragAnimation.value + 0.5f) * tabWidth + panelOffset
                        else size.width - (dampedDragAnimation.value + 0.5f) * tabWidth + panelOffset,
                        size.height / 2f
                    )
                }
            )
        }

        Row(
            Modifier
                .graphicsLayer {
                    translationX = panelOffset
                }
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { Capsule(RoundedCornerStyle.Continuous) },
                    effects = {
                        if (isLightTheme) vibrancy()
                        blur(5.dp.toPx())
                        if (refractionEnabled) lens(24.dp.toPx(), railRefraction.toPx())
                    },
                    highlight = { edge },
                    shadow = { Shadow(radius = 16.dp, alpha = if (isLightTheme) .40f else .32f) },
                    layerBlock = {
                        val progress = dampedDragAnimation.pressProgress
                        val scale = lerp(1f, 1f + 16f.dp.toPx() / size.width, progress)
                        scaleX = scale
                        scaleY = scale
                    },
                    onDrawSurface = { drawRect(containerColor) }
                )
                .then(interactiveHighlight.modifier)
                .height(height)
                .fillMaxWidth()
                .padding(4f.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )

        CompositionLocalProvider(
            LocalLiquidBottomTabScale provides {
                lerp(1f, 1.2f, dampedDragAnimation.pressProgress)
            }
        ) {
            Row(
                Modifier
                    .clearAndSetSemantics {}
                    .alpha(0f)
                    .layerBackdrop(tabsBackdrop)
                    .graphicsLayer {
                        translationX = panelOffset
                    }
                    .drawBackdrop(
                        backdrop = backdrop,
                        shape = { Capsule(RoundedCornerStyle.Continuous) },
                        effects = {
                            val progress = dampedDragAnimation.pressProgress
                            if (isLightTheme) vibrancy()
                            blur(5.dp.toPx())
                            if (refractionEnabled) lens(
                                24f.dp.toPx() * progress,
                                railRefraction.toPx() * progress
                            )
                        },
                        highlight = {
                            val progress = dampedDragAnimation.pressProgress
                            edge.copy(alpha = edge.alpha * progress)
                        },
                        onDrawSurface = {
                            drawRect(containerColor)
                            // 选中底色进入透镜采样层，在主题色图标与文字的下方。
                            drawRect(restingSelection, alpha = 1f - dampedDragAnimation.pressProgress)
                        }
                    )
                    .then(interactiveHighlight.modifier)
                    .height(height - 8.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 4f.dp)
                    .graphicsLayer(colorFilter = ColorFilter.tint(accentColor)),
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }

        Box(
            Modifier
                .padding(horizontal = 4f.dp)
                .graphicsLayer {
                    translationX =
                        if (isLtr) dampedDragAnimation.value * tabWidth + panelOffset
                        else -dampedDragAnimation.value * tabWidth + panelOffset
                }
                .then(interactiveHighlight.gestureModifier)
                .then(dampedDragAnimation.modifier)
                .drawBackdrop(
                    backdrop = rememberCombinedBackdrop(backdrop, tabsBackdrop),
                    shape = { Capsule(RoundedCornerStyle.Continuous) },
                    effects = {
                        val progress = dampedDragAnimation.pressProgress
                        if (refractionEnabled) lens(
                            8f.dp.toPx() * progress,
                            lensRefraction.toPx() * progress,
                            chromaticAberration = true
                        )
                    },
                    highlight = {
                        val progress = dampedDragAnimation.pressProgress
                        edge.copy(alpha = edge.alpha * progress)
                    },
                    shadow = {
                        val progress = dampedDragAnimation.pressProgress
                        Shadow(alpha = .32f * progress)
                    },
                    innerShadow = {
                        val progress = dampedDragAnimation.pressProgress
                        InnerShadow(
                            radius = 8f.dp * progress,
                            alpha = .56f * progress
                        )
                    },
                    layerBlock = {
                        // 透镜静止时略宽于单格，按下沿横向展开，竖向保持贴近轨道。
                        val tap = dampedDragAnimation.tapDeformation
                        scaleX = dampedDragAnimation.scaleX * lerp(1.06f, 1.35f, tap)
                        scaleY = lerp(1f, dampedDragAnimation.scaleY, .67f) * lerp(1f, .73f, tap)
                        // 拖动的末帧速度可能晚于释放回调，静止时应恢复到单个 Tab 的宽度。
                        val velocity = dampedDragAnimation.velocity * dampedDragAnimation.pressProgress / 10f
                        scaleX /= 1f - (velocity * 0.75f).fastCoerceIn(-0.2f, 0.2f)
                        scaleY *= 1f - (velocity * 0.25f).fastCoerceIn(-0.2f, 0.2f)
                    },
                    onDrawSurface = {
                        val progress = dampedDragAnimation.pressProgress
                        drawRect(Color.Black.copy(alpha = 0.03f * progress))
                    }
                )
                .height(height - 8.dp)
                .fillMaxWidth(1f / tabsCount)
        )
    }
}
