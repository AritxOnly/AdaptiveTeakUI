@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

// 普通容器直接绘制材质；自带表面的控件可消费标记，避免双层模糊和阴影。
private val systemMaterialElement = Modifier.composed { LocalThemeAdapter.current.systemMaterialSurface() }
private val interactiveMaterialElement = Modifier.composed {
    val adapter = LocalThemeAdapter.current
    adapter.systemMaterialInteraction().then(adapter.systemMaterialSurface())
}
private val materialMotionElement = Modifier.composed { LocalThemeAdapter.current.systemMaterialInteraction() }

fun Modifier.systemMaterial(): Modifier = systemMaterial(interactive = false)

/** interactive 为 COUI 加入随手指按压、拖动和释放的形变，点击动作仍由控件负责。 */
fun Modifier.systemMaterial(interactive: Boolean): Modifier {
    if (any { it === interactiveMaterialElement }) return this
    if (!any { it === systemMaterialElement }) return then(if (interactive) interactiveMaterialElement else systemMaterialElement)
    if (!interactive) return this
    return foldIn<Modifier>(Modifier) { chain, element ->
        chain.then(if (element === systemMaterialElement) interactiveMaterialElement else element)
    }
}

@ThemeImplementation
fun Modifier.requestsInteractiveSystemMaterial(): Boolean = any { it === interactiveMaterialElement }

@ThemeImplementation
fun Modifier.consumeSystemMaterial(motionEnabled: Boolean = true): Modifier {
    if (!any { it === systemMaterialElement || it === interactiveMaterialElement }) return this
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
    val material = modifier.any { it === systemMaterialElement || it === interactiveMaterialElement }
    val layout = modifier.consumeSystemMaterial()
    LocalThemeAdapter.current.Segment(labels, selected, onSelect, layout, material, position, maxDisplay.count.takeIf { it < labels.size })
}
