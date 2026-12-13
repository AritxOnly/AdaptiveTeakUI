# AdaptiveTeakUI

一个面向 Android Compose 的自适应组件库。应用依赖 `:teakui`，通过 `com.aritxonly.teakui` 使用页面、设置项、导航和浮层。Android 13 起可用。

```kotlin
TeakUITheme(mode = ThemeMode.Hyper) {
    TeakSettingsPage(title = "播放设置", onBack = onBack) {
        section("播放") {
            Toggle(
                title = "后台播放",
                description = "离开视频页面后继续播放音频",
                checked = settings.backgroundPlayback,
                onCheckedChange = onBackgroundPlaybackChange,
            )
            Picker("默认清晰度", qualityOptions, settings.quality, onQualityChange)
        }
    }
}
```

`TeakOption<T>` 用值标识选项。应用持有选中值、表单、导航目的地和弹层可见状态。`TeakUITheme()` 在 OPPO、OnePlus、realme 设备上默认选择 Color，vivo 和 iQOO 设备默认选择 Origin，其余设备默认选择 Hyper。可以显式覆盖。明暗默认跟随系统，也可以通过 `TeakUITheme(mode, dark = …)` 接入应用已有的明暗偏好。`supportedModes` 是当前可选主题，Material3 为预留枚举值。

基础控件以 Hyper 正文为字号基准，默认正文、设置行标题与常规按钮文字均为 17sp。Color 以 COUI 的 bodyXL 为锚点，等比调整整套字阶，保留各角色的字重和相对行高。通过 `TeakUI.body` 可取得当前主题的标准正文样式。

Origin 的顶栏工具可共用一块玻璃，也可指定 `TeakToolArrangement.Separate`。各按钮保留独立的点击和无障碍动作。可交互的独立胶囊使用 `Modifier.systemMaterial(interactive = true)`。

```kotlin
TeakTopBar("媒体库", onBack = onBack) {
    TeakToolGroup(TeakToolArrangement.Joined) {
        TeakTopGlassButton(onSearch) { SearchIcon() }
        TeakTopGlassButton(onMore) { MoreIcon() }
    }
}
```

## 使用文档

- [接入指南](docs/getting-started.md)
- [迁移指南](docs/migration.md)
- [API 参考](apiref/README.md)

## 模块

| 模块 | 内容 |
| --- | --- |
| adapter | 公开组件、作用域和稳定值类型。实现主题通过需要 opt-in 的 Page、Preference、Control、Navigation 和 Overlay 接口接入 |
| teakui | 装配内置实现与设备策略，应用的唯一入口 |
| components | 可组合的页面骨架、顶栏、玻璃表面、导航、菜单、设置和弹层，包含共享图标资源 |
| lucide | 完整 Lucide 与 Lucide Extended 的 Compose 矢量、别名和主题字重 |
| theme-hyper | 把 Hyper 的组件接口接到柔光玻璃、渐进顶栏及 Miuix 控件 |
| theme-origin | OriginOS 标题栏、连续曲率工具组、可交互折射材质、拖动透镜底栏与设置控件 |
| theme-color | COUI 2.1.0 的主题、偏好项、凝光顶栏、悬浮底栏、侧栏、对话框和底部面板 |
| catalog | 使用公共 API 的 Android 示例，无网络账户和后端依赖 |

新增内置主题时，在对应的主题模块实现 `ThemeAdapter`。其中 `TopBarRenderer` 负责标题、操作和系统栏留白，渐进顶栏的 `ProgressiveTopBarLayers` 提供显现进度、背景绘制及前景材质源，`TeakFormControls` 负责设置行与分组表面。材质实现通过 `PageMaterialRenderer` 注册页面录层、正文录制和独立浮层的采样源，`TeakPageMaterialSource` 传递 Compose 的绘制上下文及实时坐标。在 `:teakui` 的 `RegisteredThemes.kt` 注册该模式的适配器和 Compose 主题宿主后，`supportedModes` 会包含新主题。在 `:adapter` 的 `deviceThemeMode` 中设置匹配厂商，使用“跟随”的应用页面就会走新主题的实现。

嵌入业务列表时，`TeakForm` 提供原生分组卡片、设置入口、下拉选项、单选、复选、开关、滑杆和单行输入。业务页可将已有列表状态传给 `TeakListPage`，通过 `TeakPullToRefresh` 接入刷新动作，在双栏窗口中单独使用 `TeakNavigationRail`。使用 `TeakSettingsGroupCard { item(key) { … } }` 声明分组卡片及各行。Color 由 COUI 的 `CardListGroup` 将组内分隔线对齐标题，并处理首末行、选择态和按压反馈。

列表入口 `TeakListPage` 和 `TeakSettingsPage` 自动关联滚动状态。自定义布局可用 `TeakPage(title, scroll = teakScroll(listState)) { padding -> … }` 并将同一状态及留白交给内容。两个主题统一使用 bdFun 的 Hyper 蓝（#3482FF），Color 使用 COUI 官方单色主题生成配套色。Hyper 底栏的图标在上、文字在下，有色独立按钮使用 onPrimary 前景色。浅色页面与分组底色分别为 #F3F3F3 和 #FFFFFF，深色分别为 #000000 和 #242424。bdFun 设置分类图标和颜色来自原应用的 settings-seperation.json。列表页和设置页的 topBarAction 提供随主题呈现的顶部操作。Hyper 顶部操作区在回顶时回到平面态，页面只录制内容，浮层和底栏在录制层之外采样。Color 使用 COUI 的 `TopAppBarGlow`。固定顶栏从列表的实际位置计算凝光强度，折叠顶栏使用官方的 `glowScrollOffsetPx()`。分段顶栏先绘制页面凝光，中央 Segment 轨道和两侧工具按钮在它上面共用 COUI FloatingToolbar 的背景材质和外阴影。选中框在轨道之上单独绘制。

`TeakNavigationScaffold` 按当前窗口宽度选择底栏或侧栏，`TeakTabBar` 可用于明确需要底栏的页面。独立动作使用 `TeakAction`，可省略，可选择 Neutral 或 Accent。设置与表单提供 Toggle、Picker、NavigationRow、ValueRow、TextField 以及独立开关、复选、按钮与滑杆。页面的 `overlays` 插槽承载 `TeakAlert` 和 `TeakSheet`。

Deadliner 任务首页使用 `TeakHeaderSegments` 在顶栏中央切换任务和习惯，左右分别放置筛选和设置。底栏导航实验和任务首页都有可滚动的分类色卡片，便于观察内容经过悬浮材质时的效果。

### 自适应图标

`TeakIcons.*` 从当前主题选择 MIUIX 或项目已固定的 Lucide / Lucide Extended 图形，返回可直接传给 Compose 的 `ImageVector`。使用 Lucide 扩展时按名导入；基本图标和 Lucide 同名时，基本图标优先，也可通过 `TeakIcons.lucide` 指定 Lucide 版本。

| 入口 | 默认图标 |
|---|---|
| `TeakIcons.Hyper.*` | MIUIX 预设和常规 Lucide；分享使用 Medium |
| `TeakIcons.Color.*` | 按映射使用 COUI 2.1.0 图形或固定 Lucide 图形；Phone、Play、Recent、Report 保持 MIUIX |
| `TeakIcons.Origin.*` | MIUIX Demibold 和加粗 Lucide；仅有 Basic 版本的图标沿用该版本 |

固定主题目录可在普通 Kotlin 代码中使用。`TeakIcons.miuix` 和 `TeakIcons.coui` 是原生图标库的单例，需要像上游一样导入扩展属性。`com.aritxonly.teakui.icons.*` 同时提供通过实例访问 MIUIX Basic、各字重和 Glass 目录的扩展。

```kotlin
import com.aritxonly.teakui.icons.*
import com.aritxonly.teakui.icons.lucide.CameraDuotone
import io.github.suqi8.coui.kmp.icon.extended.Search
import top.yukonga.miuix.kmp.icon.extended.Search

val originCamera = TeakIcons.Origin.CameraDuotone
val nativeSearch = TeakIcons.coui.Search
val lightSearch = TeakIcons.miuix.Light.Search

@Composable
fun ToolbarIcons() {
    Icon(TeakIcons.Search, contentDescription = "搜索")
    Icon(TeakIcons.Search.enforceCOUIIcons(), contentDescription = "搜索")
    Icon(TeakIcons.CameraDuotone, contentDescription = "相机")
    Icon(TeakIcons.Search.weight(ws = mapOf(WeightRole.Origin to 400, WeightRole.Hyper to 500)), contentDescription = "搜索")
    Icon(TeakIcons.Search.enforceWeight(w = 400).scale(0.9f), contentDescription = "搜索")
    Icon(TeakIcons.resourceFrom(R.drawable.app_icon, scale = 0.9f), contentDescription = "应用图标")
}
```

`.enforceCOUIIcons()` 只在当前为 Color 主题且该语义有 Color 映射时替换，例如 `ArrowRight` 对应 COUI ChevronForward，`SearchCleanup` 对应 COUI Clear，`ExpandMore` 对应 Lucide Fullscreen；显式保持 MIUIX 的语义不替换。`resourceFrom` 返回 Android drawable 对应的 Compose Painter，可传给 `Icon`、`Image` 或 `AppGlyph`；要保留彩色图片的原色可使用 `Image`。`resourceFrom(res).scale(0.9f)` 与 `resourceFrom(res, scale = 0.9f)` 等价。矢量和 Painter 都围绕中心缩放，布局尺寸和点击范围不变。

`enforceWeight` 接受 1 到 1000，`weight` 只覆盖指定主题。MIUIX 语义图标选最接近的原生档位（300、350、400、500、600），单字重 COUI 语义图标显式选重时使用对应 MIUIX 字形。Lucide 调整原始矢量的描边，纯填充路径保留原始轮廓。连续调用时，后一次显式选择生效。原有 `AdaptiveTeakUIIcons.current` 和 `forTheme(mode)` 继续可用。

`Back` 用于离开页面，`ChevronBackward`、`ChevronForward` 用于前后翻项。`drawables` 收录预设审阅过的 Lucide / Lucide Extended 素材，保留轮廓、实心、镂空及选中态。全量目录通过 `lucide` 提供 5,384 个图形，含轮廓、实心、双色及上游保留的旧图形。按名导入 `com.aritxonly.teakui.icons.lucide` 下的扩展属性即可使用；上游别名复用同一图形。COUI 设置行通过 `TeakSettingsCategoryGlyph` 显示分类色图标，行首间距与标题对齐。来源记录见 [图标来源](components/docs/PROVENANCE.md)。

### 分段顶栏和系统材质

`TeakRootPage` 从外层 `TeakUITheme` 读取设计风格。Hyper 使用 bdFun 基于 MIUIX 调整的标题位置、折叠动画和宽屏布局。Color 的折叠标题由 COUI `TopAppBar` 绘制，固定标题由 `SmallTopAppBar` 绘制。保留业务列表时，在首项用 `TeakLargeTitle` 提供大标题，配合 `TrackTeakPageScroll` 绑定列表滚动。沉浸式页面只有右侧操作时，可在已有材质宿主内使用 `TeakActionTopBar`。

在 `TeakUITheme` 内，独立分段控件和顶栏配置接受相同的材质修饰符。普通 Compose 容器也能使用它。

```kotlin
TeakSegmentedBar(labels, selected, onSelect, maxDisplay = 3.toSegmentMaxDisplayNumber(), modifier = Modifier.systemMaterial())
Box(Modifier.size(48.dp).systemMaterial(interactive = true).clickable(onClick = onSearch),
    contentAlignment = Alignment.Center) { icon() }
```

`systemMaterial()` 同时提供玻璃表面和外阴影。Hyper 使用当前柔光玻璃的阴影预设，顶栏在平面与玻璃间过渡时投影随之变化。COUI 使用悬浮导航胶囊的投影参数。组件自己负责将外阴影画在裁剪层之外，调用方只需添加一次材质。

启用 COUI 材质后，静止的玻璃表面也会沿轮廓绘制边缘高光。`interactive` 默认关闭，传入 `true` 后，手指按下和短拖时会出现跟手光斑，控件随之形变，松手回弹。点击、长按等业务动作由调用方提供。

将 `modifier = Modifier.systemMaterial()` 传给 `TeakHeaderSegments` 即可在页面顶栏启用。省略时使用平面分段控件。默认完整展示所有选项。用 `3.toSegmentMaxDisplayNumber()` 设置上限，支持任意正奇数。已有的 `SegmentMaxDisplay.Three` 等写法仍可使用。选项总数可以是偶数。设置上限后，选项数超过上限时，两个主题共用 bdFun 的布局、边缘提示、拖动与吸附，可用 `position` 关联连续翻页位置。Color 保留 COUI 的滑块形状与阴影，选中底色和文字颜色与同一场景的 Hyper 共用宿主色板。完整展示时 Color 使用官方 SegmentButton。Hyper 的轨道和滑块沿 Kyant 的连续曲率 Capsule 绘制，Color 使用 COUI 的软胶囊轮廓。两种布局均由组件管理裁切和投影。Hyper 的顶栏和底栏可采样背后的页面，录制中的列表内容使用主题回退表面。COUI 的普通容器在浮层槽位读取页面录制层，应用官方悬浮工具栏的模糊和混色配方。录制层内部使用主题回退底色。顶栏 Segment 和左右工具按钮共用 COUI FloatingToolbar 的混色与阴影，采样正文叠加凝光后的画面。新增主题通过 `MaterialRenderer` 实现普通容器材质，并在分段控件中处理同一请求。

整数转换同时支持常量和运行时数据。Catalog 已在调用模块启用 Kotlin 编译检查。其他 Android 模块使用相同的构建配置即可在编译时拒绝偶数、零和负数常量：

```kotlin
dependencies {
    add("kotlinCompilerPluginClasspath", project(":segment-compiler"))
}
```

通过 Gradle composite build 引入本库时，将上面的项目依赖替换为 `"com.aritxonly.teakui:segment-compiler:unspecified"`。检查器跟随仓库锁定的 Kotlin 版本。运行时才能确定的值会在转换时校验，非法值抛出 `IllegalArgumentException`。仅引入 UI 库时也有这层校验。

### 对话框

```kotlin
TeakAlert(
    confirmButton = PresetButton("保存") { save(); close() },
    dismissButton = PresetButton("取消", PresetButtonRole.NORMAL, onClick = close),
    actionButtons = listOf(PresetButton("删除", PresetButtonRole.ERROR) { delete(); close() }),
    title = "编辑记录",
    content = "保存当前更改？",
    visible = showDialog,
)
```

正文也可通过末尾的 Composable lambda 传入。附加按钮按列表顺序从上到下排列，底行左侧取消、右侧确认。按钮的 `onClick` 负责业务动作与关闭；遮罩和系统返回默认调用取消回调，可通过 `onDismissRequest` 指定。PRIMARY 使用主题色，NORMAL 使用次级底色，WARNING 使用次级底色与错误色文字，ERROR 使用错误色与 onError 文字。`PresetButtonColors(containerColor, contentColor)` 可覆盖单个按钮的配色。

## 运行 Demo

使用 JDK 21、Android SDK 37.2 和 Build Tools 37.0.0。从本仓库根目录执行：

```sh
python3 tools/setup-miuix.py
./gradlew :catalog:assembleDebug
./gradlew :catalog:installDebug
```

必须先准备含补丁的 Miuix 快照，缺失时构建不会回退到 Maven。准备 Miuix 的脚本也接受 `--source /path/to/pinned-snapshot`。Gradle 也支持通过 `MIUIX_SOURCE` 指向现成的固定快照。Demo 的 applicationId 是 `com.aritxonly.teakui.catalog`。

| Demo 入口 | 可体验内容 |
| --- | --- |
| 组件总览 | 可切换 Hyper / Color。六组交互示例覆盖普通 Box 的材质对照、设置行与表单、基础控件、分段与导航、滚动页面、对话框与面板 |
| bdFun 设置 | 读取随包的 bdFun 设置索引，覆盖七个分类。切换开关、选择下拉选项，测试列表折叠与回顶 |
| Deadliner 设置 | 实际设置路由的主、二、三级页面；外观、行为等页面保留源应用的插图。材质实验含可操作的对话框与底部面板 |
| 底栏 Tab 导航 | 可切换 bdFun 的首页、动态、我的三项导航与 Deadliner 四项导航。在同一页面试用无独立按钮、中性独立按钮、主题色独立按钮。点击独立按钮新建任务，返回保留原 Tab |
| Deadliner 页面 | 任务与习惯、编辑、搜索、详情、归档、概览、趋势、月报、专注计时、速记、Lifi、分类、小组件和首次引导。支持从详情改任务、保存、归档，从速记或示例对话生成任务草稿 |

组件图鉴使用 `CatalogScreenshots` 的 `pages`、`components`、`segments`、`material`、`details`、`dark`、`wide` 七个截图集。每组包含 Hyper 和 Color 的 `pages.tsv` 与 PNG。在完成截图的模拟器上，可导出单文件离线 HTML：

```bash
adb pull /sdcard/Android/data/com.aritxonly.teakui.catalog/files/review ./atlas-captures
python3 tools/atlas/build.py ./atlas-captures catalog/build/reports/mvp/AdaptiveTeakUI-主题对照图鉴.html
```

Mock 使用会话内状态；账户、AI、通知、系统权限、外部链接、同步、支付和磁盘备份以本地示例表现。部分二三级页保留代表性控件。页面覆盖以当前 Android 来源的可见 Activity、设置路由、主导航与引导场景为基线，后续可逐页提高视觉保真度。Launcher 和三个通知分派 Activity 没有独立页面。

## 验证

```sh
python3 tools/check-deadliner-pages.py ../Deadliner
./gradlew :theme-hyper:testDebugUnitTest
./gradlew :catalog:connectedDebugAndroidTest
```

设备测试在两个主题下逐页检查标题可见语义，另行验证从首页切换主题、设置选择、底栏独立动作、弹窗确认及面板关闭。独立 APK 位于 `catalog/build/outputs/apk/debug/catalog-debug.apk`。

## 来源

- Hyper 的本地迁移基线为 bdFun `c972f0f2`，其中 TeakGlassSurface 与 TeakFloatingTabBar 采用迁移时工作区已有的本地版本。保留原 TeakUI 实现包、逐文件来源清单与第三方许可证。库的公共入口使用新包名。[来源清单](theme-hyper/docs/PROVENANCE.md)
- Android Deadliner 页面和插图基线为 `3b561656`。插图按演示程序的系统色资源适配，原项目采用 MIT 许可证。[许可证](theme-hyper/third_party/deadliner/LICENSE)
- Color 依赖 Maven Central 的 COUI 2.1.0。页面和材质桥接参考官方 `2a6ac547` 示例，随项目保留 Apache 2.0 许可证。[官方脚手架](https://github.com/suqi8/coui/blob/2a6ac5478295fee5f086f66da18f5ef770dd430f/.claude/skills/coui-app/references/scaffold.md) · [许可证](theme-color/COUI-LICENSE)
- 仓库沿用 bdFun 的 GPLv3 许可证。[LICENSE](LICENSE)


Miuix 固定于 compose-miuix-ui 的 `bc1024d78a154f5167efff262ae5ed66264c481e`（Apache-2.0）。`tools/setup-miuix.py` 在固定源码上应用 `tools/miuix-patches/` 中的导航、玻璃弹层补丁以及脚本中的下拉刷新几何补丁；这些修改与 bdFun 共用。升级上游时应重新核对补丁与许可证。`--target` 可指定输出目录，供组合构建宿主复用同一份脚本和补丁。

### 顶栏材质 API

`TeakOverlayTopBarMaterial(scrollProgress = progress) { … }` 和 `ProgressiveTopBarMaterial(scrollProgress = progress) { … }` 接收页面的归一化进度。Hyper、Color 和 Origin 的顶栏背景都按进度渐进模糊。Hyper 的前景玻璃也随滚动渐显，Color 和 Origin 的前景玻璃常驻。省略参数时，两个宿主都能读取页面提供的进度，浮层宿主保留已有的 Hyper 自绘背景插槽。

### 内容容器圆角

用 `TeakTheme(cornerRadius = 24.dp)` 建立设备主题或覆盖已有主题的子树，或者在带调色板的 `TeakUITheme` 入口传入同名参数。设置卡片、分组和 `TeakContainer` 使用最近作用域的 G2 连续曲率轮廓。未指定时保留组件原有默认半径，`0.dp` 可绘制直角。

```kotlin
TeakTheme(cornerRadius = 24.dp) {
    TeakContainer(contentPadding = PaddingValues(16.dp)) { Text("详情") }
    TeakTheme(cornerRadius = 12.dp) {
        Card(shape = teakContainerShape()) { Text("关联条目") }
    }
}
```
