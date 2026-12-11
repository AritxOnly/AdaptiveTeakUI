# AdaptiveTeakUI 迁移指南

可以逐页迁移 Android Compose 应用。先按[接入指南](getting-started.md)接入公共库并安装主题宿主，然后从页面骨架、设置控件和主导航开始。现有 ViewModel、持久化键、导航目的地、列表滚动状态和业务回调都可以直接接入新组件。

## 1. 迁移主题和设置

在 Activity 或导航宿主的 Compose 根节点使用 `TeakUITheme`。应用已有主题偏好时，用 `ThemeMode` 和 `dark` 接入；跟随设备可调用 `deviceThemeMode()`。用 `supportedModes` 构造主题选择列表。

| 已有组件 | AdaptiveTeakUI 入口 |
| --- | --- |
| `MiuixTheme`、`COUITheme` 或应用根主题 | `TeakUITheme` |
| 设置页 Scaffold、分组 Card | `TeakSettingsPage` + `section`，或嵌入式 `TeakSettingsGroupCard` |
| 开关、下拉、跳转行 | `Toggle`、`Picker`、`NavigationRow` |
| 自定义表单及控件 | `TeakForm`、`TeakSwitch`、`TeakCheckbox`、`TeakPlainTextField` 等 |
| 对话框、底部面板 | `TeakAlert`、`TeakSheet` |

`Picker` 使用 `TeakOption(value, label)`。用原有存储值作为 `value`，每个值保持唯一。非空选项中应包含当前选中值。

## 2. 迁移顶栏、分段与底栏

已有 `LazyColumn` 或 `LazyVerticalGrid` 时，将同一个状态传给正文和页面宿主，使顶栏与实际滚动同步。用页面传下来的 `PaddingValues` 留出工具栏空间。

```kotlin
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.aritxonly.teakui.TeakPage
import com.aritxonly.teakui.teakScroll

@Composable
fun ArchivePage(onBack: () -> Unit) {
    val listState = rememberLazyListState()
    TeakPage(title = "归档", scroll = teakScroll(listState), onBack = onBack) { padding ->
        LazyColumn(state = listState, contentPadding = padding) {
            items(30) { index -> Text("第 ${index + 1} 条") }
        }
    }
}
```

普通顶栏可用 `TeakTopBar`。主屏顶部有频道切换时，把选中项与回调放进 `TeakHeaderSegments`，传给 `TeakListPage` 或 `TeakNavigationScaffold`。给分段配置传 `Modifier.systemMaterial()` 可启用随主题变化的表面；独立分段可用 `TeakSegmentedBar`。

`TeakNavigationScaffold` 自带底栏或侧栏和页面材质。保留自建主壳时，可使用 `AdaptiveDock`；让正文录层延伸到底栏下方，给列表尾部留出底栏和系统导航栏的空间，并让底栏在正文录层之外采样。具体槽位见[页面](../apiref/page.md)和[导航](../apiref/navigation.md)。

### 将旧的顶栏渐显逻辑交给材质宿主

`TeakOverlayTopBarMaterial` 与 `ProgressiveTopBarMaterial` 都接收 `scrollProgress: Float? = null`。将已有的 `0f..1f` 进度直接传入即可：

```kotlin
ProgressiveTopBarMaterial(scrollProgress = progress) {
    TeakTopBar(title = "任务", onBack = onBack)
}
```

滚动进度驱动 Hyper 玻璃渐显，Color 和 Origin 的材质保持常驻。进度只影响材质，标题、分段和按钮保持可见。使用标准页面时由页面接线；播放器等自定义宿主已经处理状态栏高度时，可按需传入 `includeStatusBar = false`。

## 3. 迁移内容圆角和图标

- 业务卡片可用 `TeakContainer(contentPadding = PaddingValues(16.dp)) { … }`。已有 Card 保留内容和交互，将 `shape` 换为 `teakContainerShape(defaultRadius = …)`。在 `TeakUITheme` 内使用 `TeakTheme(cornerRadius = 24.dp)` 覆盖当前子树的 G2 圆角。
- `AdaptiveTeakUIIcons.current.Search` 可迁为 `TeakIcons.Search`，旧入口继续兼容。默认 Color 仅为返回、设置采用 COUI 字形。各主题固定映射使用 `TeakIcons.Hyper/Color/Origin`，原生图库使用 `TeakIcons.miuix/coui`。
- 底栏既有矢量可用 `icon.scale(0.9f)`。drawable 可用 `TeakIcons.resourceFrom(res, scale = 0.9f)` 或 `TeakIcons.resourceFrom(res).scale(0.9f)`，返回适用于 `Image`、`Icon` 或 `AppGlyph` 的 `Painter`。接收 `ImageVector` 的导航入口继续传矢量。比例可以由应用按资源维护。

## 4. 迁移后核对

- 切换 Hyper、Color、Origin，检查浅色、深色、回顶与滚动时的顶栏材质。
- 检查切换 Tab 后的列表位置、横屏或宽屏导航、系统栏留白，以及滚动到底时最后一项是否可点。
- 改动设置后重新打开页面，检查保存值与实际生效的功能。打开和关闭常用弹层，检查系统返回。
- 构建 Debug APK 并运行应用已有的单测。对照现有快照检查标题、分段、圆角与底栏图标尺寸。

字重、圆角、材质和组件的参数与重载见 [API 参考](../apiref/README.md)。
