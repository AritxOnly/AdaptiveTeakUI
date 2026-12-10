package com.aritxonly.teakui.origin

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.material.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal val OriginCapsule = TeakLensCapsule
private val Lens = GlassMaterialRecipe(
    refraction = GlassRefractionSpec(height = 7.dp, amount = 9.dp, depthEffect = .58f, chromaticAberration = .35.dp),
    edgeOptics = GlassEdgeOpticsSpec(rimWidth = .85.dp, highlightAlpha = .85f),
    layering = GlassLayeringSpec(postRefractionBlurRadius = .45.dp),
)

internal fun Modifier.originShadow(shape: Shape, alpha: Float = 1f) = dropShadow(shape,
    Shadow(radius = 12.dp, color = Color.Black.copy(alpha = .11f * alpha.coerceIn(0f, 1f)), offset = DpOffset(0.dp, 2.dp)))

@Composable
internal fun originGlass(): Modifier {
    val spec = LocalTeakMaterialSpec.current
    val backdrop = LocalSystemGlassBackdrop.current
    val scheme = MiuixTheme.colorScheme
    val dark = scheme.background.luminance() < .4f
    val base = Modifier.originShadow(OriginCapsule).clip(OriginCapsule)
    if (backdrop == null || !spec.textureBlurEnabled) {
        return base.background(scheme.surfaceContainer).then(originRim(dark))
    }
    val optics = remember(spec) { spec.copy(useOfficialMiuixGlass = false, blurRadius = 3f,
        blurRadiusX = null, blurRadiusY = null, noiseCoefficient = 0f, blurBrightness = 0f,
        blurContrast = 1f, blurSaturation = 1.03f) }
    val recipe = remember(spec.fineTuning.refractionEnabled) {
        Lens.copy(refraction = Lens.refraction.copy(enabled = spec.fineTuning.refractionEnabled))
    }
    return base.teakGlassMaterial(optics, backdrop, OriginCapsule,
        (if (dark) Color.Black else Color.White).copy(alpha = if (dark) .46f else .51f),
        isDark = dark, recipe = recipe).then(originRim(dark))
}

internal fun originRim(dark: Boolean) = Modifier.border(.7.dp, Brush.verticalGradient(listOf(
    Color.White.copy(alpha = if (dark) .42f else .9f), Color.White.copy(alpha = .12f),
    Color.White.copy(alpha = if (dark) .22f else .75f))), OriginCapsule)

@Composable
internal fun originInteraction(): Modifier {
    var pressed by remember { mutableStateOf(false) }
    var touch by remember { mutableStateOf(Offset.Zero) }
    val amount = animateFloatAsState(if (pressed) 1f else 0f, spring(dampingRatio = .73f), label = "Origin touch")
    return Modifier.pointerInput(Unit) {
        try {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                touch = down.position
                pressed = true
                do {
                    val change = awaitPointerEvent(PointerEventPass.Initial).changes.firstOrNull { it.id == down.id }
                    if (change != null) touch = change.position
                } while (change?.pressed == true)
                pressed = false
            }
        } finally { pressed = false }
    }.graphicsLayer { scaleX = 1f + .035f * amount.value; scaleY = scaleX }
        .drawWithContent {
            drawContent()
            if (amount.value > .001f) {
                val outline = OriginCapsule.createOutline(size, layoutDirection, this)
                drawOutline(outline, Brush.radialGradient(listOf(Color.White.copy(alpha = .28f * amount.value),
                    Color.Transparent), touch, size.minDimension.coerceAtLeast(1f)))
            }
        }
}
