# AdaptiveTeakUI 接入指南

AdaptiveTeakUI 面向 Android Jetpack Compose。应用依赖 `:teakui`，由 `TeakUITheme` 提供 Hyper、Color 和 Origin 的组件、配色与材质。最低支持 Android 13（API 33）。

## 1. 添加依赖

当前走 Gradle composite build。下面假设 `MyApp` 和 `AdaptiveTeakUI` 在同一父目录。团队和 CI 可以为库固定同一 Git SHA，例如用子模块记录版本。构建使用 JDK 21、Android SDK 37.2 和 Build Tools 37.0.0。保留宿主工程的 Git 元数据和至少一个提交，Miuix 构建会读取 Git 版本信息。Gradle、AGP、Kotlin 和 Compose 以所选提交的 [wrapper](../gradle/wrapper/gradle-wrapper.properties) 和 [版本目录](../gradle/libs.versions.toml) 为准。

在 `MyApp` 根目录执行：

```sh
git clone https://github.com/AritxOnly/AdaptiveTeakUI.git ../AdaptiveTeakUI
python3 ../AdaptiveTeakUI/tools/setup-miuix.py
```

脚本准备库锁定的 Miuix 源码及补丁。已有同一份补丁快照时，可以用环境变量 `MIUIX_SOURCE` 指定其位置。

在应用根目录的 `settings.gradle.kts` 添加：

```kotlin
includeBuild("../AdaptiveTeakUI")
```

在 Compose 应用模块的 `build.gradle.kts` 添加：

```kotlin
dependencies {
    implementation("com.aritxonly.teakui:teakui:unspecified")
}
```

这组坐标由 `includeBuild` 解析到本地 `:teakui`。应用的依赖仓库应包含 `google()` 和 `mavenCentral()`。

## 2. 显示第一个页面

在 Activity 的 `setContent` 中调用下面的 `ExampleSettings()`。将 `enableEdgeToEdge()` 放在 `setContent` 前，页面组件会处理自身所需的系统栏留白。

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.aritxonly.teakui.TeakSettingsPage
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.section

@Composable
fun ExampleSettings() {
    var backgroundPlayback by rememberSaveable { mutableStateOf(false) }

    TeakUITheme {
        TeakSettingsPage(title = "播放设置") {
            section("播放") {
                Toggle(
                    title = "后台播放",
                    checked = backgroundPlayback,
                    onCheckedChange = { backgroundPlayback = it },
                )
            }
        }
    }
}
```

默认按设备厂商选择主题，并跟随系统明暗。也可显式传入 `TeakUITheme(mode = ThemeMode.Origin)` 或 `TeakUITheme(mode = mode, dark = dark)`。实际应用可以直接将 ViewModel 的状态和更新回调接到设置行。

## 3. 选择页面入口

| 场景 | 使用 |
| --- | --- |
| 设置页 | `TeakSettingsPage`、`section` 和设置行 DSL |
| 列表页 | `TeakListPage`，需要保留列表位置时传入 `listState` |
| 已有布局或网格 | `TeakPage`，将滚动状态和页面留白交给正文 |
| 主导航 | `TeakNavigationScaffold`，按窗口大小使用底栏或侧栏 |
| 页面浮层 | 在页面的 `overlays` 插槽放入 `TeakAlert`、`TeakSheet` |
| 卡片和内容容器 | `TeakContainer`，通过 `TeakTheme(cornerRadius = …)` 设置局部圆角 |
| 图标 | 使用 `TeakIcons.*` 或 `TeakIcons.resourceFrom(res)` |

构建运行可用 `./gradlew :app:assembleDebug`。已有 Compose 项目可继续阅读[迁移指南](migration.md)，完整接口见 [API 参考](../apiref/README.md)。
