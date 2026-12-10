package com.aritxonly.teakui.origin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.shadow.Shadow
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

internal fun originControlTintAlpha(background: Color) = if (background.luminance() >= .4f) .56f else .66f

@Composable
internal fun originGlass(
    interactive: Boolean = false,
    neutral: Boolean = false,
    shape: Shape = com.kyant.shapes.Capsule(com.kyant.shapes.RoundedCornerStyle.Continuous),
    blurRadius: Dp = 8.dp,
    panel: Boolean = false,
    tint: Color? = null,
    backdrop: com.kyant.backdrop.Backdrop = rememberOriginBackdrop(),
): Modifier {
    val colors = MiuixTheme.colorScheme
    val spec = LocalTeakMaterialSpec.current
    val light = colors.background.luminance() >= .4f
    val base = when {
        light && neutral && !panel -> colors.background
        light -> colors.surfaceContainer
        panel -> Color(0xFF101010)
        else -> lerp(colors.surfaceContainer, Color.White, .12f)
    }
    val surface = if (neutral) base else lerp(base, colors.primary, if (light) .18f else .07f)
    val alpha = when {
        panel -> if (light) .80f else .66f
        else -> originControlTintAlpha(colors.background)
    }
    return liquidToolMaterial(backdrop, interactive,
        spec.textureBlurEnabled && spec.fineTuning.refractionEnabled,
        tint ?: surface.copy(alpha = alpha), light, shape, blurRadius)
}

@Composable
internal fun originInteraction(): Modifier {
    val scope = rememberCoroutineScope()
    val highlight = remember(scope) { InteractiveHighlight(scope) }
    return highlight.modifier.then(highlight.gestureModifier)
}
