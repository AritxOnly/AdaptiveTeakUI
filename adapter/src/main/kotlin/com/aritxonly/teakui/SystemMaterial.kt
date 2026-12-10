@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Shape
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

// 普通容器直接绘制材质；自带表面的控件可消费标记，避免双层模糊和阴影。
private val systemMaterialElement = Modifier.composed { LocalThemeAdapter.current.systemMaterialSurface() }
private val interactiveMaterialElement = Modifier.composed {
    LocalThemeAdapter.current.interactiveSystemMaterialSurface()
}
private val materialMotionElement = Modifier.composed { LocalThemeAdapter.current.systemMaterialInteraction() }

fun Modifier.systemMaterial(): Modifier = systemMaterial(interactive = false)

/** 放在视频上方的控件面板。视频与 Compose 分层时无需录制视频帧。 */
@Composable
fun Modifier.teakVideoOverlaySurface(shape: Shape): Modifier = then(LocalThemeAdapter.current.videoOverlaySurface(shape, androidx.compose.ui.graphics.Color.Transparent))

/** COUI 可启用按压形变与跟手光斑，点击动作由控件负责。 */
fun Modifier.systemMaterial(interactive: Boolean): Modifier {
    if (any { it === interactiveMaterialElement }) return this
    if (!any { it === systemMaterialElement }) return then(if (interactive) interactiveMaterialElement else systemMaterialElement)
    if (!interactive) return this
    return foldIn<Modifier>(Modifier) { chain, element ->
        chain.then(if (element === systemMaterialElement) interactiveMaterialElement else element)
    }
}

@ThemeImplementation
fun Modifier.requestsSystemMaterial(): Boolean = any { it === systemMaterialElement || it === interactiveMaterialElement }

@ThemeImplementation
fun Modifier.requestsInteractiveSystemMaterial(): Boolean = any { it === interactiveMaterialElement }

/** 供自绘组件把材质外阴影放在裁剪层之外，透明度只影响投影。 */
@ThemeImplementation
@Composable
fun Modifier.systemMaterialShadow(
    shape: Shape,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): Modifier = then(LocalThemeAdapter.current.systemMaterialShadow(shape, alpha, alphaProvider))

@ThemeImplementation
fun Modifier.consumeSystemMaterial(motionEnabled: Boolean = true): Modifier {
    if (!requestsSystemMaterial()) return this
    return foldIn<Modifier>(Modifier) { chain, element ->
        when {
            element === systemMaterialElement -> chain
            element === interactiveMaterialElement -> if (motionEnabled) chain.then(materialMotionElement) else chain
            else -> chain.then(element)
        }
    }
}

/** maxDisplay must be a positive odd integer. Displays all labels by default. Above maxDisplay both themes use bdFun's draggable, pager-aware viewport. */
@Composable
fun TeakSegmentedBar(
    labels: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    position: State<Float>? = null,
    maxDisplay: SegmentMaxDisplay = SegmentMaxDisplay.All,
) {
    require(labels.size >= 2 && selected in labels.indices)
    val material = modifier.requestsSystemMaterial()
    val layout = modifier.consumeSystemMaterial()
    LocalThemeAdapter.current.Segment(labels, selected, onSelect, layout, material, position, maxDisplay.count.takeIf { it < labels.size })
}
