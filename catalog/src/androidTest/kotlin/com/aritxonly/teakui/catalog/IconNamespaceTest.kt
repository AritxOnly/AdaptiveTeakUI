package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.icons.WeightRole
import com.aritxonly.teakui.icons.weight
import com.aritxonly.teakui.icons.scale
import com.aritxonly.teakui.icons.enforceWeight
import com.aritxonly.teakui.icons.AppGlyph
import com.aritxonly.teakui.icons.TeakIcons
import com.aritxonly.teakui.icons.enforceCOUIIcons
import com.aritxonly.teakui.icons.lucide.CameraDuotone
import io.github.suqi8.coui.kmp.icon.extended.Search
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class IconNamespaceTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun currentThemeRecomposesWhileExplicitDirectoriesStayFixed() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        rule.activityRule.scenario.onActivity { host ->
            host.setContent {
                CompositionLocalProvider(LocalTeakThemeMode provides mode.value) {
                    val fixed = when (mode.value) {
                        ThemeMode.Color -> TeakIcons.Color
                        ThemeMode.Origin -> TeakIcons.Origin
                        else -> TeakIcons.Hyper
                    }
                    val back = TeakIcons.Back
                    val search = TeakIcons.Search
                    val weighted = search.weight(ws = mapOf(WeightRole.Origin to 400, WeightRole.Hyper to 500))
                    val forced = search.enforceCOUIIcons()
                    val camera = TeakIcons.CameraDuotone
                    val forcedCamera = camera.enforceCOUIIcons()
                    SideEffect {
                        assertSame(fixed.Back, back)
                        assertSame(fixed.Search, search)
                        assertSame(when (mode.value) {
                            ThemeMode.Origin -> search.enforceWeight(400)
                            ThemeMode.Hyper -> search.enforceWeight(500)
                            else -> search
                        }, weighted)
                        assertSame(if (mode.value == ThemeMode.Color) TeakIcons.coui.Search else search, forced)
                        assertSame(fixed.CameraDuotone, camera)
                        assertSame(camera, forcedCamera)
                    }
                }
            }
        }
        for (newMode in listOf(ThemeMode.Color, ThemeMode.Origin, ThemeMode.Hyper)) {
            rule.runOnIdle { mode.value = newMode }
            rule.waitForIdle()
        }
    }

    @Test fun drawableResourcesRenderWithTheirOwnPixelsOrAnExplicitTint() {
        rule.activityRule.scenario.onActivity { host ->
            host.setContent {
                Column {
                    Image(TeakIcons.resourceFrom(R.drawable.teak_icon_test_bitmap), null,
                        Modifier.size(32.dp).testTag("bitmap"))
                    Image(TeakIcons.resourceFrom(android.R.color.white), null,
                        Modifier.size(32.dp).testTag("color"))
                    for (useExtension in listOf(false, true)) {
                        val painter = if (useExtension) TeakIcons.resourceFrom(R.drawable.teak_icon_test_bitmap).scale(.5f)
                            else TeakIcons.resourceFrom(R.drawable.teak_icon_test_bitmap, scale = .5f)
                        Image(painter, null, Modifier.size(32.dp).background(Color.Magenta).testTag("scaled-$useExtension"))
                    }
                    AppGlyph(TeakIcons.resourceFrom(R.drawable.svg_interface), Color.Red,
                        Modifier.testTag("vector"), size = 32.dp)
                }
            }
        }
        assertEquals(Color.Green, rule.onNodeWithTag("bitmap").captureToImage().toPixelMap()[1, 1])
        assertEquals(Color.White, rule.onNodeWithTag("color").captureToImage().toPixelMap()[1, 1])
        val direct = rule.onNodeWithTag("scaled-false").captureToImage().toPixelMap()
        val extension = rule.onNodeWithTag("scaled-true").captureToImage().toPixelMap()
        assertEquals(Color.Magenta, extension[1, 1])
        assertEquals(Color.Green, extension[extension.width / 2, extension.height / 2])
        assertEquals(direct.width, extension.width)
        for (y in 0 until direct.height) for (x in 0 until direct.width) assertEquals(direct[x, y], extension[x, y])
        val pixels = rule.onNodeWithTag("vector").captureToImage().toPixelMap()
        assertTrue((0 until pixels.height).any { y ->
            (0 until pixels.width).any { x -> pixels[x, y].let { it.red > .9f && it.green < .1f && it.blue < .1f } }
        })
    }
}
