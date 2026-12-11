package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import com.aritxonly.teakui.chrome.LocalTopBarButtonMaterialProgress
import com.aritxonly.teakui.chrome.LocalTopBarScrollProgress
import com.aritxonly.teakui.chrome.ProgressiveTopBarMaterial
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SystemMaterialTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun topBarToolGlassFollowsScrollOnlyInHyper() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        val progress = mutableFloatStateOf(0f)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(mode.value, dark = false) {
                    Column {
                        Box {
                            TeakOverlayTopBarMaterial(scrollProgress = progress.floatValue) {
                                Text("overlay ${LocalTopBarButtonMaterialProgress.current.value}")
                            }
                        }
                        CompositionLocalProvider(LocalTopBarScrollProgress provides progress.floatValue) {
                            ProgressiveTopBarMaterial(includeStatusBar = false) {
                                Text("progressive ${LocalTopBarButtonMaterialProgress.current.value}")
                            }
                        }
                    }
                }
            }
        }
        for (theme in listOf(ThemeMode.Hyper, ThemeMode.Color, ThemeMode.Origin)) {
            rule.runOnIdle { mode.value = theme }
            for (offset in listOf(0f, .5f, 1f)) {
                rule.runOnIdle { progress.floatValue = offset }
                val toolProgress = if (theme == ThemeMode.Hyper) offset else 1f
                rule.onNodeWithText("overlay $toolProgress").assertIsDisplayed()
                rule.onNodeWithText("progressive $toolProgress").assertIsDisplayed()
            }
        }
    }

    @Test fun ordinaryBoxKeepsItsSizeAndInputInChromeAndPageContent() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        var clicks = 0
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(mode.value) {
                    val capsule: @Composable (String) -> Unit = { tag ->
                        Box(Modifier.size(60.dp, 42.dp).systemMaterial(interactive = tag == "chrome").testTag(tag).clickable { clicks++ })
                    }
                    TeakListPage("示例", bottomBar = {
                        Box(Modifier.navigationBarsPadding()) { capsule("chrome") }
                    }) { item { capsule("body") } }
                }
            }
        }
        for (theme in supportedModes) {
            rule.runOnIdle { mode.value = theme }
            for (tag in listOf("chrome", "body")) {
                rule.onNodeWithTag(tag).assertIsDisplayed().assertWidthIsEqualTo(60.dp)
                    .assertHeightIsEqualTo(42.dp).performTouchInput { click() }
            }
        }
        rule.runOnIdle { assertEquals(2 * supportedModes.size, clicks) }
    }
}
