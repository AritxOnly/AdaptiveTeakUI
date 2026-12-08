// 移植自 Deadliner 的 ImmersiveTextTabRow，保留首页指示器、材质渐变与点击反馈。
package com.aritxonly.teak.common.navigation

import com.aritxonly.teak.common.material.DefaultClickFeedback
import androidx.compose.runtime.getValue
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aritxonly.teak.common.material.TeakGlassRecipes
import com.aritxonly.teak.common.chrome.LocalTopBarButtonMaterialProgress
import com.aritxonly.teak.common.chrome.LocalTopBarScrollProgress
import com.aritxonly.teak.common.material.TeakGlassDefaults
import com.aritxonly.teak.common.material.TeakGlassSurface
import com.aritxonly.teak.common.material.teakGlassShadow
import com.aritxonly.teak.common.material.LocalTeakBackdrop
import com.aritxonly.teak.common.material.LocalTeakMaterialSpec
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal object ImmersiveTextTabRowDefaults {
    val Height = 42.dp
    val MaximumWidth = 420.dp
    val ContentPadding = 3.dp
}

internal fun resolveImmersiveTextTabIndex(
    selectedTabIndex: Int,
    tabCount: Int,
): Int = if (tabCount <= 0) 0 else selectedTabIndex.coerceIn(0, tabCount - 1)

internal fun resolveImmersiveTextTabMaterialProgress(
    explicitProgress: Float?,
    topBarProgress: Float,
    scrollProgress: Float?,
): Float {
    return (explicitProgress ?: maxOf(topBarProgress, scrollProgress ?: 0f)).coerceIn(0f, 1f)
}

internal fun resolveImmersiveTextTabContainerAlpha(
    isDark: Boolean,
    materialProgress: Float,
): Float {
    val restingAlpha = if (isDark) 0.74f else 0.82f
    return restingAlpha * (1f - materialProgress.coerceIn(0f, 1f) * 0.62f)
}

/** MIUIX text tabs that reveal soft glass in immersive mode and retain a container fallback. */
@Composable
internal fun ImmersiveTextTabRow(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    materialProgress: Float? = null,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    leadingControl: (@Composable () -> Unit)? = null,
) {
    if (tabs.isEmpty()) return

    val advancedMaterial = LocalTeakMaterialSpec.current
    val contentColor = MiuixTheme.colorScheme.onSurfaceContainer
    val isDark = contentColor.luminance() > 0.5f
    val resolvedMaterialProgress = resolveImmersiveTextTabMaterialProgress(
        explicitProgress = materialProgress,
        topBarProgress = LocalTopBarButtonMaterialProgress.current,
        scrollProgress = LocalTopBarScrollProgress.current,
    )
    val containerColor = MiuixTheme.colorScheme.surfaceContainer.copy(
        alpha = resolveImmersiveTextTabContainerAlpha(isDark, resolvedMaterialProgress),
    )
    val resolvedSelectedIndex = resolveImmersiveTextTabIndex(selectedTabIndex, tabs.size)
    val selectionPosition by animateFloatAsState(
        targetValue = resolvedSelectedIndex.toFloat(),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "immersive_text_tab_selection_position",
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(ImmersiveTextTabRowDefaults.Height),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = ImmersiveTextTabRowDefaults.MaximumWidth)
                .fillMaxWidth()
                .height(ImmersiveTextTabRowDefaults.Height),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(TeakGlassDefaults.Shape)
                    .background(containerColor),
            )
            TeakGlassSurface(
                modifier = Modifier
                    .fillMaxSize()
                    .teakGlassShadow(
                        shape = TeakGlassDefaults.Shape,
                        isDark = isDark,
                        alpha = resolvedMaterialProgress,
                    ),
                shape = TeakGlassDefaults.Shape,
                recipe = TeakGlassRecipes.floatingNavigation(advancedMaterial.fineTuning),
                materialAlpha = resolvedMaterialProgress,
                backdrop = backdrop,
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(ImmersiveTextTabRowDefaults.ContentPadding),
                ) {
                    val leadingWidth = if (leadingControl == null) 0.dp else 42.dp
                    val itemWidth = (maxWidth - leadingWidth).coerceAtLeast(0.dp) / tabs.size
                    val indicatorColor = if (isDark) {
                        Color.White.copy(alpha = 0.13f)
                    } else {
                        Color.Black.copy(alpha = 0.075f)
                    }

                    Box(
                        modifier = Modifier
                            .offset(x = leadingWidth + itemWidth * selectionPosition)
                            .width(itemWidth)
                            .fillMaxHeight()
                            .clip(TeakGlassDefaults.Shape)
                            .background(indicatorColor),
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .selectableGroup(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (leadingControl != null) Box(Modifier.width(leadingWidth), contentAlignment = Alignment.Center) { leadingControl() }
                        tabs.forEachIndexed { index, title ->
                            val selected = index == resolvedSelectedIndex
                            val textColor by animateColorAsState(
                                targetValue = if (selected) {
                                    contentColor
                                } else {
                                    contentColor.copy(alpha = 0.50f)
                                },
                                label = "immersive_text_tab_color_$index",
                            )
                            val interactionSource = remember { MutableInteractionSource() }

                            Box(
                                modifier = Modifier
                                    .width(itemWidth)
                                    .fillMaxHeight()
                                    .clip(TeakGlassDefaults.Shape)
                                    .selectable(
                                        selected = selected,
                                        role = Role.Tab,
                                        interactionSource = interactionSource,
                                        indication = DefaultClickFeedback,
                                        onClick = { onTabSelected(index) },
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = title,
                                    color = textColor,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        fontSize = 14.sp,
                                        lineHeight = 16.sp,
                                    ),
                                    fontWeight = if (selected) {
                                        FontWeight.Medium
                                    } else {
                                        FontWeight.Normal
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
