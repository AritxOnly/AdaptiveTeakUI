@file:OptIn(ThemeImplementation::class)
package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ThemeImplementation

// A shared element lets native controls consume the request before Compose materializes it.
private val systemMaterialElement = Modifier.composed { LocalThemeAdapter.current.systemMaterialSurface() }

/** Draw the current theme's capsule material behind the content. */
fun Modifier.systemMaterial(): Modifier = if (any { it === systemMaterialElement }) this else then(systemMaterialElement)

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
    val material = modifier.any { it === systemMaterialElement }
    val layout = if (material) modifier.foldIn<Modifier>(Modifier) { chain, element ->
        if (element === systemMaterialElement) chain else chain.then(element)
    } else modifier
    LocalThemeAdapter.current.Segment(labels, selected, onSelect, layout, material, position, maxDisplay.count.takeIf { it < labels.size })
}
