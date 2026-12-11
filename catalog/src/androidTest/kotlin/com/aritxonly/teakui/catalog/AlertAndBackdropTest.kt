package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import kotlin.math.abs
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class AlertAndBackdropTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun colorWindowAlertKeepsCustomActionsInsideTheCard() {
        val dark = mutableStateOf(false)
        val show = mutableStateOf(true)
        rule.activityRule.scenario.onActivity { activity ->
            activity.setContent {
                TeakUITheme(ThemeMode.Color, dark.value) {
                    com.aritxonly.teakui.modal.AlertDialog(
                        show = show.value,
                        onDismissRequest = { show.value = false },
                        modifier = Modifier.testTag("card"),
                        miuixTitle = "删除会话？",
                        miuixSummary = "删除后可以重新发起私信。",
                        confirmButton = {
                            com.aritxonly.teakui.modal.TextButton(
                                onClick = { show.value = false }, miuixText = "删除",
                            ) {}
                        },
                        dismissButton = {
                            com.aritxonly.teakui.modal.TextButton(
                                onClick = { show.value = false }, miuixText = "取消",
                            ) {}
                        },
                    )
                }
            }
        }
        for (night in listOf(false, true)) {
            rule.runOnIdle { dark.value = night; show.value = true }
            val card = rule.onNodeWithTag("card").getUnclippedBoundsInRoot()
            val cancel = rule.onNode(hasClickAction() and hasText("取消")).getUnclippedBoundsInRoot()
            val delete = rule.onNode(hasClickAction() and hasText("删除")).getUnclippedBoundsInRoot()
            assertTrue(cancel.left - card.left >= 15.dp)
            assertTrue(card.right - delete.right >= 15.dp)
            assertTrue(card.bottom - maxOf(cancel.bottom, delete.bottom) >= 15.dp)
            rule.onNode(hasClickAction() and hasText("取消")).performClick()
        }
    }

    @Test fun presetActionsHaveTheSameOrderAndDispatchInBothThemes() {
        for (mode in supportedModes) {
            rule.runOnUiThread { rule.activity.setContent { key(mode) { Catalog("components/feedback", mode) } } }
            fun open() = rule.onNodeWithText("确认对话框").performClick()
            fun button(label: String) = rule.onNode(hasClickAction() and hasText(label))
            open()
            val (warning, error, cancel, confirm) = listOf("退回修改", "删除记录", "取消", "确认完成").map {
                button(it).assertIsDisplayed().fetchSemanticsNode().boundsInRoot
            }
            assertTrue(warning.bottom <= error.top && error.bottom <= cancel.top)
            assertTrue(abs(cancel.top - confirm.top) < 2 && cancel.right <= confirm.left)
            assertTrue(abs(confirm.width - cancel.width) < 2)
            for (action in listOf(warning, error)) {
                assertTrue(abs(action.left - cancel.left) < 2 && abs(action.right - confirm.right) < 2)
            }
            fun fill(label: String): Color {
                val pixels = button(label).captureToImage().toPixelMap()
                return pixels[pixels.width / 5, pixels.height / 2]
            }
            for (label in listOf("取消", "退回修改")) {
                val c = fill(label)
                assertTrue("$mode $label must be neutral: $c",
                    maxOf(c.red, c.green, c.blue) - minOf(c.red, c.green, c.blue) < .1f)
            }
            val primary = fill("确认完成")
            val danger = fill("删除记录")
            assertTrue("$mode primary=$primary", primary.blue > primary.red + .25f)
            assertTrue("$mode error=$danger", danger.red > danger.blue + .25f)
            for ((label, expected) in listOf("取消" to "待确认", "退回修改" to "待修改",
                "删除记录" to "已删除", "确认完成" to "已完成")) {
                button(label).performClick()
                rule.onAllNodesWithText(expected).onFirst().assertIsDisplayed()
                if (label != "确认完成") open()
            }
        }
    }

    @Test fun colorMaterialBlursStripesAndRespondsToChangingBackdrop() {
        val warm = mutableStateOf(false)
        rule.runOnUiThread {
            rule.activity.setContent {
                TeakUITheme(ThemeMode.Color) {
                    TeakListPage("采样验证", bottomBar = {
                        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Box(Modifier.weight(1f).height(48.dp).background(TeakUI.colors.surface, CircleShape).testTag("flat"))
                            Box(Modifier.weight(1f).height(48.dp).systemMaterial().testTag("material"))
                        }
                    }) {
                        item {
                            Canvas(Modifier.fillMaxWidth().height(1400.dp)) {
                                val stripe = 3.dp.toPx()
                                drawRect(if (warm.value) Color.Red else Color.Blue)
                                var x = 0f
                                while (x < size.width) {
                                    drawRect(Color.Black, Offset(x, 0f), Size(stripe, size.height))
                                    x += 2 * stripe
                                }
                            }
                        }
                    }
                }
            }
        }
        val bounds = rule.onNodeWithTag("material").fetchSemanticsNode().boundsInRoot
        val flat = rule.onNodeWithTag("flat").fetchSemanticsNode().boundsInRoot.center
        fun capture() = rule.onRoot().captureToImage().toPixelMap()
        val blue = capture()
        rule.runOnIdle { warm.value = true }
        val red = capture()
        val xs = (bounds.left + bounds.width / 4).toInt()..(bounds.right - bounds.width / 4).toInt()
        val y = bounds.center.y.toInt()
        val raw = xs.map { red[it, (bounds.top - bounds.height / 2).toInt()].red }
        val sampled = xs.map { red[it, y].red }
        assertTrue("Expected sharp source stripes", raw.max() - raw.min() > .8f)
        assertTrue("Expected blurred stripes inside capsule", sampled.max() - sampled.min() < .12f)
        val response = xs.map { x ->
            (red[x, y].red - blue[x, y].red + blue[x, y].blue - red[x, y].blue) / 2.0
        }.average()
        assertTrue("Expected backdrop hue inside capsule, response=$response", response > .035)
        assertTrue(red[flat.x.toInt(), flat.y.toInt()] == blue[flat.x.toInt(), flat.y.toInt()])
    }
}
