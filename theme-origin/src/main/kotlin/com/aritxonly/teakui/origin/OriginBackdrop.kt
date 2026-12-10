package com.aritxonly.teakui.origin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import com.aritxonly.teakui.material.LocalSystemGlassBackdrop
import com.aritxonly.teakui.material.LocalTeakBackdrop
import com.aritxonly.teakui.material.LocalTeakMaterialSpec
import com.kyant.backdrop.Backdrop
import top.yukonga.miuix.kmp.theme.MiuixTheme

/** 已有页面只录制一次内容，ALG 直接按当前窗口坐标读取这一层。 */
@Composable
internal fun rememberOriginBackdrop(
    backdrop: top.yukonga.miuix.kmp.blur.Backdrop? = LocalSystemGlassBackdrop.current ?: LocalTeakBackdrop.current,
): Backdrop {
    val source = backdrop.takeIf { LocalTeakMaterialSpec.current.textureBlurEnabled }
    val fallback = MiuixTheme.colorScheme.surfaceContainer
    return remember(source, fallback) {
        object : Backdrop {
            override val isCoordinatesDependent = source?.isCoordinatesDependent == true

            override fun DrawScope.drawBackdrop(density: Density, coordinates: LayoutCoordinates?,
                layerBlock: (GraphicsLayerScope.() -> Unit)?) {
                if (source == null) drawRect(fallback)
                else with(source) { drawBackdrop(density, coordinates, layerBlock, downscaleFactor = 1f) }
            }
        }
    }
}
