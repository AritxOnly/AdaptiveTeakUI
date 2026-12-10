// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.input.pointer.pointerInput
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
import kotlin.math.abs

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
    val refractionAmount = if (isLightTheme) 32.dp else 19.dp
    val containerColor =
        if (isLightTheme) Color(0xFFF8F8F8).copy(.69f)
        else Color(0xFF191919).copy(.68f)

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

        val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
        val animationScope = rememberCoroutineScope()
        val dampedDragAnimation = remember(animationScope, tabsCount) {
            DampedDragAnimation(animationScope, selectedTabIndex.toFloat())
        }
        LaunchedEffect(selectedTabIndex, dampedDragAnimation) {
            if (dampedDragAnimation.targetValue != selectedTabIndex.toFloat()) {
                dampedDragAnimation.settle(selectedTabIndex.toFloat())
            }
        }

        val interactiveHighlight = remember(dampedDragAnimation, isLtr, tabWidth) {
            InteractiveHighlight(
                animationScope = animationScope,
                position = { size, offset ->
                    Offset(
                        if (isLtr) (dampedDragAnimation.value + 0.5f) * tabWidth
                        else size.width - (dampedDragAnimation.value + 0.5f) * tabWidth,
                        size.height / 2f
                    )
                }
            )
        }

        Row(
            Modifier
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { Capsule(RoundedCornerStyle.Continuous) },
                    effects = {
                        if (isLightTheme) vibrancy()
                        blur(5.dp.toPx())
                        if (refractionEnabled) lens(24.dp.toPx(), refractionAmount.toPx(), depthEffect = true)
                    },
                    highlight = { edge },
                    shadow = { null },
                    layerBlock = {
                        val progress = dampedDragAnimation.pressProgress
                        val scale = lerp(1f, 1f + 3.dp.toPx() / size.width, progress)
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
                lerp(1f, 1.12f, dampedDragAnimation.pressProgress)
            }
        ) {
            Row(
                Modifier
                    .clearAndSetSemantics {}
                    .alpha(0f)
                    .layerBackdrop(tabsBackdrop)
                    .drawBackdrop(
                        backdrop = backdrop,
                        shape = { Capsule(RoundedCornerStyle.Continuous) },
                        effects = {
                            val progress = dampedDragAnimation.pressProgress
                            if (isLightTheme) vibrancy()
                            blur(5.dp.toPx())
                            if (refractionEnabled) lens(
                                24f.dp.toPx() * progress,
                                refractionAmount.toPx() * progress, depthEffect = true
                            )
                        },
                        highlight = {
                            val progress = dampedDragAnimation.pressProgress
                            edge.copy(alpha = edge.alpha * progress)
                        },
                        onDrawSurface = {
                            drawRect(containerColor)
                            // 灰色只压在选中底片上，图标与文字保留调用方的强调色。
                            val shade = if (isLightTheme) Color.Black.copy(alpha = .14f) else Color.White.copy(alpha = .10f)
                            drawRect(shade, alpha = 1f - dampedDragAnimation.pressProgress)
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
                        if (isLtr) dampedDragAnimation.value * tabWidth
                        else -dampedDragAnimation.value * tabWidth
                }
                .drawBackdrop(
                    backdrop = rememberCombinedBackdrop(backdrop, tabsBackdrop),
                    shape = { Capsule(RoundedCornerStyle.Continuous) },
                    effects = {
                        val progress = dampedDragAnimation.pressProgress
                        if (refractionEnabled) lens(
                            8f.dp.toPx() * progress,
                            (if (isLightTheme) 10.dp else 7.dp).toPx() * progress,
                            depthEffect = true,
                            chromaticAberration = true
                        )
                    },
                    highlight = {
                        val progress = dampedDragAnimation.pressProgress
                        edge.copy(alpha = edge.alpha * progress)
                    },
                    shadow = {
                        val progress = dampedDragAnimation.pressProgress
                        Shadow(alpha = .26f * progress)
                    },
                    innerShadow = {
                        val progress = dampedDragAnimation.pressProgress
                        InnerShadow(
                            radius = 8f.dp * progress,
                            alpha = .45f * progress
                        )
                    },
                    layerBlock = {
                        scaleX = dampedDragAnimation.scaleX
                        scaleY = dampedDragAnimation.scaleY
                    },
                    onDrawSurface = {
                        val progress = dampedDragAnimation.pressProgress
                        drawRect(Color.Black.copy(alpha = 0.03f * progress))
                    }
                )
                .height(height - 8.dp)
                .fillMaxWidth(1f / tabsCount)
        )
        // 触摸层的坐标固定在整个栏上，透镜的平移和拉伸不会改变下一帧的手指坐标。
        Box(Modifier.matchParentSize().then(interactiveHighlight.gestureModifier)
            .pointerInput(dampedDragAnimation, tabWidth, isLtr) {
                val inset = 4.dp.toPx()
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    fun indexAt(x: Float) = originTabPosition(x - inset, tabWidth * tabsCount, tabsCount, !isLtr)
                    val start = indexAt(down.position.x)
                    var dragging = false
                    var committed = false
                    dampedDragAnimation.press()
                    try {
                        while (true) {
                            val event = awaitPointerEvent()
                            val finger = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (finger.isConsumed || event.changes.any { it.id != down.id && it.pressed }) break
                            val distance = finger.position - down.position
                            if (!dragging && abs(distance.y) > viewConfiguration.touchSlop && abs(distance.y) > abs(distance.x)) break
                            if (abs(distance.x) > viewConfiguration.touchSlop) dragging = true
                            val target = indexAt(finger.position.x)
                            if (!finger.pressed) {
                                val targetIndex = (if (dragging) target else start).fastRoundToInt()
                                finger.consume()
                                val accepted = currentSelect(targetIndex)
                                dampedDragAnimation.settle(if (accepted) targetIndex.toFloat() else currentSelected.toFloat())
                                committed = true
                                break
                            }
                            if (dragging) {
                                finger.consume()
                                dampedDragAnimation.follow(target)
                            }
                        }
                    } finally {
                        if (!committed) dampedDragAnimation.settle(currentSelected.toFloat())
                    }
                }
            })
    }
}
