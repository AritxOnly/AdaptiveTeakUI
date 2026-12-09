package com.aritxonly.teakui.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aritxonly.teakui.*
import com.aritxonly.teakui.icons.teakBackIcon
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.*

private val exhibits = listOf(
    Triple("material", "基础容器与材质", "Modifier.systemMaterial()"),
    Triple("preferences", "设置行与表单", "开关、下拉、展开与输入"),
    Triple("controls", "基础控件", "按钮、开关、复选框与滑块"),
    Triple("navigation", "分段与导航", "频道、Tab 与独立按钮"),
    Triple("layout", "滚动页面", "Column、列表与网格"),
    Triple("feedback", "对话框与面板", "确认、取消与提交"),
)

@Composable
internal fun ComponentGallery(page: MockPage, mode: ThemeMode, setMode: (ThemeMode) -> Unit,
    open: (String) -> Unit, back: () -> Unit) {
    when (page.id.substringAfterLast('/')) {
        "components" -> TeakSettingsPage(page.title, back) {
            section("当前外观") {
                Picker("主题", supportedModes.map { TeakOption(it, it.name) }, mode, setMode)
            }
            section("已迁移组件") {
                exhibits.forEach { (route, label, detail) ->
                    NavigationRow(label, detail) { open("components/$route") }
                }
            }
        }
        "material" -> MaterialExhibit(page.title, back)
        "preferences" -> PreferenceExhibit(page.title, back, open)
        "controls" -> ControlExhibit(page.title, back)
        "navigation" -> NavigationExhibit(page.title, back)
        "layout" -> ScrollExhibit(page.title, back)
        "feedback" -> FeedbackExhibit(page.title, back)
    }
}

@Composable
internal fun GalleryText(text: String, modifier: Modifier = Modifier, code: Boolean = false) {
    val style = if (code) TeakUI.body.copy(fontFamily = FontFamily.Monospace, fontSize = 13.sp,
        color = TeakUI.colors.secondaryContent) else TeakUI.body.copy(color = TeakUI.colors.content)
    BasicText(text, modifier, style)
}

@Composable
private fun PreferenceExhibit(title: String, back: () -> Unit, open: (String) -> Unit) {
    var remind by rememberSaveable { mutableStateOf(true) }
    var period by rememberSaveable { mutableStateOf("当天") }
    var expanded by rememberSaveable { mutableStateOf(true) }
    var name by rememberSaveable { mutableStateOf("读书计划") }
    TeakSettingsPage(title, back) {
        section("提醒设置") {
            Toggle("到期提醒", remind, { remind = it }, "在任务到期前发送提醒")
            Picker("提前通知", listOf("当天", "提前一天", "提前三天").map { TeakOption(it, it) }, period) { period = it }
            Disclosure("提醒详情", expanded, { expanded = it }) {
                ValueRow("提醒状态", if (remind) period else "已关闭")
                TextField("任务名称", name) { name = it }
            }
        }
        section("操作") {
            NavigationRow("查看基础控件", leading = { CategoryIcon(CategoryBadge("Settings", "#3482FF")) }) {
                open("components/controls")
            }
            ActionRow("恢复示例设置") { remind = true; period = "当天"; name = "读书计划"; expanded = true }
        }
    }
}

@Composable
private fun ControlExhibit(title: String, back: () -> Unit) {
    var count by rememberSaveable { mutableIntStateOf(0) }
    var enabled by rememberSaveable { mutableStateOf(true) }
    var marked by rememberSaveable { mutableStateOf(false) }
    var level by rememberSaveable { mutableFloatStateOf(.65f) }
    var text by rememberSaveable { mutableStateOf("周末阅读") }
    TeakListPage(title, back) {
        section("按钮与选择") {
            content { SampleRow("TeakSwitch") { TeakSwitch(enabled, { enabled = it }) } }
            content { SampleRow("TeakCheckbox") { TeakCheckbox(marked, { marked = it }) } }
            content { SampleRow("TeakButton") { TeakButton("记录 · $count", { count++ }, enabled = enabled) } }
        }
        section("数值与文字") {
            content {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    GalleryText("TeakSlider · " + (level * 100).toInt() + "%", code = true)
                    TeakSlider(level, { level = it }, Modifier.fillMaxWidth())
                }
            }
            content { TeakTextField("TeakTextField", text) { text = it } }
        }
    }
}

@Composable
private fun SampleRow(label: String, control: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        GalleryText(label, code = true)
        control()
    }
}

@Composable
private fun NavigationExhibit(title: String, back: () -> Unit) {
    var channel by rememberSaveable { mutableIntStateOf(0) }
    var tab by rememberSaveable { mutableStateOf(bdFunTabs.first().key) }
    var tone by rememberSaveable { mutableStateOf("中性") }
    var material by rememberSaveable { mutableStateOf(true) }
    var limit by rememberSaveable { mutableIntStateOf(3) }
    var sheet by rememberSaveable { mutableStateOf(false) }
    var clicks by rememberSaveable { mutableIntStateOf(0) }
    val labels = listOf("推荐", "直播", "番剧", "热门", "影视")
    val action = if (tone == "无") null else TeakAction("添加记录", MiuixIcons.Add,
        if (tone == "中性") ActionTone.Neutral else ActionTone.Accent) { clicks++ }
    val header = TeakHeaderSegments(labels, channel, { channel = it },
        TeakBarAction("返回", teakBackIcon(MiuixIcons.Back), back), TeakBarAction("导航说明", MiuixIcons.Info) { sheet = true },
        if (material) Modifier.systemMaterial() else Modifier, maxDisplay = limit.toSegmentMaxDisplayNumber())
    TeakNavigationScaffold(title, bdFunTabs, tab, { tab = it }, action, back, header, overlays = {
        TeakSheet(sheet, "导航说明", { sheet = false }) {
            GalleryText("点按或横拖频道。切换底部 Tab 会更新目的地，独立按钮只增加记录。")
        }
    }) {
        section("顶栏 Segment") {
            Toggle("系统材质", material, { material = it })
            Picker("可见频道数", listOf(1, 3, 5).map { TeakOption(it, "$it 项") }, limit) { limit = it }
            ValueRow("当前频道", labels[channel])
        }
        section("Tab 与独立按钮") {
            Picker("独立按钮", listOf("无", "中性", "主题色").map { TeakOption(it, it) }, tone) { tone = it }
            ValueRow("当前目的地", bdFunTabs.first { it.key == tab }.label)
            ValueRow("添加记录", clicks.toString())
        }
    }
}

@Composable
private fun FeedbackExhibit(title: String, back: () -> Unit) {
    var active by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf("待确认") }
    val dismiss = { active = "" }
    TeakListPage(title, back, overlays = {
        TeakAlert(
            confirmButton = PresetButton("确认完成") { result = "已完成"; dismiss() },
            dismissButton = PresetButton("取消", PresetButtonRole.NORMAL, onClick = dismiss),
            actionButtons = listOf(
                PresetButton("退回修改", PresetButtonRole.WARNING) { result = "待修改"; dismiss() },
                PresetButton("删除记录", PresetButtonRole.ERROR) { result = "已删除"; dismiss() },
            ),
            title = "完成本次校对？",
            visible = active == "alert",
        ) {
            GalleryText("确认后，校对状态会更新为已完成。你也可以退回修改或删除这条记录。")
        }
        TeakSheet(active == "sheet", "选择校对状态", dismiss) {
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                for (status in listOf("待确认", "已完成")) TeakButton(status, { result = status; dismiss() })
            }
        }
    }) {
        section("校对记录") { ValueRow("当前状态", result) }
        section("反馈组件") {
            ActionRow("确认对话框", "TeakAlert") { active = "alert" }
            ActionRow("底部面板", "TeakSheet") { active = "sheet" }
        }
    }
}
