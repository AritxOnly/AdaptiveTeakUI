// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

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
import androidx.compose.ui.unit.lerp as lerpDp
import androidx.compose.ui.util.fastCoerceIn
import androidx.compose.ui.util.fastRoundToInt
import androidx.compose.ui.util.lerp
import com.aritxonly.teakui.material.originGlassWhiteOverlay
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.lens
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
    onTabClick: (index: Int) -> Unit,
    onTabSelected: (index: Int) -> Boolean,
    backdrop: Backdrop,
    tabsCount: Int,
    accentColor: Color,
    isLightTheme: Boolean,
    containerColor: Color,
    refractionEnabled: Boolean,
    height: Dp,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    val glassEdge = originEdgeHighlight(isLightTheme)
    val dragEdgeWidth = if (isLightTheme) 2.dp else 1.55.dp
    val dragEdgeAlpha = if (isLightTheme) 1f else .48f
    val whiteOverlay = originGlassWhiteOverlay(isLightTheme)
    val railShadow = originLiquidShadow(isLightTheme)

    val currentTap by rememberUpdatedState(onTabClick)
    val currentSelect by rememberUpdatedState(onTabSelected)
    val currentSelected by rememberUpdatedState(selectedTabIndex)
    val tabsBackdrop = rememberLayerBackdrop()

    BoxWithConstraints(
        modifier,
        contentAlignment = Alignment.CenterStart
    ) {
        val density = LocalDensity.current
        val tabWidth = with(density) {
            (constraints.maxWidth.toFloat() - 8f.dp.toPx()) / tabsCount
        }

        val offsetAnimation = remember { Animatable(0f) }
        val panelOffset by remember(density, constraints.maxWidth) {
            derivedStateOf {
                val fraction = (offsetAnimation.value / constraints.maxWidth).fastCoerceIn(-1f, 1f)
                with(density) {
                    4f.dp.toPx() * fraction.sign * EaseOut.transform(abs(fraction))
                }
            }
        }

        val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
        val animationScope = rememberCoroutineScope()
        val dampedDragAnimation = remember(animationScope, tabsCount, tabWidth, isLtr) {
            DampedDragAnimation(
                animationScope = animationScope,
                initialValue = selectedTabIndex.toFloat(),
                valueRange = 0f..(tabsCount - 1).toFloat(),
                visibilityThreshold = 0.001f,
                initialScale = 1f,
                pressedScale = 78f / 56f,
                onTap = { position, lensPosition ->
                    // 回弹中的透镜也能命中；按手指落点计算轨道标签。
                    val fraction = position.x / tabWidth
                    val tab = lensPosition + (if (isLtr) fraction else 1f - fraction) - .5f
                    currentTap(tab.fastRoundToInt().fastCoerceIn(0, tabsCount - 1))
                },
                onDragStopped = { cancelled ->
                    val targetIndex = targetValue.fastRoundToInt().fastCoerceIn(0, tabsCount - 1)
                    val accepted = !cancelled && currentSelect(targetIndex)
                    settleDragAt(if (accepted) targetIndex.toFloat() else currentSelected.toFloat())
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
            dampedDragAnimation.selectTab(selectedTabIndex.toFloat())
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
                    effects = { originGlassOptics(isLightTheme, 8.dp, refractionEnabled) },
                    highlight = { glassEdge },
                    shadow = { railShadow },
                    layerBlock = {
                        val progress = dampedDragAnimation.pressProgress
                        val scale = lerp(1f, 1f + 16f.dp.toPx() / size.width, progress)
                        scaleX = scale
                        scaleY = scale
                    },
                    onDrawSurface = {
                        drawRect(containerColor)
                        drawRect(whiteOverlay)
                    }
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
                            originGlassOptics(isLightTheme, 8.dp, refractionEnabled, dampedDragAnimation.pressProgress)
                        },
                        highlight = {
                            val progress = dampedDragAnimation.pressProgress
                            glassEdge.copy(alpha = glassEdge.alpha * progress)
                        },
                        shadow = null,
                        onDrawSurface = {
                            drawRect(containerColor)
                            drawRect(whiteOverlay)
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
                        else size.width - (dampedDragAnimation.value + 1f) * tabWidth + panelOffset
                }
                .then(interactiveHighlight.gestureModifier)
                .then(dampedDragAnimation.modifier)
                .drawBackdrop(
                    backdrop = rememberCombinedBackdrop(backdrop, tabsBackdrop),
                    shape = { Capsule(RoundedCornerStyle.Continuous) },
                    effects = {
                        val progress = maxOf(dampedDragAnimation.pressProgress, dampedDragAnimation.tapRefraction)
                        if (refractionEnabled) lens(
                            6f.dp.toPx() * progress,
                            5.5f.dp.toPx() * progress,
                            chromaticAberration = true
                        )
                    },
                    highlight = {
                        val drag = dampedDragAnimation.pressProgress.coerceIn(0f, 1f)
                        val progress = maxOf(drag, dampedDragAnimation.tapRefraction)
                        // 静止时保留柔和轮廓，透镜抬起时加厚并随回弹恢复。
                        glassEdge.copy(
                            width = lerpDp(glassEdge.width, dragEdgeWidth, drag),
                            alpha = lerp(glassEdge.alpha, dragEdgeAlpha, drag) * lerp(.18f, 1f, progress),
                        )
                    },
                    shadow = {
                        val progress = dampedDragAnimation.pressProgress
                        Shadow(alpha = progress)
                    },
                    innerShadow = {
                        val progress = dampedDragAnimation.pressProgress
                        InnerShadow(
                            radius = 8f.dp * progress,
                            alpha = progress
                        )
                    },
                    layerBlock = {
                        val tapCompression = dampedDragAnimation.tapShrink
                        val tapStretch = (abs(dampedDragAnimation.tapVelocity) * .042f).coerceAtMost(.37f)
                        scaleX = dampedDragAnimation.scaleX * (1f - .15f * tapCompression + tapStretch)
                        scaleY = dampedDragAnimation.scaleY * (1f - .19f * tapCompression)
                        // 拖动的末帧速度可能晚于释放回调，静止时应恢复到单个 Tab 的宽度。
                        val velocity = dampedDragAnimation.velocity * dampedDragAnimation.pressProgress / 10f
                        scaleX /= 1f - (velocity * 0.75f).fastCoerceIn(-0.2f, 0.2f)
                        scaleY *= 1f - (velocity * 0.25f).fastCoerceIn(-0.2f, 0.2f)
                    },
                    onDrawSurface = {
                        val progress = dampedDragAnimation.pressProgress
                        drawRect(
                            if (isLightTheme) Color.Black.copy(0.1f)
                            else Color.White.copy(0.1f),
                            alpha = 1f - progress
                        )
                        drawRect(Color.Black.copy(alpha = 0.03f * progress))
                    }
                )
                .height(height - 8.dp)
                .fillMaxWidth(1f / tabsCount)
        )
    }
}
