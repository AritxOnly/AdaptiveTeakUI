package com.aritxonly.teakui.catalog

import android.graphics.Bitmap
import android.os.SystemClock
import androidx.activity.compose.setContent
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.aritxonly.teakui.ThemeMode
import org.junit.Assume.assumeNotNull
import org.junit.Rule
import org.junit.Test
import java.io.File

class CatalogScreenshots {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun capture() {
        val args = InstrumentationRegistry.getArguments()
        val profile = args.getString("shotProfile")
        assumeNotNull(profile)
        val mode = ThemeMode.valueOf(requireNotNull(args.getString("shotTheme")))
        val dir = File(rule.activity.getExternalFilesDir(null), "review/$profile/${mode.name}")
        dir.mkdirs()
        val index = File(dir, "pages.tsv")
        index.writeText("")
        val pages = demoPages + bdFunPages(rule.activity) + deadlinerSettings + corePages + introPages
        val route = mutableStateOf("home" to 0)
        rule.runOnUiThread { rule.activity.setContent {
            key(route.value) { Catalog(route.value.first, mode) }
        } }
        fun open(id: String) {
            rule.runOnIdle { route.value = id to route.value.second + 1 }
            rule.onAllNodesWithText(pages.single { it.id == id }.title, useUnmergedTree = true).onFirst().assertExists()
        }
        fun shot(id: String, title: String) {
            rule.mainClock.advanceTimeBy(750)
            rule.waitForIdle()
            // 等待界面帧实际提交，避免自动化看到新语义树时仍截到旧页面。
            val frame = java.util.concurrent.CountDownLatch(1)
            rule.runOnUiThread {
                val view = rule.activity.window.decorView
                view.viewTreeObserver.registerFrameCommitCallback { frame.countDown() }
                view.invalidate()
            }
            check(frame.await(5, java.util.concurrent.TimeUnit.SECONDS)) { "Frame not submitted on $id" }
            SystemClock.sleep(if (profile == "segments") 650 else 260)
            val automation = InstrumentationRegistry.getInstrumentation().uiAutomation
            val windowDump = android.os.ParcelFileDescriptor.AutoCloseInputStream(
                automation.executeShellCommand("dumpsys window")
            ).bufferedReader().use { it.readText() }
            val focus = windowDump.lineSequence().firstOrNull { "mCurrentFocus=" in it }.orEmpty()
            check("Window{" in focus && "Application Not Responding" !in focus &&
                (rule.activity.packageName in focus || "PopupWindow" in focus || "Dialog" in focus)) {
                "Screenshot obscured on $id: $focus"
            }
            val bitmap = checkNotNull(automation.takeScreenshot())
            val file = File(dir, id.replace('/', '-') + ".png")
            file.outputStream().use { check(bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)) }
            bitmap.recycle()
            index.appendText("$id\t$title\t${file.name}\n")
        }
        fun click(text: String) {
            rule.onAllNodesWithText(text, useUnmergedTree = true).onLast().performClick()
            rule.mainClock.advanceTimeBy(750)
            rule.waitForIdle()
        }
        when (profile) {
            "pages" -> pages.forEach { page -> open(page.id); shot(page.id, page.title) }
            "segments" -> {
                open("bd/home")
                SystemClock.sleep(650)
                shot("bd-home", "bdFun 首页")
                val role = SemanticsMatcher.expectValue(androidx.compose.ui.semantics.SemanticsProperties.Role,
                    androidx.compose.ui.semantics.Role.Tab)
                fun tab(label: String) = rule.onNode(role and (hasText(label) or hasAnyDescendant(hasText(label))))
                val tabs = rule.onNodeWithTag("bd-channels")
                tabs.performTouchInput {
                    down(androidx.compose.ui.geometry.Offset(width * .83f, centerY))
                    for (i in 1..16) moveTo(androidx.compose.ui.geometry.Offset(
                        width * (.83f - .64f * i / 16), centerY), delayMillis = 25)
                    advanceEventTime(240)
                    up()
                }
                val channel = listOf("推荐", "直播", "番剧", "热门", "影视").single {
                    rule.onAllNodesWithText(it + "频道").fetchSemanticsNodes().isNotEmpty()
                }
                check(channel == "番剧") { "Drag settled on $channel" }
                shot("bd-drag", "bdFun 横向拖动吸附至番剧")
                for (label in listOf("热门", "影视")) {
                    tab(label).performTouchInput { click() }
                    rule.onNodeWithText(label + "频道").assertExists()
                }
                shot("bd-film", "bdFun 影视频道")
                click("最多显示")
                click("5 项")
                for (label in listOf("推荐", "直播", "番剧", "热门", "影视")) tab(label).assertIsDisplayed()
                tab("推荐").performTouchInput { click() }
                rule.onNodeWithText("推荐频道").assertExists()
                shot("bd-all", "bdFun 五项全部显示")
                click("最多显示")
                rule.onNodeWithText("2 项").assertDoesNotExist()
                rule.onNodeWithText("4 项").assertDoesNotExist()
                click("1 项")
                tab("推荐").assertIsDisplayed()
                shot("bd-one", "bdFun 单项可见")
                open("tasks")
                shot("deadline-top", "Deadliner 回顶")
                rule.onNode(hasScrollToIndexAction()).performScrollToIndex(3)
                shot("deadline-scroll", "Deadliner 滚动 · 系统材质")
                rule.onNodeWithContentDescription("筛选").performTouchInput { click() }
                rule.onNodeWithText("关闭顶栏材质").performTouchInput { click() }
                rule.mainClock.advanceTimeBy(900)
                rule.waitForIdle()
                SystemClock.sleep(400)
                rule.onNodeWithContentDescription("筛选").performTouchInput { click() }
                rule.onNodeWithText("开启顶栏材质").assertExists()
                rule.onNodeWithText("全部").performClick()
                shot("deadline-flat", "Deadliner 同一位置 · 关闭系统材质")
                tab("习惯").performClick()
                rule.onNodeWithText("每日打卡").assertExists()
            }
            "components" -> {
                open("components/material")
                click("暖色背景")
                shot("warm", "普通 Box · 暖色采样")
                open("components/preferences")
                click("提前通知")
                shot("picker", "设置行 · 下拉选项")
                open("components/layout")
                click("网格")
                rule.onNodeWithText("teakScroll(LazyGridState)").assertExists()
                shot("grid", "自定义页面 · 网格")
                click("列表")
                rule.onNodeWithText("teakScroll(LazyListState)").assertExists()
                shot("list", "自定义页面 · 列表")
                open("components/feedback")
                click("确认对话框")
                rule.onNodeWithText("确认完成").assertExists()
                shot("alert", "反馈 · 确认对话框")
                click("确认完成")
                rule.onAllNodesWithText("已完成").onFirst().assertExists()
                click("底部面板")
                shot("sheet", "反馈 · 底部面板")
            }
            "material" -> {
                open("tasks")
                rule.onNodeWithContentDescription("筛选").assertExists()
                SystemClock.sleep(650)
                shot("tasks", "Deadliner 首页 · 任务")
                rule.onNode(hasScrollToIndexAction()).performScrollToIndex(3)
                shot("scroll", "分类任务卡经过底栏")
                val tabRole = SemanticsMatcher.expectValue(androidx.compose.ui.semantics.SemanticsProperties.Role,
                    androidx.compose.ui.semantics.Role.Tab)
                rule.onNode(tabRole and (hasText("习惯") or hasAnyDescendant(hasText("习惯")))).performClick()
                rule.onNodeWithText("每日打卡").assertExists()
                shot("habits", "Deadliner 首页 · 习惯")
                rule.onNodeWithContentDescription("筛选").performTouchInput { click() }
                rule.onNodeWithText("仅未完成").performClick()
                rule.onNodeWithContentDescription("设置").performTouchInput { click() }
                rule.onAllNodesWithText("Deadliner 设置").onFirst().assertExists()
            }
            "wide" -> {
                open("overview"); shot("rail", "宽屏导航 · 概览")
                open("components/navigation"); shot("navigation", "分段与导航 · 宽屏侧栏")
            }
            "dark" -> {
                open("bd/settings/appearance")
                shot("appearance", "深色 · 外观与显示")
                open("tasks")
                shot("tasks", "深色 · 任务与独立按钮")
            }
            "details" -> {
                for (app in listOf("bdFun", "Deadliner")) {
                    open("dock")
                    if (app == "bdFun") { click("应用场景"); click(app) }
                    for ((tone, label) in listOf("none" to "无独立按钮", "neutral" to "中性", "accent" to "主题色")) {
                        if (tone != "none") { click("独立按钮"); click(label) }
                        if (tone != "none") {
                            val actionLabel = if (app == "bdFun") "搜索" else "新建任务"
                            rule.onNodeWithContentDescription(actionLabel).assertIsDisplayed()
                        }
                        shot("$app-$tone", "$app 底栏 · $label")
                    }
                }
                open("bd/settings/appearance")
                rule.onNode(hasScrollToIndexAction()).performTouchInput { swipeUp() }
                shot("scrolled", "外观与显示 · 上滑顶栏")
                rule.onNodeWithContentDescription("搜索当前分类").performTouchInput { click() }
                shot("search-category", "外观与显示 · 分类内搜索")
                open("bd/settings/appearance")
                click("界面风格")
                shot("picker", "外观与显示 · 下拉选项")
                open("modal_lab")
                click("打开确认对话框")
                rule.onAllNodesWithText("清除", useUnmergedTree = true).onLast().assertExists()
                shot("dialog", "弹层 · 确认对话框")
                open("modal_lab")
                click("打开底部面板")
                rule.onAllNodesWithText("完成", useUnmergedTree = true).onLast().assertExists()
                shot("sheet", "弹层 · 底部面板")
            }
            else -> error("Unknown screenshot profile $profile")
        }
    }
}
