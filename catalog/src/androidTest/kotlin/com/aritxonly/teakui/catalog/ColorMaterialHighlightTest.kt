package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PixelMap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.chrome.TeakContinuousCornerShape
import com.aritxonly.teakui.material.TeakGlassSurface
import com.aritxonly.teakui.systemMaterial
import com.kyant.shapes.Capsule
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import kotlin.math.abs
import kotlin.math.hypot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ColorMaterialHighlightTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun idleCapsuleAndCircleShowEdgeLightingOverTheSameFillInBothThemes() {
        val fill = Color(0xff808080)
        val backdrop = MaterialBackdropProvider { _, shape -> Modifier.background(fill, shape) }
        val dark = mutableStateOf(false)
        val circle = mutableStateOf(false)
        val material = mutableStateOf(false)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = dark.value) {
                    CompositionLocalProvider(LocalMaterialBackdrop provides backdrop) {
                        Box(Modifier.fillMaxSize().background(fill), contentAlignment = Alignment.Center) {
                            val bounds = Modifier.size(if (circle.value) 48.dp else 144.dp, 48.dp).testTag("surface")
                            Box(if (material.value) bounds.systemMaterial() else bounds.background(fill, CircleShape)) {
                                // 方形测试区域中放入满幅圆形前景，复现登录头像覆盖底材的情况。
                                if (circle.value) Box(Modifier.fillMaxSize().background(fill, CircleShape))
                            }
                        }
                    }
                }
            }
        }
        fun capture(enabled: Boolean): PixelMap {
            rule.runOnIdle { material.value = enabled }
            return rule.onNodeWithTag("surface").captureToImage().toPixelMap()
        }
        for (night in listOf(false, true)) for (round in listOf(false, true)) {
            rule.runOnIdle { dark.value = night; circle.value = round }
            val flat = capture(false)
            val actual = capture(true)
            val label = "dark=$night circle=$round"
            assertEquals("Backdrop fill at center: $label", flat[flat.width / 2, flat.height / 2].red,
                actual[actual.width / 2, actual.height / 2].red, 2f / 255f)
            assertTrue("Missing persistent edge highlight: $label", litEdgePixels(actual, flat) >= flat.height / 8)
        }
    }

    private fun litEdgePixels(actual: PixelMap, flat: PixelMap): Int {
        // 只数轮廓内比同一中灰背景更亮的像素，外部黑色投影和形状抗锯齿都不能冒充高光。
        val radius = flat.height * .5f
        val straightHalfWidth = (flat.width - flat.height) * .5f
        var lit = 0
        for (y in 0 until flat.height) for (x in 0 until flat.width) {
            val dx = (abs(x + .5f - flat.width * .5f) - straightHalfWidth).coerceAtLeast(0f)
            val depth = radius - hypot(dx, y + .5f - radius)
            if (depth in 0f..(radius * .15f) && actual[x, y].red > flat[x, y].red + 3f / 255f) lit++
        }
        return lit
    }

    @Test fun longInputShapesFollowTheNativeLightFalloff() {
        val fill = Color(0xff808080)
        val backdrop = MaterialBackdropProvider { _, outline -> Modifier.background(fill, outline) }
        val dark = mutableStateOf(false)
        val shape = mutableStateOf<Shape>(CircleShape)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = dark.value) {
                    CompositionLocalProvider(LocalMaterialBackdrop provides backdrop) {
                        Box(Modifier.fillMaxSize().background(fill), contentAlignment = Alignment.Center) {
                            TeakGlassSurface(Modifier.size(204.dp, 46.dp).testTag("input"), shape = shape.value) {}
                        }
                    }
                }
            }
        }
        fun capture(outline: Shape): PixelMap {
            rule.runOnIdle { shape.value = outline }
            return rule.onNodeWithTag("input").captureToImage().toPixelMap()
        }
        // 三种轮廓的上下直边完全重合。按实际密度从边缘向内取样，分别保留受光和背光位置。
        val depths = listOf(.5f, 1f, 1.5f, 2f, 2.5f, 3f, 4f, 8f)
        for (night in listOf(false, true)) {
            rule.runOnIdle { dark.value = night }
            val native = capture(CircleShape)
            val rows = depths.map { with(rule.density) { it.dp.toPx().toInt() } }
            val reference = rows.map { straightEdgeSamples(native, it) }
            val center = native[native.width / 2, native.height / 2].red
            assertEquals("Neutral interior in dark=$night", fill.red, center, 2f / 255f)
            assertTrue("Reference rim should brighten before returning to the interior",
                reference.first().indices.any { reference.first()[it] - reference.last()[it] > 4f / 255f })
            for (outline in listOf(Capsule(), TeakContinuousCornerShape(23.dp))) {
                val actual = capture(outline)
                for ((index, row) in rows.withIndex()) {
                    val samples = straightEdgeSamples(actual, row)
                    for (point in samples.indices) {
                        assertEquals("shape=$outline dark=$night depth=${depths[index]}dp point=$point",
                            reference[index][point], samples[point], 5f / 255f)
                    }
                }
                assertEquals("Interior of $outline in dark=$night", center, actual[actual.width / 2, actual.height / 2].red,
                    2f / 255f)
            }
        }
    }

    private fun straightEdgeSamples(pixels: PixelMap, depth: Int): List<Float> {
        val halfWindow = pixels.width / 32
        return listOf(depth, pixels.height - 1 - depth).flatMap { y ->
            listOf(pixels.width / 3, pixels.width * 2 / 3).map { center ->
                (center - halfWindow..center + halfWindow).map { x -> pixels[x, y].red }.average().toFloat()
            }
        }
    }

    @Test fun pathBasedControlLightsItsActualOutline() {
        val fill = Color(0xff808080)
        val shape = mutableStateOf<Shape>(RoundedCornerShape(4.dp))
        val backdrop = MaterialBackdropProvider { _, outline -> Modifier.background(fill, outline) }
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = true) {
                    CompositionLocalProvider(LocalMaterialBackdrop provides backdrop) {
                        Box(Modifier.fillMaxSize().background(fill), contentAlignment = Alignment.Center) {
                            TeakGlassSurface(Modifier.size(144.dp, 72.dp).testTag("shape"), shape = shape.value) {}
                        }
                    }
                }
            }
        }
        val surface = rule.onNodeWithTag("shape")
        val native = surface.captureToImage().toPixelMap()
        rule.runOnIdle { shape.value = TeakContinuousCornerShape(4.dp) }
        val pixels = surface.captureToImage().toPixelMap()
        val threshold = fill.red + 3f / 255f
        var rim = 0
        // 在四个小圆角之后的平直边取样。同宽高胶囊的圆弧会落到这一区域更深处。
        val h = pixels.height
        for (offset in h / 8..h / 6) for (x in listOf(offset, pixels.width - 1 - offset)) {
            for (edge in 0..h / 20) {
                if (pixels[x, edge].red > threshold) rim++
                if (pixels[x, h - 1 - edge].red > threshold) rim++
            }
            for (depth in h / 10..h / 4) {
                // 内阴影在此处仍有亮度变化。与原生小圆角的相同像素比较，才能识别多出的弧线。
                for (y in listOf(depth, h - 1 - depth)) {
                    assertEquals("Inner path lighting at ($x, $y)", native[x, y].red, pixels[x, y].red, 3f / 255f)
                }
            }
        }
        assertTrue("Missing light along the straight path edge: $rim", rim >= 2)
    }
}
