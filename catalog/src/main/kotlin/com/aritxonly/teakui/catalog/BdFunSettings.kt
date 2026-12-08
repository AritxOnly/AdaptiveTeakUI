package com.aritxonly.teakui.catalog

import android.content.Context
import com.aritxonly.teakui.TeakOption
import org.json.JSONArray
import org.json.JSONObject

private fun JSONArray.objects() = (0 until length()).map(::getJSONObject)

internal fun bdFunPages(context: Context): List<MockPage> {
    val source = context.assets.open("settings-index.json").bufferedReader().use { it.readText() }
    val categories = JSONArray(source).objects().map { category ->
        val groups = category.getJSONArray("groups").objects().map { group ->
            Group(group.getString("title"), group.getJSONArray("settings").objects().map(::setting))
        }
        MockPage("bd/" + category.getString("route"), category.getString("name"), groups)
    }
    val layout = context.assets.open("settings-seperation.json").bufferedReader().use { it.readText() }
    val groups = JSONArray(layout).objects().map { group ->
        Group(group.getString("title"), group.getJSONArray("entries").objects().map { entry ->
            Entry.Link("bd/" + entry.getString("route"), CategoryBadge(entry.getString("icon"), entry.getString("color")))
        })
    }
    val grouped = groups.flatMap { it.rows }.filterIsInstance<Entry.Link>().map { it.target }.toSet()
    val other = categories.filterNot { it.id in grouped }.map { Entry.Link(it.id) }
    val index = if (other.isEmpty()) groups else groups + Group("其他", other)
    return listOf(MockPage("bdfun", "bdFun 设置", index),
        page("bd/search", "搜索", group("搜索视频", edit("关键词")))) + categories
}

private fun setting(row: JSONObject): Entry {
    val title = row.getString("title")
    val description = row.optString("subtitle").takeIf(String::isNotBlank)
    if (row.optString("pref_name") == "color_style") return value(title, "Hyper 蓝")
    val initial = row.optString("default")
    return when (row.getString("type")) {
        "switch", "mine_switch" -> toggle(title, description, row.optBoolean("default") xor row.optBoolean("inverted"))
        "dropdown" -> {
            val options = row.getJSONArray("options").objects().map { TeakOption(it.get("value").toString(), it.getString("title")) }
            Entry.Pick(title, options, initial.takeIf { candidate -> options.any { it.value == candidate } } ?: options.first().value, "bd." + row.getString("pref_name"))
        }
        "cdn_dropdown" -> pick(title, "自动选择", "默认线路")
        "font_scale" -> pick(title, "100%", "110%", "125%")
        else -> value(title, description ?: initial.ifBlank { "本地演示" })
    }
}

