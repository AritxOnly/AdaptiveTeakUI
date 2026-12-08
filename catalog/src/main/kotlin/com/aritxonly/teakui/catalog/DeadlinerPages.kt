package com.aritxonly.teakui.catalog

internal val corePages = listOf(
    page("tasks", "任务", links("工作区", "habits", "search", "categories", "archived", "main")),
    page("habits", "习惯", group("每日打卡", toggle("阅读 20 分钟", "连续 6 天"), toggle("步行", "目标 6,000 步")), links("管理", "habit_detail", "habit_edit")),
    page("detail", "任务详情", links("任务管理", "editor", "focus_timer")),
    page("habit_detail", "习惯详情", group("阅读 20 分钟", value("频率", "每天"), value("连续打卡", "6 天"), toggle("今日完成")), links("管理", "habit_edit")),
    page("editor", "编辑任务"), page("add", "新建任务"),
    page("habit_edit", "编辑习惯", group("计划", edit("习惯名称", "阅读 20 分钟"), pick("重复", "每天", "工作日", "每周"), edit("目标", "20 分钟"))),
    page("overview", "概览", links("数据总览", "stats", "trends", "review", "focus_management")),
    page("stats", "任务统计", group("本周", value("待完成", "4 项"), value("已完成", "12 项"), value("准时率", "92%"))),
    page("trends", "趋势分析", group("时间范围", pick("统计周期", "近七天", "近四周"))),
    page("review", "月度回顾", group("十二月", value("高效日", "周四"), value("最长专注", "48 分钟"), value("完成最多的分类", "工作"))),
    page("focus_management", "专注管理", group("最近记录", value("界面草图", "25 分钟"), value("阅读文献", "45 分钟")), links("计时器", "focus_timer")),
    page("focus_timer", "专注计时"),
    page("archived", "归档", group("已归档", value("整理十一月笔记", "昨天"), value("发送周报", "上周五"))),
    page("capture", "速记", links("整理为任务", "add")),
    page("lifi", "Lifi AI"), page("search", "搜索"),
    page("categories", "分类管理", group("我的分类", value("工作", "5 项"), value("学习", "3 项")), links("编辑分类", "category_edit")),
    page("category_edit", "编辑分类", group("分类", edit("名称", "工作"), pick("颜色", "蓝色", "绿色", "粉色"))),
    page("widget_config", "配置桌面小组件", group("预览", value("今天的任务", "14:00 · 设计评审")), group("布局", pick("内容", "任务", "习惯"), toggle("显示已完成"), pick("背景", "跟随系统", "透明"))),
    page("placeholder", "分栏占位", group("详情", value("选择一个项目", "详情会显示在这里"))),
)

internal val introPages = listOf(
    page("intro_cover", "欢迎使用 Deadliner", group("开始", value("任务与习惯", "为重要的事留出时间"))),
    page("intro_permissions", "权限", group("提醒与日历", toggle("通知", "允许任务提醒"), toggle("日历", "关联计划"))),
    page("intro_design", "选择界面", group("设计", pick("布局", "现代", "简约"))),
    page("intro_color", "选择主题色", group("颜色", value("强调色", "Hyper 蓝"))),
    page("intro_material", "高级材质", group("外观", toggle("启用柔光材质", initial = true))),
    page("intro_guide_scene_1", "滑动任务，快捷处理", links("试用任务列表", "tasks")),
    page("intro_guide_scene_2", "点一下 Lifi AI，唤起智能体", links("试用对话", "lifi")),
    page("intro_guide_scene_4", "长按任务，进入多选", links("试用任务列表", "tasks")),
    page("intro_guide_scene_5", "轻点任务，查看详情与子任务", links("试用任务详情", "detail")),
    page("intro_guide_scene_6", "点击 Tab 顶部按钮，快速导航", links("试用底栏", "dock")),
    page("intro_final", "准备就绪", links("进入工作区", "tasks")),
)

internal val demoPages = listOf(
    page("home", "AdaptiveTeakUI", links("组件", "components"), links("设置页", "bdfun", "main"), links("导航", "bd/home", "dock"), links("Deadliner", "workbench")),
    page("components", "组件总览"),
    page("components/material", "基础容器与材质"),
    page("components/preferences", "设置行与表单"),
    page("components/controls", "基础控件"),
    page("components/navigation", "分段与导航"),
    page("components/layout", "滚动页面"),
    page("components/feedback", "对话框与面板"),
    page("bd/home", "bdFun 首页"),
    page("dock", "底栏 Tab 导航"),
    page("workbench", "Deadliner 页面",
        links("主导航", "tasks", "overview", "capture", "lifi"),
        links("任务与习惯", "add", "editor", "detail", "habits", "habit_detail", "habit_edit", "search", "archived"),
        links("工具", "categories", "category_edit", "focus_management", "focus_timer", "widget_config", "placeholder"),
        links("分析", "stats", "trends", "review"),
        links("设置与引导", "main", "intro_cover")),
)

