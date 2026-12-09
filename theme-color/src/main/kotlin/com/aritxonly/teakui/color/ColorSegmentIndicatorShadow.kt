@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.drawSegmentIndicatorShadow

// 与固定版本的 COUI SegmentButton 使用相同的指示器阴影；外层轨道负责裁切。
internal fun Modifier.colorSegmentIndicatorShadow(
    shape: Shape, shadowColor: Color, shadowEndColor: Color, schemeIsDark: Boolean,
): Modifier = drawWithCache {
    val rect = Rect(0f, 0f, size.width, size.height)
    val path = Path().apply {
        when (val outline = shape.createOutline(size, layoutDirection, this@drawWithCache)) {
            is Outline.Generic -> addPath(outline.path)
            is Outline.Rounded -> addRoundRect(outline.roundRect)
            is Outline.Rectangle -> addRect(outline.rect)
        }
    }
    val offset = 2.dp.toPx()
    val bottom = size.height + 4.dp.toPx()
    onDrawBehind {
        drawSegmentIndicatorShadow(rect, size.height / 2f, path, bottom, offset,
            shadowColor, shadowEndColor, schemeIsDark)
    }
}
