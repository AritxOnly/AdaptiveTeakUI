package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SystemMaterialTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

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
