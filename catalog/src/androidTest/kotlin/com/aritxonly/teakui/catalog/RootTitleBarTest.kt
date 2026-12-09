package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.chrome.*
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import kotlin.math.abs

class RootTitleBarTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun listTitleUsesNativeColorAlignmentAndKeepsHyperCentered() {
        val mode = mutableStateOf(ThemeMode.Color)
        var actionClicks = 0
        rule.runOnUiThread {
            rule.activity.setContent {
                val list = rememberLazyListState()
                TeakUITheme(mode.value) {
                    CompositionLocalProvider(
                        LocalWideFoldTopBarOverride provides false,
                        LocalLayoutDirection provides LayoutDirection.Ltr,
                    ) {
                        val page = rememberTeakPageScrollState()
                        TeakRootPage(
                            bar = TeakRootBar("设置", {}, showBack = false, slots = TeakRootBarSlots(
                                actions = { Text("操作", Modifier.clickable { actionClicks++ }.padding(8.dp)) },
                            )),
                            transition = TeakRootTransition(),
                            overlays = TeakRootOverlays(),
                            pageState = page,
                            modifier = Modifier.testTag("page"),
                        ) {
                            TrackTeakPageScroll(list, page)
                            LazyColumn(Modifier.fillMaxSize().testTag("list"), state = list) {
                                item { TeakLargeTitle("设置", pageState = page) }
                                items(60) { Spacer(Modifier.height(60.dp)) }
                            }
                        }
                    }
                }
            }
        }
        val list = rule.onNodeWithTag("list")
        val page = rule.onNodeWithTag("page")
        val bounds = page.fetchSemanticsNode().boundsInRoot
        val title = hasText("设置")
        fun titleBounds() = rule.onAllNodes(title, useUnmergedTree = true)
            .fetchSemanticsNodes().map { it.boundsInRoot }.filter { !it.isEmpty }

        // COUI 自己测量收展两种标题；列表的首项只保留空间，不能再绘制一份。
        rule.onAllNodes(title and hasAnyAncestor(hasTestTag("list")), useUnmergedTree = true)
            .assertCountEquals(0)
        val expandedY = titleBounds().maxOf { it.center.y }
        list.performScrollToIndex(28)
        val collapsed = titleBounds()
        assertTrue(collapsed.isNotEmpty())
        assertTrue(collapsed.all { it.center.x < bounds.left + bounds.width * .4f })
        assertTrue(collapsed.maxOf { it.center.y } < expandedY)

        val action = rule.onNodeWithText("操作")
        action.performTouchInput { click() }
        rule.runOnIdle { assertEquals(1, actionClicks) }
        val actionCenterY = action.fetchSemanticsNode().boundsInRoot.center.y
        page.performTouchInput { click(Offset(bounds.width * .65f, actionCenterY - bounds.top)) }
        assertEquals(expandedY, titleBounds().maxOf { it.center.y }, 1f)

        list.performScrollToIndex(28)
        rule.runOnIdle { mode.value = ThemeMode.Hyper }
        val hyper = titleBounds().single()
        assertTrue(abs(hyper.center.x - bounds.center.x) <= 2f)
    }
}
