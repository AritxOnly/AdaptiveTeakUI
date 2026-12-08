"""核对 Android 的可见 Activity、设置子路由、主导航和引导场景。"""
import argparse
from pathlib import Path
import re
import xml.etree.ElementTree as ET

parser = argparse.ArgumentParser()
parser.add_argument("deadliner", type=Path)
args = parser.parse_args()
root = Path(__file__).resolve().parents[1]
catalog = root / "catalog/src/main/kotlin/com/aritxonly/teakui/catalog"
pages = set(re.findall(r'page\("([^"]+)"', "\n".join(
    p.read_text() for p in catalog.glob("Deadliner*.kt")
)))
app = args.deadliner / "app/src/main"
src = app / "java/com/aritxonly/deadliner"
expected = set(re.findall(r': SettingsRoute\("([^"]+)"', (src / "SettingsActivity.kt").read_text()))
expected.update("intro_" + key for key in re.findall(r'id = "(guide_scene_\d+)"',
    (src / "intro/IntroGuideSceneConfig.kt").read_text()))
sections = re.search(r'enum class MainSection\s*\{([^}]+)', (src / "ui/main/shared/MainHostState.kt").read_text()).group(1)
main_destinations = {"LIST": "tasks", "OVERVIEW": "overview", "CAPTURE": "capture", "LIFI": "lifi"}
expected.update(main_destinations[name] for name in re.findall(r'[A-Z_]+', sections))
activities = {
    "MainActivity": "tasks", "IntroActivity": "intro_cover", "SettingsActivity": "main",
    "AddDDLActivity": "add", "ArchiveActivity": "archived", "PlaceholderActivity": "placeholder",
    "CaptureActivity": "capture", "OverviewActivity": "overview", "FocusTimerActivity": "focus_timer",
    "CategoryManagementActivity": "categories", "DeadlineDetailActivity": "detail",
    "TaskWidgetConfigurationActivity": "widget_config",
}
# 这些入口直接分派 Intent 后 finish，没有独立的页面。
dispatchers = {"LauncherActivity", "NotificationTaskActionActivity", "NotificationMetadataActionActivity", "FocusNotificationActionActivity"}
activity_names = {node.attrib["{http://schemas.android.com/apk/res/android}name"].split(".")[-1]
                  for node in ET.parse(app / "AndroidManifest.xml").findall(".//activity")}
unknown = activity_names - activities.keys() - dispatchers
if unknown:
    raise SystemExit(f"新增 Activity 尚待分类 {sorted(unknown)}")
expected.update(activities[k] for k in activity_names - dispatchers)
if missing := expected - pages:
    raise SystemExit(f"缺少 Mock {sorted(missing)}")
print(f"已核对 {len(activity_names)} 个 Activity、主导航、设置路由与引导场景；共 {len(pages)} 个 Deadliner Mock 页面。")
