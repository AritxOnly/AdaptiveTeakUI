package com.aritxonly.teakui.catalog

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.aritxonly.teakui.*
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.*

private val channels = listOf("推荐", "直播", "番剧", "热门", "影视")
private val displayLimits = listOf(1.toSegmentMaxDisplayNumber(), 3.toSegmentMaxDisplayNumber(), 5.toSegmentMaxDisplayNumber())
private val feed = listOf(
    listOf("沿着海岸骑行", "周末街头摄影", "一小时做完晚餐"),
    listOf("夜间电台", "音乐现场", "一起画速写"),
    listOf("本周新番", "连载追更", "编辑精选"),
    listOf("全站热榜", "正在热议", "本周高赞"),
    listOf("经典重映", "新片预告", "导演访谈"),
)

@Composable
internal fun BdHome(title: String, open: (String) -> Unit) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    var savedMaxDisplay by rememberSaveable { mutableIntStateOf(3) }
    // 旧版 Demo 保存过 2 和 4，恢复到这个版本时使用默认的三项。
    val maxDisplay = displayLimits.firstOrNull { it.count == savedMaxDisplay } ?: 3.toSegmentMaxDisplayNumber()
    var material by rememberSaveable { mutableStateOf(true) }
    var panel by rememberSaveable { mutableStateOf("") }
    val segments = TeakHeaderSegments(channels, selected, { selected = it },
        TeakBarAction("个人中心", MiuixIcons.ContactsCircle) { panel = "个人中心" },
        TeakBarAction("消息", MiuixIcons.Messages) { panel = "消息" },
        maxDisplay = maxDisplay,
        modifier = Modifier.testTag("bd-channels").then(if (material) Modifier.systemMaterial() else Modifier),
    )
    TeakListPage(title, segments, overlays = {
        TeakSheet(panel.isNotEmpty(), panel, { panel = "" }) {
            when (panel) {
                "个人中心" -> TeakButton("bdFun 设置", { panel = ""; open("bdfun") })
                "消息" -> TeakButton("暂无新消息", { panel = "" })
            }
        }
    }) {
        section("顶栏") {
            Picker("最多显示", displayLimits.map { TeakOption(it, "${it.count} 项") }, maxDisplay) { savedMaxDisplay = it.count }
            Toggle("系统材质", material, { material = it })
        }
        section(channels[selected] + "频道") {
            feed[selected].forEach { ValueRow(it, channels[selected]) }
        }
        feed[selected].forEach { item ->
            section(item) { ValueRow("相关推荐", item); ValueRow("讨论", "查看动态") }
        }
    }
}
