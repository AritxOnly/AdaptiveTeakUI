@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.isSpecified
import com.aritxonly.teakui.adapter.MaterialRenderer
import com.aritxonly.teakui.adapter.PageMaterialRenderer
import com.aritxonly.teakui.adapter.TeakPageMaterialSource
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.effect.ContentButtonMaterialType
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.theme.COUITheme

@ThemeImplementation
internal object ColorMaterial : MaterialRenderer, PageMaterialRenderer by ColorPageMaterial {
    @Composable
    override fun glassSurface(
        shape: Shape,
        source: TeakPageMaterialSource?,
        tint: Color?,
        neutral: Boolean,
        panel: Boolean,
        recipe: @Composable () -> Modifier,
    ): Modifier {
        if (neutral || tint == null || !tint.isSpecified || tint.alpha == 0f) return colorMaterialBase(shape)
        val provider = LocalMaterialBackdrop.current
        val spec = if (provider != null && LocalCOUIMaterialEffectEnabled.current) {
            ContentButtonMaterialType.Primary.backdropSpec(COUITheme.colorScheme.isDark, enabled = true, fill = tint)
        } else null
        val material = if (provider != null && spec != null) {
            remember(provider, spec, shape) { provider.materialBackdrop(spec, shape) }
        } else Modifier
        return systemMaterialShadow(shape).then(
            if (material == Modifier) Modifier.background(tint, shape) else material,
        )
    }

    @Composable override fun systemMaterialShadow(shape: Shape, alpha: Float, alphaProvider: (() -> Float)?): Modifier =
        Modifier.colorFloatingShadow(shape, alpha, alphaProvider)
    @Composable override fun systemMaterialInteraction(): Modifier = colorMaterialInteraction()
    @Composable override fun systemMaterialSurface(shape: Shape, interactive: Boolean): Modifier =
        colorSystemMaterial(shape, interactive)

    @Composable override fun systemMaterialSurface(): Modifier = colorSystemMaterial(CircleShape)
    @Composable override fun interactiveSystemMaterialSurface(): Modifier = colorSystemMaterial(CircleShape, interactive = true)
}

@Composable
fun colorSystemMaterial(shape: Shape): Modifier = colorSystemMaterial(shape, interactive = false)

@Composable
@OptIn(ThemeImplementation::class)
fun colorSystemMaterial(shape: Shape, interactive: Boolean): Modifier {
    val motion = if (interactive) colorMaterialInteraction() else Modifier
    return motion.then(colorMaterialBase(shape)).colorSurfaceStroke(shape)
        .then(if (interactive) Modifier.colorMaterialTouchLight(shape) else Modifier)
}

@Composable
@ThemeImplementation
fun colorMaterialBase(shape: Shape): Modifier =
    ColorMaterial.systemMaterialShadow(shape).then(colorMaterialFill(shape))

/** 贴边栏取同一采样和回退色，只有悬浮容器额外绘制外投影。 */
@Composable
internal fun colorMaterialFill(shape: Shape): Modifier {
    val scheme = COUITheme.colorScheme
    val provider = LocalMaterialBackdrop.current
    return if (provider == null || !LocalCOUIMaterialEffectEnabled.current) {
        Modifier.background(FloatingToolbarDefaults.defaultColor(), shape)
    } else {
        val spec = FloatingToolbarDefaults.backdropSpec(scheme.isDark)
        remember(provider, spec, shape) { provider.materialBackdrop(spec, shape) }
    }
}
