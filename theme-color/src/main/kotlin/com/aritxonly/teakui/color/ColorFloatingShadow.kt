@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shape
import com.aritxonly.teakui.adapter.ThemeImplementation
import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarDefaults
import io.github.suqi8.coui.kmp.basic.floatingNavigationBarShadow
import io.github.suqi8.coui.kmp.utils.graphicsLayerWithOverflow
import io.github.suqi8.coui.kmp.utils.layerOverflow

// 直接取固定版本 COUI 胶囊的投影和绘制余量，圆形按钮与长条表面使用同一个光源。
internal val colorFloatingShadowRadius = FloatingNavigationBarDefaults.ShadowElevation
private val floatingShadow = floatingNavigationBarShadow(colorFloatingShadowRadius)
private val shadowOverflow = floatingShadow.layerOverflow()

internal fun Modifier.colorFloatingShadow(shape: Shape, opacity: Float, alphaProvider: (() -> Float)?): Modifier {
    if (alphaProvider == null && opacity <= 0f) return this
    if (alphaProvider == null && opacity >= 1f) return dropShadow(shape, floatingShadow)
    // Compose 的阴影作用域在绘制时读取进度，内容和同层的轮廓光保留自己的透明度。
    return dropShadow(shape) {
        radius = floatingShadow.radius.toPx()
        spread = floatingShadow.spread.toPx()
        color = floatingShadow.color
        offset = Offset(floatingShadow.offset.x.toPx(), floatingShadow.offset.y.toPx())
        alpha = floatingShadow.alpha * (alphaProvider?.invoke() ?: opacity).coerceIn(0f, 1f)
        blendMode = floatingShadow.blendMode
    }
}

/** 淡出时需为外投影留出离屏绘制空间，布局与触摸边界仍按原来的尺寸。 */
@ThemeImplementation
fun Modifier.colorMaterialOpacity(opacity: Float): Modifier =
    if (opacity >= 1f) this else graphicsLayerWithOverflow(shadowOverflow) { alpha = opacity.coerceIn(0f, 1f) }
