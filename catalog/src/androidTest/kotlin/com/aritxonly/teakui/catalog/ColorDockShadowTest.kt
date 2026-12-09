package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.AdaptiveDock
import com.aritxonly.teakui.AdaptiveDockItem
import com.aritxonly.teakui.ActionTone
import com.aritxonly.teakui.LocalAdaptiveDockHeight
import com.aritxonly.teakui.TeakSegmentedBar
import com.aritxonly.teakui.TeakTabBar
import com.aritxonly.teakui.TeakAction
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.material.TeakGlassSurface
import com.aritxonly.teakui.material.TeakGlassIconButton
import com.aritxonly.teakui.systemMaterial
import com.aritxonly.teakui.toSegmentMaxDisplayNumber
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ColorDockShadowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private enum class Surface { Empty, Reference, Segment, OverflowSegment, Search, Disc, FadingDisc, IconButton }

    // COUI 2.1.0 FloatingNavigationBar 和 FloatingToolbar 都使用这组原生阴影参数。
    private val nativeShadow = Shadow(radius = 24.dp, color = Color.Black,
        offset = DpOffset(0.dp, 4.8.dp), alpha = 45f / 255f)

    private fun outside(bounds: Rect): List<Float> {
        val pixels = rule.onRoot().captureToImage().toPixelMap()
        // 沿底边中线采一条垂直剖面，避开圆角、面板填充与内部滑块。
        return listOf(.04f, .10f, .20f, .35f).flatMap { gap ->
            val y = (bounds.bottom + bounds.height * gap).toInt()
            val row = (-2..2).map { dx -> pixels[bounds.center.x.toInt() + dx, y] }
            listOf(row.map { it.red }, row.map { it.green }, row.map { it.blue }).map { it.average().toFloat() }
        }
    }

    @Composable
    private fun DrawSurface(state: Surface, bounds: Modifier) {
        when (state) {
            Surface.Empty -> Box(bounds)
            Surface.Reference -> Box(bounds.dropShadow(CircleShape, nativeShadow))
            Surface.Search -> Box(bounds.systemMaterial(interactive = true))
            Surface.IconButton -> TeakGlassIconButton({}, modifier = bounds, size = LocalAdaptiveDockHeight.current) {}
            Surface.Disc, Surface.FadingDisc -> TeakGlassSurface(bounds.systemMaterial(interactive = true), shape = CircleShape,
                materialAlpha = if (state == Surface.Disc) 1f else .5f) {}
            Surface.Segment, Surface.OverflowSegment -> {
                val labels = if (state == Surface.Segment) listOf("一", "二") else listOf("一", "二", "三", "四", "五")
                TeakSegmentedBar(labels, 0, {}, bounds.systemMaterial(), maxDisplay = 3.toSegmentMaxDisplayNumber())
            }
        }
    }

    @Test fun headerAndDetachedDockControlsMatchOneNativeFloatingShadow() {
        val dark = mutableStateOf(false)
        val surface = mutableStateOf(Surface.Empty)
        val dock = mutableStateOf(false)
        val items = bdFunTabs.take(2).map { AdaptiveDockItem(it.key, it.label, it.icon) }
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = dark.value) {
                    val background = if (dark.value) Color(0xff707070) else Color(0xffeeeeee)
                    Box(Modifier.fillMaxSize().background(background), contentAlignment = Alignment.Center) {
                        if (dock.value) AdaptiveDock(items, items.first().key, {}) {
                            DrawSurface(surface.value, Modifier.size(LocalAdaptiveDockHeight.current).testTag("sample"))
                        } else DrawSurface(surface.value, Modifier.size(168.dp, 40.dp).testTag("sample"))
                    }
                }
            }
        }
        fun sample(state: Surface): List<Float> {
            rule.runOnIdle { surface.value = state }
            rule.waitForIdle()
            return outside(rule.onNodeWithTag("sample").fetchSemanticsNode().boundsInRoot)
        }
        for (night in listOf(false, true)) {
            rule.runOnIdle { dark.value = night }
            for (inDock in listOf(false, true)) {
                rule.runOnIdle { dock.value = inDock }
                val empty = sample(Surface.Empty)
                val reference = sample(Surface.Reference)
                assertTrue("Missing reference shadow (dock=$inDock, dark=$night)", empty.first() - reference.first() > 2f / 255)
                val states = if (inDock) listOf(Surface.Search, Surface.Disc, Surface.IconButton, Surface.FadingDisc)
                    else listOf(Surface.Segment, Surface.OverflowSegment)
                for (state in states) {
                    val actual = sample(state)
                    for (i in actual.indices) {
                        val expected = if (state == Surface.FadingDisc) (empty[i] + reference[i]) / 2 else reference[i]
                        assertEquals("$state dark=$night sample=$i", expected, actual[i], 2f / 255)
                    }
                }
            }
        }
    }

    @Test fun resizingTheNativeDockKeepsThePhysicalShadowRadius() {
        val reference = mutableStateOf(true)
        val height = mutableStateOf(52.dp)
        val items = bdFunTabs.map { AdaptiveDockItem(it.key, it.label, it.icon) }
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = false) {
                    Box(Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center) {
                        // 两种高度下，三个原厂标签都会填满这个受限宽度，便于与同轮廓参照物比较。
                        val bounds = Modifier.size(140.dp, height.value).testTag("track")
                        CompositionLocalProvider(LocalAdaptiveDockHeight provides height.value) {
                            if (reference.value) Box(bounds.dropShadow(CircleShape, nativeShadow))
                            else AdaptiveDock(items, items.first().key, {}, modifier = bounds)
                        }
                    }
                }
            }
        }
        for (size in listOf(52.dp, 40.dp)) {
            rule.runOnIdle { height.value = size; reference.value = true }
            val expected = outside(rule.onNodeWithTag("track").fetchSemanticsNode().boundsInRoot)
            rule.runOnIdle { reference.value = false }
            val actual = outside(rule.onNodeWithTag("track").fetchSemanticsNode().boundsInRoot)
            expected.indices.forEach { assertEquals("Track height=$size sample=$it", expected[it], actual[it], 2f / 255) }
        }
    }

    @Test fun tintedAndNeutralDockAccessoriesCastTheSameShadow() {
        val tone = mutableStateOf(ActionTone.Neutral)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color, dark = false) {
                    Box(Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center) {
                        TeakTabBar(bdFunTabs, bdFunTabs.first().key, {},
                            TeakAction("独立按钮", bdFunTabs.first().icon, tone.value) {})
                    }
                }
            }
        }
        fun accessoryShadow() = outside(rule.onNodeWithContentDescription("独立按钮").fetchSemanticsNode().boundsInRoot)
        val neutral = accessoryShadow()
        rule.runOnIdle { tone.value = ActionTone.Accent }
        val accent = accessoryShadow()
        assertTrue("Missing neutral shadow", neutral.first() < .99f)
        neutral.indices.forEach { assertEquals("Accessory sample=$it", neutral[it], accent[it], 2f / 255) }
    }
}
