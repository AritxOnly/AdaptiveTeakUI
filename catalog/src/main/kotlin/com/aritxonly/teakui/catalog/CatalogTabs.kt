package com.aritxonly.teakui.catalog

import com.aritxonly.teakui.TeakTab
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.*

internal val deadlinerTabs = listOf(
    TeakTab("tasks", "任务", MiuixIcons.Tasks),
    TeakTab("overview", "概览", MiuixIcons.GridView),
    TeakTab("capture", "速记", MiuixIcons.Notes),
    TeakTab("lifi", "Lifi", MiuixIcons.Messages),
)

// 顺序、文字和矢量均来自 bdFun 的 MainDestinations。
internal val bdFunTabs = listOf(
    TeakTab("home", "首页", MiuixIcons.Home),
    TeakTab("dynamics", "动态", MiuixIcons.Album),
    TeakTab("mine", "我的", MiuixIcons.ContactsCircle),
)
