"""Build the offline Hyper / COUI atlas from CatalogScreenshots output."""

import argparse
import base64
import csv
import hashlib
import json
import struct
from pathlib import Path


FAMILIES = {
    "组件总览": ["已迁移组件"],
    "交互与设备": ["Deadliner 首页材质", "bdFun 频道顶栏", "底栏与独立按钮", "搜索、选项与弹层", "深色与宽屏"],
    "页面目录": ["Demo 导航", "bdFun 设置与搜索", "Deadliner 设置", "Deadliner 工作区", "首次引导"],
}
PROFILES = ("pages", "components", "segments", "material", "details", "dark", "wide")
THEMES = ("Hyper", "Color")
NOTES = {
 'pages/components':('组件总览','从六个分组查看当前已接入的公共组件。下方索引可直接跳到双主题实拍。'),
 'pages/components/material':('普通 Box · 系统材质','两个等宽、等高的 Box 浮在同一组色带上。左侧使用 background，右侧使用 Modifier.systemMaterial()。可切到底栏放大。'),
 'components/warm':('普通 Box · 暖色背景','打开暖色背景，对照普通表面与系统材质在另一组色带上的表现。'),
 'pages/components/preferences':('设置行与表单','TeakSettingsPage 的 section 包含 Toggle、Picker、Disclosure、ValueRow、TextField、NavigationRow 和 ActionRow。'),
 'components/picker':('设置行 · 下拉展开','Picker 从三个提醒周期中选择，选中的值同步到提醒详情。'),
 'pages/components/controls':('基础控件','TeakSwitch 控制 TeakButton 的可用状态。TeakCheckbox、TeakSlider 和 TeakTextField 分别演示多选、连续值和文本输入。'),
 'pages/components/navigation':('分段与导航','TeakNavigationScaffold 组合 TeakHeaderSegments、TeakSegmentedBar 与 TeakTabBar。横拖频道或改变 maxDisplay 可试验不同视口。'),
 'pages/components/layout':('滚动页面 · 纵向','TeakPage 通过 teakScroll(ScrollState) 连接正文与顶栏。'),
 'components/list':('滚动页面 · 列表','同一个 TeakPage 改用 teakScroll(LazyListState)，保留列表滚动位置。'),
 'components/grid':('滚动页面 · 网格','teakScroll(LazyGridState) 将自适应列数的网格接入脚手架。'),
 'pages/components/feedback':('对话框与面板','在 TeakListPage 的 overlays 槽中调用 TeakAlert 和 TeakSheet。'),
 'components/alert':('TeakAlert · 确认操作','上方依次为 WARNING 退回、ERROR 删除，底行平分给 NORMAL 取消与 PRIMARY 确认。'),
 'components/sheet':('TeakSheet · 状态选择','底部面板里点选状态后，结果回写到页面。'),
 'segments/deadline-top':('任务首页 · 回到顶部','查看列表停在起点时，顶栏按钮和分段控件的表面。'),
 'segments/deadline-scroll':('任务首页 · 滚动顶栏','任务卡经过顶栏时，可对照中央 Segment 和两侧按钮的背景采样。'),
 'segments/deadline-flat':('同一位置 · 关闭系统材质','保持列表位置，关闭 Segment 的 systemMaterial()，观察控件表面的变化。'),
 'material/habits':('习惯首页','切换到「习惯」后，对照分段选中框、每日打卡列表与底栏操作。'),
 'material/tasks':('任务列表','任务卡的分类色可以用来观察顶栏与底栏的透色。'),
 'material/scroll':('滚动中的任务卡','切到「底栏」查看分类卡片经过悬浮 Tab 和独立按钮时的材质。'),
 'segments/bd-home':('推荐 · 三项可见','五个频道共用三项视口，左右边缘保留相邻频道的提示。'),
 'segments/bd-drag':('拖动后 · 番剧','两个主题使用同一段横拖手势，从推荐吸附到番剧。'),
 'segments/bd-film':('影视 · 末项','到达最后一个频道时，观察选中框与视口末端的位置。'),
 'segments/bd-all':('五项全部显示','上限与频道数相等，五个标签在同一栏中完整显示。'),
 'segments/bd-one':('单项可见','将 maxDisplay 设为一项，查看紧凑视口下的选中状态。'),
 'wide/rail':('宽屏 · 概览侧栏','模拟器切换到 2400 × 1600 的窗口，导航随宽度变为侧栏。'),
}


def group_for(profile, route, page_indices):
    if profile == "components" or (profile == "pages" and route.split("/")[0] == "components"):
        return "已迁移组件"
    if profile == "segments":
        return "bdFun 频道顶栏" if route.startswith("bd-") else "Deadliner 首页材质"
    if profile == "material":
        return "Deadliner 首页材质"
    if profile == "details":
        return "底栏与独立按钮" if route.startswith(("bdFun-", "Deadliner-")) else "搜索、选项与弹层"
    if profile in ("wide", "dark"):
        return "深色与宽屏"
    if route == "bdfun" or (route.startswith("bd/") and route != "bd/home"):
        return "bdFun 设置与搜索"
    if route.startswith("intro_"):
        return "首次引导"
    if page_indices["main"] <= page_indices[route] < page_indices["tasks"]:
        return "Deadliner 设置"
    if page_indices[route] >= page_indices["tasks"]:
        return "Deadliner 工作区"
    return "Demo 导航"


def read_index(directory):
    with (directory / "pages.tsv").open(encoding="utf-8", newline="") as stream:
        return list(csv.reader(stream, delimiter="\t"))


def load_atlas(source):
    groups = {
        name: {"family": family, "name": name, "scenes": []}
        for family, names in FAMILIES.items() for name in names
    }
    images = []
    image_keys = {}
    page_indices = {}
    for profile in PROFILES:
        dirs = [source / profile / theme for theme in THEMES]
        entries = read_index(dirs[0])
        if not entries or entries != read_index(dirs[1]):
            raise ValueError(f"{profile}: paired manifests must contain the same scenes")
        indices = {row[0]: i for i, row in enumerate(entries)}
        if len(entries) != len(indices):
            raise ValueError(f"{profile}: duplicate scene ID")
        if profile == "pages":
            page_indices = indices
        for route, label, filename in entries:
            key = f"{profile}/{route}"
            dimensions = []
            image_ids = []
            for directory in dirs:
                png = (directory / filename).read_bytes()
                if not png.startswith(b"\x89PNG\r\n\x1a\n"):
                    raise ValueError(f"{directory / filename}: expected a PNG")
                dimensions.append(struct.unpack(">II", png[16:24]))
                digest = hashlib.sha256(png).digest()
                if digest not in image_keys:
                    image_keys[digest] = len(images)
                    images.append(base64.b64encode(png).decode("ascii"))
                image_ids.append(image_keys[digest])
            w, h = dimensions[0]
            if dimensions[1] != (w, h) or (w > h) != (profile == "wide"):
                raise ValueError(f"{key}: inconsistent capture dimensions {dimensions}")
            title, note = NOTES.get(key, (label, ""))
            name = group_for(profile, route, page_indices)
            groups[name]["scenes"].append(dict(id=key, route=route, title=title, note=note, w=w, h=h, img=image_ids))

    preferred = {
        "已迁移组件": [
            "pages/components", "pages/components/material", "components/warm", "pages/components/preferences",
            "components/picker", "pages/components/controls", "pages/components/navigation",
            "pages/components/layout", "components/list", "components/grid", "pages/components/feedback",
            "components/alert", "components/sheet",
        ],
        "Deadliner 首页材质": [
            "segments/deadline-scroll", "segments/deadline-top", "segments/deadline-flat",
            "material/tasks", "material/scroll", "material/habits",
        ],
    }
    for name, order in preferred.items():
        rank = {key: index for index, key in enumerate(order)}
        groups[name]["scenes"].sort(key=lambda scene: rank.get(scene["id"], len(rank)))
    return {"groups": list(groups.values()), "images": images, "pages": len(page_indices)}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("captures", type=Path)
    parser.add_argument("output", type=Path)
    args = parser.parse_args()
    data = load_atlas(args.captures)
    payload = json.dumps(data, ensure_ascii=False, separators=(",", ":")).replace("<", "\\u003c")
    template = Path(__file__).with_name("atlas.html").read_text(encoding="utf-8")
    if template.count("__DATA__") != 1:
        raise ValueError("Atlas template must have exactly one data slot")
    args.output.parent.mkdir(parents=True, exist_ok=True)
    temp = args.output.with_suffix(".tmp")
    temp.write_text(template.replace("__DATA__", payload), encoding="utf-8")
    temp.replace(args.output)
    count = sum(len(group["scenes"]) for group in data["groups"])
    print(f"{data['pages']} pages, {count} scene pairs: {args.output}")


if __name__ == "__main__":
    main()
