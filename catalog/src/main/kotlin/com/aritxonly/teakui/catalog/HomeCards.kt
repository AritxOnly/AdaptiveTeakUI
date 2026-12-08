package com.aritxonly.teakui.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aritxonly.teakui.TeakUI
import com.aritxonly.teakui.section

private val categories = listOf(
    "设计" to Color(0xFF4371C1), "协作" to Color(0xFFA4455E),
    "学习" to Color(0xFF327C69), "研究" to Color(0xFF7452A7),
)

internal fun LazyListScope.taskCards(values: Values, open: (String) -> Unit, onlyPending: Boolean) {
    val ids = values.taskIds().filter { values["archived.$it"] != "yes" && (!onlyPending || values["done.$it"] != "true") }
    if (ids.isEmpty()) section("任务") { ValueRow("暂无待办任务", "") }
    ids.forEach { id ->
        item(key = "home-task-$id") {
            val (category, hue) = categories[id % categories.size]
            val dark = TeakUI.colors.content.luminance() > .5f
            val surface = if (dark) lerp(hue, Color.Black, .55f) else lerp(Color.White, hue, .42f)
            val ink = if (dark) Color.White else lerp(hue, Color.Black, .72f)
            Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)
                .background(surface, RoundedCornerShape(20.dp))
                .clickable { values["task.selected"] = id.toString(); open("detail") }
                .padding(horizontal = 18.dp, vertical = 14.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    BasicText(category, style = TextStyle(color = ink, fontSize = 13.sp))
                    BasicText(if (values["done.$id"] == "true") "已完成" else "进行中",
                        style = TextStyle(color = ink, fontSize = 13.sp))
                }
                BasicText(values.name(id), Modifier.padding(vertical = 4.dp),
                    style = TextStyle(color = ink, fontSize = 20.sp, fontWeight = FontWeight.Medium))
                BasicText(values["due.$id"] ?: "本周五 18:00", style = TextStyle(color = ink, fontSize = 13.sp))
            }
        }
    }
}

internal fun LazyListScope.habitCards(values: Values) {
    val habits = listOf("阅读 20 分钟", "步行", "写日记", "拉伸", "复习单词", "练琴")
    val outstanding = values["home.filter"] == "仅未完成"
    val remaining = habits.filter { !outstanding || values["habit.$it"] != "true" }
    section("每日打卡") {
        remaining.forEach { name ->
            Toggle(name, values["habit.$name"] == "true", { values["habit.$name"] = it.toString() },
                if (name == "阅读 20 分钟") "连续 6 天" else null)
        }
        if (remaining.isEmpty()) ValueRow("今天的习惯已完成", "")
    }
}
