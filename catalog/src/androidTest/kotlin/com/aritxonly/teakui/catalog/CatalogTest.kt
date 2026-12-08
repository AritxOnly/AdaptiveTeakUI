package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.supportedModes
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class CatalogTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun everyPageRendersInBothThemes() {
        val pages = demoPages + bdFunPages(rule.activity) + deadlinerSettings + corePages + introPages
        val ids = pages.map { it.id }.toSet()
        assertEquals(ids.size, pages.size)
        pages.flatMap { it.groups }.flatMap { it.rows }.filterIsInstance<Entry.Link>().forEach {
            check(it.target in ids) { "Unknown link ${it.target}" }
        }
        var selection by mutableStateOf("home" to ThemeMode.Hyper)
        rule.runOnUiThread { rule.activity.setContent {
            key(selection) { Catalog(start = selection.first, initialMode = selection.second) }
        } }
        for (mode in supportedModes) for (page in pages) {
            rule.runOnIdle { selection = page.id to mode }
            rule.onAllNodesWithText(page.title, useUnmergedTree = true).onFirst().assertExists()
        }
    }

    @Test fun switchThemeThroughSettings() {
        rule.runOnUiThread { rule.activity.setContent { Catalog(initialMode = ThemeMode.Hyper) } }
        rule.onNodeWithText("主题").performClick()
        rule.onAllNodesWithText("Color", useUnmergedTree = true).onLast().performClick()
        rule.onNodeWithText("bdFun 设置").performClick()
        rule.onNodeWithText("外观与显示").performClick()
        rule.onNodeWithText("色彩风格").assertExists()
        rule.onNodeWithText("Hyper 蓝", useUnmergedTree = true).assertExists()
    }

    @Test fun hyperCategoryToolbarSurvivesSearchAndReturnToTop() {
        rule.runOnUiThread { rule.activity.setContent { Catalog("bd/settings/appearance", ThemeMode.Hyper) } }
        val list = rule.onNode(hasScrollToIndexAction())
        list.performScrollToIndex(2)
        rule.onAllNodesWithText("外观与显示", useUnmergedTree = true).onFirst().assertIsDisplayed()
        rule.onNodeWithContentDescription("搜索当前分类").performTouchInput { click() }
        rule.onNode(hasSetTextAction()).performTextInput("震动")
        rule.onNode(hasText("震动") and hasSetTextAction().not(), useUnmergedTree = true).assertIsDisplayed()
        rule.onNodeWithText("色彩风格").assertDoesNotExist()
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        list.performScrollToIndex(0)
        rule.onNodeWithText("色彩风格").assertIsDisplayed()
    }

    @Test fun modalActionsReachTheirPageState() {
        for (mode in supportedModes) {
            rule.runOnUiThread { rule.activity.setContent { key(mode) { Catalog("modal_lab", mode) } } }
            rule.onNodeWithText("打开确认对话框").performClick()
            rule.onAllNodesWithText("清除", useUnmergedTree = true).onLast().performClick()
            rule.onNodeWithText("已清除", useUnmergedTree = true).assertExists()
            rule.onNodeWithText("打开底部面板").performClick()
            rule.onNodeWithText("完成", useUnmergedTree = true).performClick()
            rule.onNodeWithText("打开底部面板").assertExists()
        }
    }

    @Test fun detachedActionLeavesTabSelected() {
        for (mode in supportedModes) {
            rule.runOnUiThread { rule.activity.setContent { key(mode) { Catalog("dock", mode) } } }
            val overview = SemanticsMatcher.expectValue(
                androidx.compose.ui.semantics.SemanticsProperties.Role, androidx.compose.ui.semantics.Role.Tab) and
                (hasText("概览") or hasContentDescription("概览"))
            rule.onNode(overview).performClick()
            rule.onNode(overview).assertIsSelected()
            rule.onAllNodesWithContentDescription("新建任务").assertCountEquals(0)
            rule.onNodeWithText("独立按钮").performClick()
            rule.onAllNodesWithText("主题色", useUnmergedTree = true).onLast().performClick()
            rule.onNodeWithContentDescription("新建任务").performClick()
            rule.onNodeWithText("任务名称", useUnmergedTree = true).assertExists()
            rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
            rule.onNode(overview).assertIsSelected()
            rule.onNodeWithText("独立按钮").performClick()
            rule.onAllNodesWithText("中性", useUnmergedTree = true).onLast().performClick()
            rule.onNodeWithContentDescription("新建任务").assertExists()
        }
    }
}

