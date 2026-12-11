package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.TeakContainer
import com.aritxonly.teakui.TeakTheme
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.teakContainerShape
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.settings.TeakPreferenceCard
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class ContainerRadiusTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun containersAndNativeCardsFollowTheNearestRadius() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        val radius = mutableStateOf(24.dp)
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakUITheme(mode = mode.value, dark = false) {
                    Column {
                        TeakTheme(cornerRadius = radius.value) {
                            TeakTheme { Sample("inherited") }
                            TeakTheme(cornerRadius = 0.dp) { Sample("square") }
                            Sample("sibling", nativeCard = true)
                        }
                    }
                }
            }
        }
        for (theme in listOf(ThemeMode.Hyper, ThemeMode.Color, ThemeMode.Origin)) {
            rule.runOnIdle { mode.value = theme }
            for (value in listOf(24.dp, 0.dp)) {
                rule.runOnIdle { radius.value = value }
                for (tag in listOf("inherited", "square", "sibling")) {
                    val pixels = rule.onNodeWithTag(tag).captureToImage().toPixelMap()
                    val corner = if (value == 0.dp || tag == "square") Color.Green else Color.Magenta
                    assertEquals("$theme $tag $value at corner", corner, pixels[1, 1])
                    assertEquals(Color.Green, pixels[pixels.width / 2, pixels.height / 2])
                }
            }
        }
    }

    @Test fun themeCanHostAContainerAtTheRoot() {
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakTheme(cornerRadius = 0.dp) {
                    TeakContainer(Modifier.size(64.dp).testTag("root")) {
                        Box(Modifier.fillMaxSize().background(Color.Green))
                    }
                }
            }
        }
        assertEquals(Color.Green, rule.onNodeWithTag("root").captureToImage().toPixelMap()[1, 1])
    }

    @Test fun joinedRowsHaveSquareInnerCorners() {
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakTheme(cornerRadius = 24.dp) {
                    Box(Modifier.size(64.dp).background(Color.Magenta).testTag("row")) {
                        TeakContainer(Modifier.fillMaxSize(), color = Color.Green,
                            shape = teakContainerShape(roundBottom = false)) {}
                    }
                }
            }
        }
        val pixels = rule.onNodeWithTag("row").captureToImage().toPixelMap()
        assertEquals(Color.Magenta, pixels[1, 1])
        assertEquals(Color.Green, pixels[1, pixels.height - 2])
    }

    @Composable private fun Sample(tag: String, nativeCard: Boolean = false) {
        Box(Modifier.size(64.dp).background(Color.Magenta).testTag(tag)) {
            if (nativeCard) {
                TeakPreferenceCard(Modifier.fillMaxSize()) {
                    Box(Modifier.fillMaxSize().background(Color.Green))
                }
            } else {
                TeakContainer(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    Box(Modifier.fillMaxSize().background(Color.Green))
                }
            }
        }
    }
}
