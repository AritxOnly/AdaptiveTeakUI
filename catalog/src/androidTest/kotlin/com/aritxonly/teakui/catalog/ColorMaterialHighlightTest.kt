package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PixelMap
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

    @Test fun pathBasedControlLightsItsActualOutline() {
        val fill = Color(0xff808080)
        val shape = TeakContinuousCornerShape(4.dp)
        val backdrop = MaterialBackdropProvider { _, outline -> Modifier.background(fill, outline) }
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = true) {
                    CompositionLocalProvider(LocalMaterialBackdrop provides backdrop) {
                        Box(Modifier.fillMaxSize().background(fill), contentAlignment = Alignment.Center) {
                            TeakGlassSurface(Modifier.size(144.dp, 72.dp).testTag("shape"), shape = shape) {}
                        }
                    }
                }
            }
        }
        val pixels = rule.onNodeWithTag("shape").captureToImage().toPixelMap()
        val threshold = fill.red + 3f / 255f
        var rim = 0
        var inside = 0
        // 在四个小圆角之后的平直边取样。同宽高胶囊的圆弧会落到这一区域更深处。
        val h = pixels.height
        for (offset in h / 8..h / 6) for (x in listOf(offset, pixels.width - 1 - offset)) {
            for (edge in 0..h / 20) {
                if (pixels[x, edge].red > threshold) rim++
                if (pixels[x, h - 1 - edge].red > threshold) rim++
            }
            for (depth in h / 10..h / 4) {
                if (pixels[x, depth].red > threshold) inside++
                if (pixels[x, h - 1 - depth].red > threshold) inside++
            }
        }
        assertTrue("Missing light along the straight path edge: $rim", rim >= 2)
        assertEquals("Stray light inside the path", 0, inside)
    }
}
