package com.aritxonly.teakui.origin

import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import top.yukonga.miuix.kmp.blur.Backdrop

/** 把玻璃底板和着色图标按各自的窗口坐标叠合，再交给一次透镜折射。 */
internal class OriginLensBackdrop(private val plate: Backdrop, private val glyphs: Backdrop) : Backdrop by plate {
    override fun DrawScope.drawBackdrop(density: Density, coordinates: LayoutCoordinates?,
        layerBlock: (GraphicsLayerScope.() -> Unit)?, downscaleFactor: Float) {
        with(plate) { drawBackdrop(density, coordinates, layerBlock, downscaleFactor) }
        with(glyphs) { drawBackdrop(density, coordinates, layerBlock, downscaleFactor) }
    }
}
