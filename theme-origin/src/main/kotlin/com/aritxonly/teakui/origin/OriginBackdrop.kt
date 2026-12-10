package com.aritxonly.teakui.origin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.layout.positionOnScreen
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import com.aritxonly.teakui.material.LocalSystemGlassBackdrop
import com.aritxonly.teakui.material.LocalTeakBackdrop
import com.aritxonly.teakui.material.LocalTeakMaterialSpec
import com.kyant.backdrop.Backdrop
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 已有页面只录制一次内容，ALG 直接按当前窗口坐标读取这一层。 */
@Composable
internal fun rememberOriginBackdrop(popupAnchor: LayoutCoordinates? = null): Backdrop {
    val source = if (LocalTeakMaterialSpec.current.textureBlurEnabled)
        LocalSystemGlassBackdrop.current ?: LocalTeakBackdrop.current else null
    val fallback = MiuixTheme.colorScheme.surfaceContainer
    return remember(source, fallback, popupAnchor) {
        object : Backdrop {
            override val isCoordinatesDependent = source?.isCoordinatesDependent == true

            override fun DrawScope.drawBackdrop(density: Density, coordinates: LayoutCoordinates?,
                layerBlock: (GraphicsLayerScope.() -> Unit)?) {
                if (source == null) drawRect(fallback)
                else if (popupAnchor != null && popupAnchor.isAttached && coordinates?.isAttached == true) {
                    // 菜单和设置行分属两个窗口，用屏幕坐标对齐，再由同窗口锚点采样。
                    val delta = popupAnchor.positionOnScreen() - coordinates.positionOnScreen()
                    translate(delta.x, delta.y) { with(source) { drawBackdrop(density, popupAnchor, layerBlock, 1f) } }
                } else with(source) { drawBackdrop(density, coordinates, layerBlock, downscaleFactor = 1f) }
            }
        }
    }
}
