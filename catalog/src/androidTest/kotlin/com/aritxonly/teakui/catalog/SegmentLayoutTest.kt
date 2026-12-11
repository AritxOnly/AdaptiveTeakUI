package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.TeakSegmentedBar
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.navigation.AdaptiveScrollableTabs
import com.aritxonly.teakui.toSegmentMaxDisplayNumber
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SegmentLayoutTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun fullWidthShowsAllLabelsAndIgnoresVisibleLimits() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        val width = mutableStateOf(324.dp)
        var selected by mutableIntStateOf(0)
        val labels = listOf("推荐", "直播", "热门", "番剧", "影视")
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakUITheme(mode.value, dark = false) {
                    Column(Modifier.width(width.value)) {
                        TeakSegmentedBar(labels, selected, { selected = it }, Modifier.testTag("native"),
                            maxDisplay = 3.toSegmentMaxDisplayNumber(), fullWidth = true)
                        AdaptiveScrollableTabs(labels, selected, { selected = it }, Modifier.testTag("pager"),
                            scrollable = true, maxVisibleItems = 3, fullWidth = true)
                    }
                }
            }
        }
        for (theme in listOf(ThemeMode.Hyper, ThemeMode.Color, ThemeMode.Origin)) {
            rule.runOnIdle { mode.value = theme }
            for (available in listOf(324.dp, 280.dp)) {
                rule.runOnIdle { width.value = available }
                for (tag in listOf("native", "pager")) {
                    rule.runOnIdle { selected = 0 }
                    rule.onNodeWithTag(tag).assertWidthIsEqualTo(available)
                    for (label in labels) {
                        rule.onNode(hasText(label) and hasAnyAncestor(hasTestTag(tag))).assertIsDisplayed()
                    }
                    rule.onNode(hasText(labels.last()) and hasAnyAncestor(hasTestTag(tag))).performClick()
                    rule.runOnIdle { assertEquals(labels.lastIndex, selected) }
                }
            }
        }
    }

    @Test fun hyperAndOriginIndicatorsUseTheThemePrimary() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        val accent = mutableStateOf(Color.Red)
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakUITheme(mode.value, dark = false, accentColor = accent.value) {
                    Box(Modifier.width(300.dp)) {
                        AdaptiveScrollableTabs(listOf("甲", "乙", "丙"), 0, {}, Modifier.testTag("channels"),
                            fullWidth = true)
                    }
                }
            }
        }
        for (theme in listOf(ThemeMode.Hyper, ThemeMode.Origin)) {
            rule.runOnIdle { mode.value = theme }
            for (primary in listOf(Color.Red, Color.Blue)) {
                rule.runOnIdle { accent.value = primary }
                val image = rule.onNodeWithTag("channels").captureToImage().toPixelMap()
                assertEquals(primary, image[image.width / 12, image.height / 2])
            }
        }
    }
}
