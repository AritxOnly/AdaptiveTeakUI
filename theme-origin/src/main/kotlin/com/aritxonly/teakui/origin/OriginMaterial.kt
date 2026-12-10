package com.aritxonly.teakui.origin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.material.LocalTeakMaterialSpec
import com.aritxonly.teakui.origin.liquid.InteractiveHighlight
import com.aritxonly.teakui.origin.liquid.liquidToolMaterial
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal val OriginCapsule = com.aritxonly.teakui.material.TeakLensCapsule

internal fun Modifier.originShadow(shape: Shape, alpha: Float = 1f) = dropShadow(shape,
    Shadow(radius = 12.dp, color = Color.Black.copy(alpha = .11f * alpha.coerceIn(0f, 1f)), offset = DpOffset(0.dp, 2.dp)))

@Composable
internal fun originGlass(
    interactive: Boolean = false,
    neutral: Boolean = false,
    shape: Shape = com.kyant.shapes.Capsule(com.kyant.shapes.RoundedCornerStyle.Continuous),
    blurRadius: Dp = 2.dp,
    surfaceAlpha: Float = .16f,
    popupAnchor: LayoutCoordinates? = null,
): Modifier {
    val colors = MiuixTheme.colorScheme
    val spec = LocalTeakMaterialSpec.current
    val surface = if (neutral) colors.surfaceContainer else lerp(colors.surfaceContainer, colors.primary, .18f)
    return liquidToolMaterial(rememberOriginBackdrop(popupAnchor), interactive,
        spec.textureBlurEnabled && spec.fineTuning.refractionEnabled,
        surface.copy(alpha = surfaceAlpha), shape, blurRadius)
}

@Composable
internal fun originInteraction(): Modifier {
    val scope = rememberCoroutineScope()
    val highlight = remember(scope) { InteractiveHighlight(scope) }
    return highlight.modifier.then(highlight.gestureModifier)
}
