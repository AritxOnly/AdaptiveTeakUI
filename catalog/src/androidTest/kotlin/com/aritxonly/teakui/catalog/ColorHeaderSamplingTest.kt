package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PixelMap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ColorHeaderSamplingTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun pinnedBarBlursStripesAfterListJumpAndSegmentSamplesChangingBackdrop() {
        val warm = mutableStateOf(true)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color) {
                    val action = TeakBarAction("按钮", deadlinerTabs.first().icon) {}
                    val segments = TeakHeaderSegments(listOf("任务", "习惯"), 0, {}, action, action,
                        modifier = Modifier.testTag("segment").systemMaterial())
                    TeakListPage("Deadliner", segments) {
                        items(16) {
                            Canvas(Modifier.fillMaxWidth().height(112.dp)) {
                                val tint = if (warm.value) Color.Red else Color.Blue
                                val stripe = 4.dp.toPx()
                                drawRect(tint)
                                var x = 0f
                                while (x < size.width) {
                                    drawRect(Color.Black, Offset(x, 0f), Size(stripe, size.height))
                                    x += stripe * 2
                                }
                            }
                        }
                    }
                }
            }
        }
        rule.onNode(hasScrollToIndexAction()).performScrollToIndex(5)
        val bounds = rule.onNodeWithTag("segment").fetchSemanticsNode().boundsInRoot
        val y = bounds.center.y.toInt()
        val left = (bounds.left - bounds.width * .16f).toInt()
        val right = (bounds.left - bounds.width * .02f).toInt()
        fun capture(): PixelMap {
            rule.waitForIdle()
            return rule.onRoot().captureToImage().toPixelMap()
        }
        val red = capture()
        fun contrast(yPx: Int): Float {
            val reds = (left until right).map { red[it, yPx].red }
            return reds.max() - reds.min()
        }
        // 顶栏左侧避开按钮；同一条纹在列表正文中仍应保留原有对比度。
        val raw = contrast(red.height / 2)
        assertTrue("Body stripe contrast: $raw", raw > .85f)
        val frosted = contrast(y)
        assertTrue("Header stripe contrast: $frosted", frosted < raw * .6f)

        rule.runOnIdle { warm.value = false }
        val blue = capture()
        // 只换背景，不动列表与控件；在未选中槽位内取样，避开文字和边缘。
        val xs = (bounds.left + bounds.width * .68f).toInt()..(bounds.left + bounds.width * .82f).toInt()
        fun responseAt(fraction: Float): Double {
            val row = (bounds.top + bounds.height * fraction).toInt()
            return xs.map { x ->
                val warmPixel = red[x, row]
                val coolPixel = blue[x, row]
                ((warmPixel.red - coolPixel.red) + (coolPixel.blue - warmPixel.blue)) / 2.0
            }.average()
        }
        val upper = responseAt(.18f)
        val lower = responseAt(.82f)
        assertTrue("Segment should sample the changing page: $upper", upper > .01)
        // 同一背景在凝光顶栏下缘保留更多色彩。直接取原始列表会失去这个纵向渐变。
        assertTrue("Segment should follow the bar gradient: upper=$upper lower=$lower", lower > upper + 2.0 / 255)
    }

    @Test fun segmentTrackAndToolbarButtonsShareFillAndCastShadow() {
        val overflow = mutableStateOf(false)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color) {
                    val action = TeakBarAction("对照按钮", deadlinerTabs.first().icon) {}
                    val labels = if (overflow.value) listOf("一", "二", "三", "四", "五") else listOf("一", "二")
                    val header = TeakHeaderSegments(labels, 0, {}, action, action,
                        modifier = Modifier.testTag("轨道").systemMaterial(),
                        maxDisplay = 3.toSegmentMaxDisplayNumber())
                    TeakListPage("同色背景", header) {
                        items(30) {
                            Canvas(Modifier.fillMaxWidth().height(100.dp)) { drawRect(Color(0xff8facc8)) }
                        }
                    }
                }
            }
        }
        for (channels in listOf(false, true)) {
            rule.runOnIdle { overflow.value = channels }
            rule.onNode(hasScrollToIndexAction()).performScrollToIndex(4)
            rule.waitForIdle()
            val track = rule.onNodeWithTag("轨道").fetchSemanticsNode().boundsInRoot
            val buttons = rule.onAllNodesWithContentDescription("对照按钮").fetchSemanticsNodes()
            check(buttons.size == 2)
            val pixels = rule.onRoot().captureToImage().toPixelMap()
            // 选中框固定在第一项（频道模式居中）。在右侧空白轨道与两侧按钮中线采样。
            val x = (track.left + track.width * .80f).toInt()
            for (button in buttons) for (fraction in listOf(.16f, .84f, 1.08f, 1.16f)) {
                val y = (track.top + track.height * fraction).toInt()
                val a = pixels[x, y]
                val b = pixels[button.boundsInRoot.center.x.toInt(), y]
                val delta = maxOf(kotlin.math.abs(a.red - b.red), kotlin.math.abs(a.green - b.green),
                    kotlin.math.abs(a.blue - b.blue))
                assertTrue("channels=$channels y=$fraction delta=$delta track=$a button=$b", delta < .055f)
            }
            val shadowY = (track.bottom + track.height * .08f).toInt()
            val clearX = ((track.right + buttons.maxOf { it.boundsInRoot.center.x }) / 2).toInt()
            assertTrue("Track must cast a shadow outside its bounds",
                pixels[clearX, shadowY].red - pixels[x, shadowY].red > .012f)
        }
    }
}
