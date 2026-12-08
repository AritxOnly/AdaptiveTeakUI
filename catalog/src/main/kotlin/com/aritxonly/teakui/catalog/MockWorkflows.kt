package com.aritxonly.teakui.catalog

import android.os.SystemClock
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.*
import kotlinx.coroutines.delay

private val settingsArtwork = mapOf(
    "behavior" to R.drawable.svg_general,
    "appearance" to R.drawable.svg_interface,
    "notification" to R.drawable.svg_notifications,
    "backup" to R.drawable.svg_backup,
    "archive" to R.drawable.svg_archive,
    "vibration" to R.drawable.svg_vibrate,
    "prompt" to R.drawable.svg_prompt,
    "cloud_sync" to R.drawable.svg_cloud_sync,
    "lab" to R.drawable.svg_developer_avatar,
    "widget" to R.drawable.svg_space,
    "ai" to R.drawable.svg_deadliner_ai,
)

private val seeds = listOf(
    "界面设计评审", "整理会议记录", "阅读论文", "交互走查", "周五工作坊", "完成读书笔记",
    "图标定稿", "研究项目讨论", "准备演示稿", "整理实验记录", "更新设计规范", "提交本周小结",
)
internal fun Values.taskIds() = (seeds.indices + (seeds.size until (this["task.count"]?.toIntOrNull() ?: seeds.size))).toList()
internal fun Values.name(id: Int) = this["task.$id"] ?: seeds.getOrNull(id).orEmpty()

internal fun LazyListScope.workflow(id: String, values: Values, open: (String) -> Unit, back: () -> Unit) {
    settingsArtwork[id]?.let { image ->
        item { androidx.compose.foundation.Image(androidx.compose.ui.res.painterResource(image), null,
            Modifier.fillMaxWidth().height(192.dp).padding(16.dp)) }
    }
    val current = values["task.selected"]?.toIntOrNull() ?: 0
    when (id) {
        "search", "archived" -> {
            val query = if (id == "search") values["query"].orEmpty() else ""
            if (id == "search") section("查找任务") { TextField("名称关键词", query) { values["query"] = it } }
            val matches = values.taskIds().filter {
                (values["archived.$it"] == "yes") == (id == "archived") && values.name(it).contains(query, ignoreCase = true)
            }
            section(if (id == "search") "搜索结果" else "我的任务") {
                matches.forEach { task ->
                    NavigationRow(values.name(task), if (values["done.$task"] == "true") "已完成" else "进行中") {
                        values["task.selected"] = task.toString()
                        open("detail")
                    }
                }
                if (matches.isEmpty()) ValueRow("暂无匹配任务", "")
            }
        }
        "detail" -> section(values.name(current)) {
            ValueRow("截止时间", values["due.$current"] ?: "本周五 18:00")
            Toggle("完成任务", values["done.$current"] == "true", { values["done.$current"] = it.toString() })
            Toggle("整理素材", values["sub.$current"] == "true", { values["sub.$current"] = it.toString() }, "子任务")
            val archived = values["archived.$current"] == "yes"
            NavigationRow(if (archived) "移出归档" else "归档任务") {
                values["archived.$current"] = if (archived) "no" else "yes"
                back()
            }
        }
        "editor", "add" -> {
            val adding = id == "add"
            val draftKey = if (adding) "draft.add" else "draft.$current"
            val title = values[draftKey] ?: if (adding) "" else values.name(current)
            section("任务内容") {
                TextField("任务名称", title) { values[draftKey] = it }
                TextField("截止时间", values["$draftKey.due"] ?: if (adding) "" else values["due.$current"] ?: "本周五 18:00") { values["$draftKey.due"] = it }
                if (title.isNotBlank()) ActionRow("保存任务") {
                    val target = if (adding) values.taskIds().size else current
                    if (adding) values["task.count"] = (target + 1).toString()
                    values["task.$target"] = title.trim()
                    values.remove("$draftKey.due")?.let { values["due.$target"] = it }
                    values.remove(draftKey)
                    back()
                }
            }
        }
        "lifi" -> section("Lifi · 离线对话") {
            ValueRow("Lifi", "今天有什么需要规划？")
            values["chat.last"]?.let {
                ValueRow("我", it)
                ValueRow("Lifi", "可以把这件事记为任务，再为它安排一段专注时间。")
                NavigationRow("生成任务草稿") { values["draft.add"] = it; open("add") }
            }
            TextField("消息", values["chat.draft"].orEmpty()) { values["chat.draft"] = it }
            if (!values["chat.draft"].isNullOrBlank()) ActionRow("发送") { values["chat.last"] = values.remove("chat.draft").orEmpty() }
        }
        "modal_lab" -> section("预览") {
            ActionRow("打开确认对话框") { values["modal"] = "alert" }
            ActionRow("打开底部面板") { values["modal"] = "sheet" }
            values["modal.result"]?.let { ValueRow("记录", it) }
        }
        "shadow_lab", "display_scale_custom" -> section("连续调节") {
            val level = values["level.$id"]?.toFloatOrNull() ?: .5f
            ValueRow("强度", "${(level * 100).toInt()}%")
            content { TeakSlider(level, { values["level.$id"] = it.toString() }, Modifier.fillMaxWidth().padding(horizontal = 20.dp)) }
        }
        "capture" -> section("快速记录") {
            val draft = values["capture.draft"].orEmpty()
            TextField("记下想法", draft) { values["capture.draft"] = it }
            if (draft.isNotBlank()) ActionRow("保存速记") { values["capture.note"] = draft; values.remove("capture.draft") }
            values["capture.note"]?.let { note ->
                ValueRow("最新记录", note)
                NavigationRow("转为任务") { values["draft.add"] = note; open("add") }
            }
        }
        "focus_timer" -> section("专注时段") {
            content { TimerFace(values) }
            val running = values["timer.end"] != null
            ActionRow(if (running) "暂停计时" else "开始计时") {
                val now = SystemClock.elapsedRealtime()
                if (running) values["timer.left"] = ((values.remove("timer.end")!!.toLong() - now).coerceAtLeast(0)).toString()
                else values["timer.end"] = (now + (values.remove("timer.left")?.toLongOrNull()?.takeIf { it > 0 } ?: 1_500_000L)).toString()
            }
            ActionRow("重置为 25 分钟") { values.remove("timer.end"); values.remove("timer.left") }
        }
        "trends", "overview", "review", "stats" -> section("完成记录") {
            val month = values["trends/0/统计周期"] == "近四周" && id == "trends"
            content { ActivityChart(if (month) listOf(6, 8, 5, 9) else listOf(2, 5, 3, 7, 4, 2, 6)) }
        }
    }
}

private val ChartColor: Color @Composable get() = TeakUI.colors.accent

@Composable
private fun ActivityChart(counts: List<Int>) {
    val chartColor = ChartColor
    Canvas(Modifier.fillMaxWidth().height(100.dp).padding(16.dp).semantics {
        contentDescription = "完成数量 " + counts.joinToString("、")
    }) {
        val slot = size.width / counts.size
        counts.forEachIndexed { index, count ->
            val height = size.height * count / counts.max()
            drawRoundRect(chartColor, Offset(slot * (index + .2f), size.height - height),
                Size(slot * .6f, height), CornerRadius(4.dp.toPx()))
        }
    }
}

@Composable
private fun TimerFace(values: Values) {
    val chartColor = ChartColor
    val end = values["timer.end"]?.toLongOrNull()
    var now by remember { mutableLongStateOf(SystemClock.elapsedRealtime()) }
    LaunchedEffect(end) {
        if (end != null) {
            while (SystemClock.elapsedRealtime() < end) { now = SystemClock.elapsedRealtime(); delay(250) }
            values.remove("timer.end")
            values["timer.left"] = "0"
        }
    }
    val millis = end?.minus(now)?.coerceIn(0, 1_500_000) ?: values["timer.left"]?.toLongOrNull() ?: 1_500_000L
    val seconds = (millis + 999) / 1000
    Box(Modifier.fillMaxWidth().height(190.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(148.dp)) {
            drawCircle(chartColor.copy(alpha = .2f), style = Stroke(5.dp.toPx()))
            drawArc(chartColor, -90f, 360f * millis / 1_500_000f, false, style = Stroke(5.dp.toPx()))
        }
        BasicText("%02d:%02d".format(seconds / 60, seconds % 60), style = TextStyle(color = ChartColor, fontSize = 30.sp))
    }
}

