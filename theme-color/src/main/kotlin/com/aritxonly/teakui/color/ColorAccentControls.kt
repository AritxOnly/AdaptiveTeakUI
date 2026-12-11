@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.Button
import io.github.suqi8.coui.kmp.basic.ButtonDefaults
import io.github.suqi8.coui.kmp.basic.ButtonMaterial
import io.github.suqi8.coui.kmp.basic.FloatingActionButton
import io.github.suqi8.coui.kmp.basic.FloatingActionButtonDefaults
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.basic.fabBackdropSpec
import io.github.suqi8.coui.kmp.effect.ContentButtonMaterialType
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.effect.MaterialBackdropSpec
import io.github.suqi8.coui.kmp.shader.isRuntimeShaderSupported
import io.github.suqi8.coui.kmp.squircle.SquircleShape
import io.github.suqi8.coui.kmp.theme.COUIRoundCorner
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.LocalContentColor

@Composable
fun ColorPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    cornerRadius: Dp,
    minHeight: Dp,
    insideMargin: PaddingValues,
    containerColor: Color?,
    contentColor: Color?,
    disabledColor: Color?,
    disabledContentColor: Color?,
    content: @Composable RowScope.(Color) -> Unit,
) {
    val scheme = COUITheme.colorScheme
    val fill = containerColor?.takeIf { it.isSpecified } ?: scheme.primary
    val preferred = contentColor?.takeIf { it.isSpecified } ?: scheme.onPrimary
    val useMaterial = LocalCOUIMaterialEffectEnabled.current
    val spec = if (useMaterial && LocalMaterialBackdrop.current != null && isRuntimeShaderSupported()) {
        ContentButtonMaterialType.Primary.backdropSpec(scheme.isDark, enabled = true, fill = fill)
    } else null
    val shape = remember(cornerRadius) {
        if (cornerRadius == Dp.Unspecified) SquircleShape(COUIRoundCorner.Full, COUIRoundCorner.CapsuleWeight)
        else SquircleShape(cornerRadius, COUIRoundCorner.Large.Weight)
    }
    Button(
        onClick = onClick,
        modifier = modifier.colorFloatingShadow(shape, opacity = 1f, alphaProvider = null),
        enabled = enabled,
        cornerRadius = cornerRadius,
        minWidth = 0.dp,
        minHeight = minHeight,
        insideMargin = insideMargin,
        colors = ButtonDefaults.buttonColorsPrimary(
            color = fill,
            contentColor = accentContentColor(spec?.accentFillOver(scheme.backgroundWithCard) ?: fill, preferred),
            disabledColor = disabledColor ?: scheme.disable,
            disabledContentColor = disabledContentColor ?: scheme.disabledOnPrimaryButton,
        ),
        material = if (useMaterial) ButtonMaterial.Primary else ButtonMaterial.None,
        materialBackdrop = useMaterial,
    ) { content(LocalContentColor.current) }
}

@Composable
fun ColorFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    size: Dp,
    containerColor: Color,
    contentColor: Color,
    neutral: Boolean,
    content: @Composable (Color) -> Unit,
) {
    val scheme = COUITheme.colorScheme
    val fill = when {
        neutral -> FloatingToolbarDefaults.defaultColor()
        containerColor.isSpecified -> containerColor.copy(alpha = 1f)
        else -> scheme.primary
    }
    val disabledFill = if (neutral) fill else FloatingActionButtonDefaults.disabledContainerColor()
    val preferred = contentColor.takeIf { it.isSpecified } ?: if (neutral) scheme.labelPrimary else scheme.onPrimary
    val material = LocalCOUIMaterialEffectEnabled.current
    val provider = LocalMaterialBackdrop.current.takeIf { material && isRuntimeShaderSupported() }
    // Give user-selected colors the theme FAB preset. The Quick Add close action uses the dock's fill.
    val spec = if (neutral) FloatingToolbarDefaults.backdropSpec(scheme.isDark)
    else fabBackdropSpec(scheme.isDark, enabled, fill, disabledFill, themeFill = true)
    val foreground = if (neutral || !enabled) preferred else {
        val renderedFill = if (provider != null) spec.accentFillOver(scheme.backgroundWithCard) else fill
        accentContentColor(renderedFill, preferred)
    }
    val backdrop = remember(provider, spec) {
        provider?.let { source -> MaterialBackdropProvider { _, shape -> source.materialBackdrop(spec, shape) } }
    }
    CompositionLocalProvider(LocalMaterialBackdrop provides backdrop) {
        FloatingActionButton(
            onClick = onClick,
            modifier = modifier.size(size),
            enabled = enabled,
            material = material,
            containerColor = fill,
            disabledContainerColor = disabledFill,
            contentColor = foreground,
            minWidth = size,
            minHeight = size,
        ) { content(LocalContentColor.current) }
    }
}

// The two accent presets first composite their tint over the page, then overlay translucent white.
internal fun MaterialBackdropSpec.accentFillOver(page: Color): Color {
    val tinted = layer1.compositeOver(page)
    fun overlayWhite(channel: Float) = channel + minOf(channel, 1f - channel) * layer2.alpha
    return tinted.copy(
        red = overlayWhite(tinted.red),
        green = overlayWhite(tinted.green),
        blue = overlayWhite(tinted.blue),
    )
}

internal fun accentContentColor(fill: Color, preferred: Color): Color {
    val background = fill.luminance()
    val foreground = preferred.compositeOver(fill).luminance()
    val contrast = (maxOf(background, foreground) + 0.05f) / (minOf(background, foreground) + 0.05f)
    if (contrast >= 4.5f) return preferred
    val blackContrast = (background + 0.05f) / 0.05f
    val whiteContrast = 1.05f / (background + 0.05f)
    return if (blackContrast >= whiteContrast) Color.Black else Color.White
}
