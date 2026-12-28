package com.aritxonly.teakui.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.*
import com.aritxonly.teakui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Catalog() }
    }
}

internal typealias Values = androidx.compose.runtime.snapshots.SnapshotStateMap<String, String>

@Composable
internal fun Catalog(start: String = "home", initialMode: ThemeMode = deviceThemeMode()) {
    val context = LocalContext.current
    val pages = remember {
        (demoPages + bdFunPages(context) + deadlinerSettings + corePages + introPages).associateBy { it.id }
    }
    var mode by rememberSaveable { mutableStateOf(initialMode) }
    var stack by rememberSaveable { mutableStateOf(if (start == "home") arrayListOf(start) else arrayListOf("home", start)) }
    val values = rememberSaveable(saver = mapSaver(save = { it.toMap() }, restore = { map ->
        mutableStateMapOf<String, String>().apply { map.forEach { (k, v) -> put(k, v as String) } }
    })) { mutableStateMapOf<String, String>() }
    val page = pages.getValue(stack.last())
    val open: (String) -> Unit = { if (it != stack.last()) stack = ArrayList(stack + it) }
    val back: () -> Unit = { if (stack.size > 1) stack = ArrayList(stack.dropLast(1)) }
    BackHandler(stack.size > 1, back)
    val holder = rememberSaveableStateHolder()
    TeakUITheme(mode) {
        holder.SaveableStateProvider(page.id) {
            if (page.id == "components" || page.id.startsWith("components/")) {
                ComponentGallery(page, mode, { mode = it }, open, back)
                return@SaveableStateProvider
            }
            if (page.id == "bd/home") {
                BdHome(page.title, open)
                return@SaveableStateProvider
            }
            var searching by rememberSaveable { mutableStateOf(false) }
            var query by rememberSaveable { mutableStateOf("") }
            val closeSearch = { searching = false; query = "" }
            BackHandler(searching, closeSearch)
            val topAction = if (page.id.startsWith("bd/settings/") && !searching)
                TeakBarAction("搜索当前分类", MiuixIcons.Search) { searching = true } else null
            var segment by rememberSaveable { mutableIntStateOf(0) }
            var filterOpen by rememberSaveable { mutableStateOf(false) }
            val isHome = page.id == "tasks"
            var useMaterial by rememberSaveable { mutableStateOf(true) }
            val segments = if (isHome) TeakHeaderSegments(
                listOf("任务", "习惯"), segment, { segment = it },
                TeakBarAction("筛选", MiuixIcons.Sort) { filterOpen = true },
                TeakBarAction("设置", MiuixIcons.Settings) { open("main") },
                modifier = if (useMaterial) Modifier.systemMaterial() else Modifier,
            ) else null
            val isDock = page.id == "dock"
            val dockScene = values["demo.scene"] ?: "Deadliner"
            val bdDock = isDock && dockScene == "bdFun"
            val tabs = if (bdDock) bdFunTabs else deadlinerTabs
            val tabKey = "demo.tab.$dockScene"
            val hasTabs = isDock || tabs.any { it.key == page.id }
            val selected = if (isDock) values[tabKey] ?: tabs.first().key else page.id
            val tone = if (isDock) values["demo.action"] ?: "无独立按钮" else "主题色"
            val select: (String) -> Unit = {
                if (isDock) values[tabKey] = it else stack = ArrayList(stack.dropLast(1) + it)
            }
            val actionTone = if (tone == "主题色") ActionTone.Accent else ActionTone.Neutral
            val action = when {
                tone == "无独立按钮" -> null
                isHome && segment == 1 -> TeakAction("编辑习惯", MiuixIcons.Edit, actionTone) { open("habit_edit") }
                bdDock -> TeakAction("搜索", MiuixIcons.Search, actionTone) { open("bd/search") }
                else -> TeakAction("新建任务", MiuixIcons.Add, actionTone) {
                    values.remove("draft.add")
                    open("add")
                }
            }
            val overlays: @Composable () -> Unit = {
                if (isHome) TeakSheet(filterOpen, "筛选", { filterOpen = false }) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        TeakButton(if (useMaterial) "关闭顶栏材质" else "开启顶栏材质", {
                            useMaterial = !useMaterial
                            filterOpen = false
                        })
                        for (label in listOf("全部", "仅未完成")) {
                            TeakButton(label, { values["home.filter"] = label; filterOpen = false })
                        }
                    }
                }
                if (page.id == "modal_lab") {
                    val dismissAlert = { values.remove("modal"); Unit }
                    TeakAlert(
                        confirmButton = PresetButton("清除", PresetButtonRole.ERROR) {
                            values["modal.result"] = "已清除"; dismissAlert()
                        },
                        dismissButton = PresetButton("取消", PresetButtonRole.NORMAL, onClick = dismissAlert),
                        title = "清除记录", content = "清空本次实验的预览记录？", visible = values["modal"] == "alert",
                    )
                    TeakSheet(values["modal"] == "sheet", "显示选项", { values.remove("modal") }) {
                        TeakButton("完成", { values.remove("modal") })
                    }
                }
            }
            val content: LazyListScope.() -> Unit = {
                if (page.id == "home") section("组件外观") {
                    Picker("主题", supportedModes.map { TeakOption(it, it.name) }, mode) { mode = it }
                }
                if (page.id == "home") item("one-take") { OneTakeCard(mode) }
                if (isDock) section("导航配置") {
                    Picker("应用场景", listOf("Deadliner", "bdFun").map { TeakOption(it, it) }, dockScene) { values["demo.scene"] = it }
                    Picker("独立按钮", listOf("无独立按钮", "中性", "主题色").map { TeakOption(it, it) }, tone) { values["demo.action"] = it }
                    ValueRow("当前目的地", tabs.first { it.key == selected }.label)
                }
                when {
                    isDock -> taskCards(values, open, onlyPending = false)
                    isHome && segment == 1 -> habitCards(values)
                    isHome -> taskCards(values, open, onlyPending = values["home.filter"] == "仅未完成")
                    else -> workflow(page.id, values, open, back)
                }
                if (searching) section("当前分类") { TextField("搜索设置", query) { query = it } }
                val groups = if (isHome && segment == 1) pages.getValue("habits").groups.drop(1) else page.groups
                groups.forEachIndexed { index, group ->
                    val rows = if (searching) group.rows.filter { it.label(pages).contains(query.trim(), ignoreCase = true) } else group.rows
                    if (rows.isNotEmpty()) section(group.title) { rows.forEach { entry ->
                        renderEntry(entry, page.id + "/" + index, pages, values, open)
                    } }
                }
                val intro = introPages.indexOfFirst { it.id == page.id }
                if (intro in 0 until introPages.lastIndex) section("首次设置") {
                    NavigationRow("继续", "下一步") { open(introPages[intro + 1].id) }
                }
            }
            val onBack = back.takeIf { stack.size > 1 }
            if (hasTabs && !isDock) {
                TeakNavigationScaffold(if (isHome) "Deadliner" else page.title, tabs, selected, select, action, onBack, segments, overlays, content)
            } else {
                holder.SaveableStateProvider(page.id + if (searching) "/search" else "/list") {
                    TeakListPage(if (searching) "搜索设置" else page.title, if (searching) closeSearch else onBack, bottomBar = {
                        if (isDock) key(dockScene) { TeakTabBar(tabs, selected, select, action) }
                    }, overlays = overlays, topBarAction = topAction, content = content)
                }
            }
        }
    }
}

private fun TeakSectionScope.renderEntry(entry: Entry, prefix: String, pages: Map<String, MockPage>, values: Values, open: (String) -> Unit) {
    when (entry) {
        is Entry.Link -> NavigationRow(pages.getValue(entry.target).title,
            leading = entry.badge?.let { badge -> { CategoryIcon(badge) } }) { open(entry.target) }
        is Entry.Value -> ValueRow(entry.title, entry.text)
        is Entry.Edit -> TextField(entry.title, values["$prefix/${entry.title}"] ?: entry.initial) { values["$prefix/${entry.title}"] = it }
        is Entry.Toggle -> Toggle(entry.title, values["$prefix/${entry.title}"]?.toBoolean() ?: entry.initial,
            { values["$prefix/${entry.title}"] = it.toString() }, entry.description)
        is Entry.Pick -> {
            val key = entry.preferenceKey ?: "$prefix/${entry.title}"
            Picker(entry.title, entry.options, values[key] ?: entry.initial) { values[key] = it }
        }
    }
}


private fun Entry.label(pages: Map<String, MockPage>): String = when (this) {
    is Entry.Link -> pages.getValue(target).title
    is Entry.Value -> title
    is Entry.Edit -> title
    is Entry.Pick -> title
    is Entry.Toggle -> title
}
