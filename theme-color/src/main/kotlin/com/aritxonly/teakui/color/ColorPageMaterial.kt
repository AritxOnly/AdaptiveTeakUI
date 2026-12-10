package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Density
import com.aritxonly.teakui.adapter.PageMaterialRenderer
import com.aritxonly.teakui.adapter.TeakPageMaterialSource
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.blur.Backdrop
import io.github.suqi8.coui.kmp.blur.layerBackdrop

@OptIn(ThemeImplementation::class)
internal object ColorPageMaterial : PageMaterialRenderer {
    @Composable
    override fun ProvidePageMaterial(source: TeakPageMaterialSource?, blurEnabled: Boolean, content: @Composable () -> Unit) {
        CompositionLocalProvider(LocalCouiBlurEnabled provides blurEnabled) {
            val backdrop = rememberPageBackdrop()
            CompositionLocalProvider(LocalPageBackdrop provides backdrop) {
                ProvideColorChromeBackdrop(backdrop, content)
            }
        }
    }

    @Composable
    override fun capturePageMaterial(modifier: Modifier): Modifier {
        val backdrop = LocalPageBackdrop.current ?: return modifier
        return modifier.layerBackdrop(backdrop).graphicsLayer()
    }

    @Composable
    override fun RecordPageMaterial(content: @Composable () -> Unit) = ColorPageRecording(content)

    @Composable
    override fun ProvideMaterialSource(source: TeakPageMaterialSource?, content: @Composable () -> Unit) {
        val backdrop = remember(source) { source?.let(::ColorMaterialSource) }
        ProvideColorChromeBackdrop(backdrop, content)
    }
}

private class ColorMaterialSource(private val source: TeakPageMaterialSource) : Backdrop {
    override val isCoordinatesDependent get() = source.isCoordinatesDependent
    override val offsetResidualX get() = source.offsetResidualX
    override val offsetResidualY get() = source.offsetResidualY
    override fun DrawScope.drawBackdrop(density: Density, coordinates: LayoutCoordinates?,
        layerBlock: (GraphicsLayerScope.() -> Unit)?, downscaleFactor: Int) {
        source.draw(this, density, coordinates, layerBlock, downscaleFactor.toFloat())
    }
}
