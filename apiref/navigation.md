# 导航、底栏与分段

`TeakNavigationScaffold` 随窗口宽度切换底栏和侧栏；已有宿主可使用 `AdaptiveDock`、`TeakTabBar` 或 `TeakNavigationRail`。Tab key 保持唯一且选中 key 必须存在。以 `TeakHeaderSegments` 配置顶栏分段，以 `TeakSegmentedBar` 绘制独立分段。

`maxDisplay` 默认完整显示，传入 `3.toSegmentMaxDisplayNumber()` 可设置可见上限。上限接受任意正奇数，选项总数可以是偶数。独立底栏按钮通过 `TeakAction` 或 `AdaptiveDock` 的 `action` 插槽传入。

[`TeakNavigationScaffold`](#teaknavigationscaffold) · [`AdaptiveDock`](#adaptivedock) · [`TeakTabBar`](#teaktabbar) · [`TeakHeaderSegments`](#teakheadersegments) · [`TeakSegmentedBar`](#teaksegmentedbar) · [`SegmentMaxDisplay`](#segmentmaxdisplay)

[返回 API 索引](README.md)

## SystemMaterial.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt)

### TeakSegmentedBar

默认显示全部标签。设置可见项上限时使用正奇数。选项超过上限后，分段条支持拖动，并可通过 `position` 跟随分页进度。设置 `fullWidth = true` 时在父级可用宽度内显示全部标签，各主题按可用空间分配项宽，忽略 `maxDisplay`。

```kotlin
@Composable
fun TeakSegmentedBar(
    labels: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    position: State<Float>? = null,
    maxDisplay: SegmentMaxDisplay = SegmentMaxDisplay.All,
    fullWidth: Boolean = false,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L68)

## AdaptiveDock.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/AdaptiveDock.kt)

### LocalAdaptiveDockHeight

```kotlin
val LocalAdaptiveDockHeight
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/AdaptiveDock.kt#L12)

### AdaptiveDockItem

首页导航项；badge 为 null 时隐藏，为空时显示圆点。

```kotlin
data class AdaptiveDockItem(
    val key: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon,
    val enabled: Boolean = true,
    val badge: String? = null,
    val iconScale: Float = 1f,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/AdaptiveDock.kt#L15)

### AdaptiveDock

```kotlin
@Composable
fun AdaptiveDock(
    items: List<AdaptiveDockItem>, selectedKey: String, onSelect: (String) -> Unit,
    modifier: Modifier = Modifier, selectedColor: Color = Color.Unspecified,
    action: (@Composable () -> Unit)? = null,
)
```

另提供 `onDragSelect: (String) -> Unit` 必填的重载，用于区分拖动与点击；原入口仍将两者交给 `onSelect`。

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/AdaptiveDock.kt#L26)

## Components.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt)

### ActionTone

```kotlin
enum class ActionTone
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L11)

### ActionTone.Neutral

```kotlin
Neutral
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L11)

### ActionTone.Accent

```kotlin
Accent
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L11)

### TeakTab

```kotlin
data class TeakTab(val key: String, val label: String, val icon: ImageVector)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L13)

### TeakBarAction

```kotlin
data class TeakBarAction(val label: String, val icon: ImageVector, val onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L14)

### TeakAction

独立底栏按钮可通过 `glassColor` 指定玻璃底色。四参数构造沿用主题与 `tone` 的默认配色。

```kotlin
data class TeakAction(
    val label: String,
    val icon: ImageVector,
    val tone: ActionTone,
    val onClick: () -> Unit,
    val glassColor: Color?,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L15)

### TeakTabBar

```kotlin
@Composable
fun TeakTabBar(tabs: List<TeakTab>, selected: String, onSelect: (String) -> Unit, action: TeakAction? = null)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L107)

### TeakNavigationRail

```kotlin
@Composable
fun TeakNavigationRail(tabs: List<TeakTab>, selected: String, onSelect: (String) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L139)

## Navigation.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Navigation.kt)

### TeakHeaderSegments

```kotlin
data class TeakHeaderSegments(
    val labels: List<String>,
    val selected: Int,
    val onSelect: (Int) -> Unit,
    val leading: TeakBarAction,
    val trailing: TeakBarAction,
    val modifier: Modifier = Modifier,
    val position: State<Float>? = null,
    val maxDisplay: SegmentMaxDisplay = SegmentMaxDisplay.All,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Navigation.kt#L11)

### TeakNavigationScaffold

```kotlin
@Composable
fun TeakNavigationScaffold(
    title: String,
    tabs: List<TeakTab>,
    selected: String,
    onSelect: (String) -> Unit,
    action: TeakAction? = null,
    onBack: (() -> Unit)? = null,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Navigation.kt#L27)

```kotlin
@Composable
fun TeakNavigationScaffold(
    title: String,
    tabs: List<TeakTab>,
    selected: String,
    onSelect: (String) -> Unit,
    action: TeakAction? = null,
    onBack: (() -> Unit)? = null,
    segments: TeakHeaderSegments?,
    overlays: @Composable () -> Unit = {},
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Navigation.kt#L38)

## SegmentMaxDisplay.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt)

### SegmentMaxDisplay

A centered segment viewport with the same number of neighbors on each side.

```kotlin
@JvmInline
value class SegmentMaxDisplay private constructor(val count: Int)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L5)

### SegmentMaxDisplay.Companion

```kotlin
companion object
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L6)

### SegmentMaxDisplay.Companion.One

```kotlin
val One
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L7)

### SegmentMaxDisplay.Companion.Three

```kotlin
val Three
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L8)

### SegmentMaxDisplay.Companion.Five

```kotlin
val Five
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L9)

### SegmentMaxDisplay.Companion.All

```kotlin
val All
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L10)

### SegmentMaxDisplay.Companion.centered

For example, three neighbors on each side gives seven visible segments.

```kotlin
fun centered(neighborsPerSide: Int): SegmentMaxDisplay
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L13)

### toSegmentMaxDisplayNumber

Converts a positive odd display count, including values supplied at runtime.

```kotlin
fun Int.toSegmentMaxDisplayNumber(): SegmentMaxDisplay
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt#L23)

## AdaptiveScrollableTabs.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/AdaptiveScrollableTabs.kt)

### AdaptiveScrollableTabs

支持滚动的分段控件。指示器以弹簧动画在选项之间移动；传入 `position` 可跟随连续分页位置。设置 `fullWidth = true` 时整行显示所有选项，忽略 `itemWidth`、`scrollable` 和 `maxVisibleItems`。Hyper 和 Origin 的玻璃分段以主题 `primary` 和 `onPrimary` 绘制选中项。

```kotlin
@Composable
fun AdaptiveScrollableTabs(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    itemWidth: Dp = 74.dp,
    materialAlpha: Float = 1f,

    position: State<Float>? = null,

    scrollable: Boolean = false,

    maxVisibleItems: Int = 3,
    fullWidth: Boolean = false,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/AdaptiveScrollableTabs.kt#L59)

## ImmersiveTextTabRow.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ImmersiveTextTabRow.kt)

### ImmersiveTextTabRow

MIUIX text tabs that reveal soft glass in immersive mode and retain a container fallback.

```kotlin
@Composable
fun ImmersiveTextTabRow(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    materialProgress: Float? = null,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    leadingControl: (@Composable () -> Unit)? = null,
)
```

用 `fullWidth = true` 让分段按父级的宽度分配标签。此重载可同时传入连续的分页 `position`。

```kotlin
@Composable
fun ImmersiveTextTabRow(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    materialProgress: Float? = null,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    fullWidth: Boolean,
    position: State<Float>? = null,
    leadingControl: (@Composable () -> Unit)? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ImmersiveTextTabRow.kt#L80)

## ScrollableSegment.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ScrollableSegment.kt)

### ScrollableSegment

```kotlin
@Composable
fun ScrollableSegment(
    options: List<String>, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier,
    itemWidth: Dp, materialAlpha: Float, position: State<Float>?, maxVisibleItems: Int,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ScrollableSegment.kt#L45)

## TeakBatchActionBar.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakBatchActionBar.kt)

### TeakBatchAction

```kotlin
@Immutable
data class TeakBatchAction(
    val key: String,
    val label: String,
    val enabled: Boolean = true,
    val danger: Boolean = false,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakBatchActionBar.kt#L36)

### TeakBatchActionBar

批量管理用的小型悬浮操作条：从右下角浮出，外观与底栏同一套玻璃胶囊。

全选 / 删除 / 移动到 / 复制到都放在这里，避免再占一行列表空间。
隐藏时保留到退场动画结束，避免底部突然“啪”地消失。

```kotlin
@Composable
fun TeakBatchActionBar(
    visible: Boolean,
    actions: List<TeakBatchAction>,
    onAction: (TeakBatchAction) -> Unit,
    modifier: Modifier = Modifier,
    selectedCount: Int = 0,
    backdrop: top.yukonga.miuix.kmp.blur.Backdrop? = LocalTeakBackdrop.current,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakBatchActionBar.kt#L50)

## TeakFloatingNavigationShadow.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingNavigationShadow.kt)

### teakFloatingNavigationShadow

```kotlin
@androidx.compose.runtime.Composable
fun Modifier.teakFloatingNavigationShadow(
    shape: Shape,
    isDark: Boolean,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingNavigationShadow.kt#L8)

## TeakFloatingTabBadge.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBadge.kt)

### AnimatedFloatingTabBadge

```kotlin
@Composable
fun AnimatedFloatingTabBadge(label: String?, modifier: Modifier = Modifier)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBadge.kt#L51)

## TeakFloatingTabBar.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt)

### TeakFloatingTabItem

```kotlin
@Immutable
data class TeakFloatingTabItem(
    val key: String,
    val label: String,
    val selectedIcon: Painter,
    val unselectedIcon: Painter,
    val enabled: Boolean = true,
    val iconScale: Float = 1f,

    val badge: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt#L79)

### TeakFloatingTabLayout

```kotlin
enum class TeakFloatingTabLayout
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt#L90)

### TeakFloatingTabLayout.Horizontal

```kotlin
Horizontal
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt#L91)

### TeakFloatingTabLayout.Stacked

```kotlin
Stacked
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt#L92)

### TeakFloatingTabBar

Deadliner's compact floating bottom tab bar for the MIUIX design system. A caller that enables
advanced material should register its content with a `LayerBackdrop` and either pass that
backdrop here or provide it through `LocalTeakBackdrop`.

首页悬浮胶囊底栏移植并改造自 HyperPiliPlus 的原生实现，
统一收进 TeakUI 供多个 App 复用；来源记录见 docs/PROVENANCE.md。

```kotlin
@Composable
fun TeakFloatingTabBar(
    items: List<TeakFloatingTabItem>,
    selectedKey: String,
    onItemSelected: (TeakFloatingTabItem) -> Unit,
    modifier: Modifier = Modifier,
    layout: TeakFloatingTabLayout = TeakFloatingTabLayout.Horizontal,
    selectionVisible: Boolean = true,
    selectedContentColor: Color = Color.Unspecified,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    onItemDragged: (TeakFloatingTabItem) -> Unit = onItemSelected,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBar.kt#L104)

## TeakFloatingTabBarDefaults.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt)

### LocalTeakDockScrollFraction

仅由页面壳提供滚动收起进度，组件不持有页面滚动状态。

```kotlin
val LocalTeakDockScrollFraction
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L13)

### TeakFloatingTabBarDefaults

```kotlin
object TeakFloatingTabBarDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L15)

### TeakFloatingTabBarDefaults.Height

```kotlin
val Height
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L16)

### TeakFloatingTabBarDefaults.CollapsedHeight

```kotlin
val CollapsedHeight
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L17)

### TeakFloatingTabBarDefaults.CurrentHeight

```kotlin
val CurrentHeight @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L18)

### TeakFloatingTabBarDefaults.HorizontalContentPadding

```kotlin
val HorizontalContentPadding
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L19)

### TeakFloatingTabBarDefaults.VerticalContentPadding

```kotlin
val VerticalContentPadding
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L20)

### TeakFloatingTabBarDefaults.IndicatorHorizontalOverflow

```kotlin
val IndicatorHorizontalOverflow
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L21)

### TeakFloatingTabBarDefaults.MaximumWidth

```kotlin
val MaximumWidth
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L22)

### TeakFloatingTabBarDefaults.MaximumItemWidth

```kotlin
val MaximumItemWidth
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L23)

### TeakFloatingTabBarDefaults.maximumDockWidth

```kotlin
@Composable
fun maximumDockWidth(itemCount: Int): androidx.compose.ui.unit.Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L26)

### TeakFloatingTabBarDefaults.TabIconSize

```kotlin
val TabIconSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L29)

### TeakFloatingTabBarDefaults.DetachedIconSize

```kotlin
val DetachedIconSize @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L30)

### TeakFloatingTabBarDefaults.DetachedSpacing

```kotlin
val DetachedSpacing @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L31)

### TeakFloatingTabBarDefaults.DockHorizontalPadding

```kotlin
val DockHorizontalPadding
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L32)

### TeakFloatingTabBarDefaults.ContainerShape

```kotlin
val ContainerShape
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L33)

### TeakFloatingTabBarDefaults.IndicatorShape

```kotlin
val IndicatorShape
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakFloatingTabBarDefaults.kt#L34)

## TeakMorphMenu.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt)

### TeakMorphMenuState

顶栏“省略号 / 更多”这类按钮弹出二级菜单的状态。

动画由 Miuix 的玻璃形变弹层负责（`GlassTransformPopup`）：面板从按钮自身的矩形和圆角
长成菜单，按钮副本参与形变并淡出/淡入。按钮的玻璃材质保持 TeakUI 原样，
这里只记录按钮副本与几何锚点，不接管按钮外观。

```kotlin
@Stable
class TeakMorphMenuState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L49)

### TeakMorphMenuState.isOpen

宿主窗口可据此在收起动画一开始就释放输入，而不必等面板卸载。

```kotlin
val isOpen: Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L53)

### TeakMorphMenuState.openWithAnchorCopy

代码触发打开（长按用）：同一套形变，可选择不画按钮副本。

```kotlin
fun openWithAnchorCopy(showAnchorCopy: Boolean)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L59)

### TeakMorphMenuState.close

由外部控制器收起。

```kotlin
fun close()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L65)

### TeakMorphMenuAnchor

把触发按钮登记为菜单锚点。

`content` 只负责画按钮外观；点击事件由本组件注入，所以可以是玻璃圆钮、纯图标或任意自定义触发器。

```kotlin
@Composable
fun TeakMorphMenuAnchor(
    state: TeakMorphMenuState,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    onClick: (() -> Unit)? = null,

    autoOpen: Boolean = true,
    content: @Composable (onClick: () -> Unit) -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L87)

### TeakMorphPointAnchor

长按：把形变起点放在手指位置，不画按钮副本。

```kotlin
@Composable
fun TeakMorphPointAnchor(
    state: TeakMorphMenuState,
    position: androidx.compose.ui.geometry.Offset,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L144)

### TeakMorphMenuHost

玻璃形变菜单宿主，必须和 `TeakMorphMenuAnchor` 放在同一个根 Box 里（根坐标一致）。

`content` 里的行通过传入的 `dismiss(after)` 收起菜单，并在回落动画结束后执行 `after`，
保持旧实现“先收菜单再执行动作”的时序。

```kotlin
@Composable
fun TeakMorphMenuHost(
    state: TeakMorphMenuState,
    modifier: Modifier = Modifier,
    minWidth: Dp = GlassPopupDefaults.MinWidth,
    maxWidth: Dp = GlassPopupDefaults.MaxWidth,
    maxHeight: Dp = GlassPopupDefaults.MaxHeight,
    onDismiss: (() -> Unit)? = null,

    onExitFinished: () -> Unit = {},
    content: @Composable ColumnScope.(dismiss: (after: () -> Unit) -> Unit) -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenu.kt#L163)

## TeakMorphMenuRegistry.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt)

### TeakMorphMenuItem

一条玻璃形变菜单项（与具体业务无关）。

```kotlin
data class TeakMorphMenuItem(
    val text: String,
    val enabled: Boolean = true,
    val danger: Boolean = false,
    val onClick: () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L23)

### TeakMorphMenuController

全 Activity 共用的形变菜单控制器：任意页面的省略号/长按只需要自己的
`TeakMorphMenuState`（每行一个），菜单内容和宿主统一由 Activity 根部渲染。

宿主必须挂在主壳玻璃采样树之外，否则会 RenderNode 自采样递归闪退。

```kotlin
@Stable
class TeakMorphMenuController
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L40)

### TeakMorphMenuController.state

```kotlin
var state
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L41)

### TeakMorphMenuController.items

```kotlin
var items
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L43)

### TeakMorphMenuController.onDismiss

```kotlin
var onDismiss
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L45)

### TeakMorphMenuController.point

长按时的锚点（手指位置）；null 表示从按钮图标展开。

```kotlin
var point
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L49)

### TeakMorphMenuController.showAnchorCopy

```kotlin
var showAnchorCopy
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L51)

### TeakMorphMenuController.generation

每次打开加一：同一个按钮复用 state 时也要重新播入场动画。

```kotlin
var generation
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L55)

### TeakMorphMenuController.show

```kotlin
fun show(
        state: TeakMorphMenuState,
        items: List<TeakMorphMenuItem>,
        onDismiss: () -> Unit,
        showAnchorCopy: Boolean = true,
        point: Offset? = null,
    )
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L58)

### TeakMorphMenuController.hide

只触发收起；内容留到动画结束由宿主清理。

```kotlin
fun hide()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L74)

### LocalTeakMorphMenu

```kotlin
val LocalTeakMorphMenu
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L86)

### TeakMorphMenuProvider

Activity 根部只提供控制器；真正的宿主由页面骨架的 menuOverlay 槽渲染，
这样玻璃能采样到同一页面的 Backdrop，又不会被页面自己的录制层包含。

```kotlin
@Composable
fun TeakMorphMenuProvider(content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L93)

### TeakMorphMenuOverlay

Activity 根部的宿主：先以关闭态组合一帧，再张开，Miuix 才会播入场动画。

```kotlin
@Composable
fun TeakMorphMenuOverlay(controller: TeakMorphMenuController)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakMorphMenuRegistry.kt#L102)

## TeakNavigationRail.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakNavigationRail.kt)

### TeakNavigationRail

Wide-window navigation uses the same hoisted route and page backdrop as the bottom dock.

```kotlin
@Composable
fun TeakNavigationRail(
    items: List<TeakFloatingTabItem>,
    selectedKey: String,
    onItemSelected: (TeakFloatingTabItem) -> Unit,
    modifier: Modifier = Modifier,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakNavigationRail.kt#L21)

## TeakPagerTabs.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt)

### TeakTabIndicatorStyle

```kotlin
enum class TeakTabIndicatorStyle
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L52)

### TeakTabIndicatorStyle.Pill

灰色胶囊，默认样式。

```kotlin
Pill
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L54)

### TeakTabIndicatorStyle.Underline

细横线，放在文字下方，适合搜索页这种没有底板的 Tab。

```kotlin
Underline
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L57)

### TeakTabIndicatorStyle.NeutralPill

半透明中性选中框，文字仍使用主题强调色。

```kotlin
NeutralPill
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L60)

### TeakPagerTabDefaults

视频页 / 二级页的玻璃 Tab 规范；数值与首页底栏保持同一套视觉节奏。

```kotlin
object TeakPagerTabDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L64)

### TeakPagerTabDefaults.Height

```kotlin
val Height
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L65)

### TeakPagerTabDefaults.ItemWidth

```kotlin
val ItemWidth
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L66)

### TeakPagerTabDefaults.ContentPadding

```kotlin
val ContentPadding
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L67)

### TeakPagerTabDefaults.ItemHeight

```kotlin
val ItemHeight
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L68)

### TeakPagerTabDefaults.IndicatorAlpha

```kotlin
val IndicatorAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L69)

### TeakPagerTabDefaults.IndicatorStiffness

```kotlin
// 与首页底栏同一套弹簧参数（stiffness 400 / damping 30）。
    const val IndicatorStiffness
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L71)

### TeakPagerTabDefaults.IndicatorDamping

```kotlin
const val IndicatorDamping
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L72)

### TeakPagerTabDefaults.LabelFontSize

```kotlin
val LabelFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L73)

### TeakPagerTabs

与底栏同一套逻辑的 Tab：玻璃底座 + **灰色**滑动指示器 + **选中粉色字**。
玻璃底座、指示器动画和弹簧参数沿用 HyperPiliPlus 底栏体系的观感；
组件代码是 Teak 重新组合的，不是上游同名文件；来源记录见 docs/PROVENANCE.md。
必须放在采集层之外（Activity 覆盖层），否则玻璃会自引用。

```kotlin
@Composable
fun TeakPagerTabs(
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    itemWidth: androidx.compose.ui.unit.Dp = TeakPagerTabDefaults.ItemWidth,

    backdrop: Backdrop? = LocalTeakBackdrop.current,

    plain: Boolean = false,
    materialProgress: Float = 1f,
    materialAlphaProvider: (() -> Float)? = com.aritxonly.teakui.chrome.topBarMaterialAlphaProvider(),

    position: State<Float>? = null,

    transparentBackground: Boolean = false,

    indicatorStyle: TeakTabIndicatorStyle = TeakTabIndicatorStyle.Pill,

    flatBackgroundColor: Color? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPagerTabs.kt#L83)

## TeakSlidingChipRow.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakSlidingChipRow.kt)

### TeakChip

独立胶囊标签：每个标签仍是一枚分开的胶囊，`TeakSlidingChipRow` 只负责让选中底色在它们之间滑动。

```kotlin
@Immutable
data class TeakChip(val key: Any, val label: String)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakSlidingChipRow.kt#L67)

### TeakSlidingChipRow

一条会滑动的选中底色：
- 位置用一根带轻微回弹的弹簧，撞到目标会「顿」一下（距离越远阻尼越大，不会冲过头）；
- 位移速度换成水平拉伸，前缘先探出去、速度归零就收回，同时按拉伸量轻微压扁高度，
橡皮被甩出去的感觉来自形状变化，而不是把两个边缘拉断。

和分段控件（`AdaptiveScrollableTabs`）的区别只在观感：标签之间保留真实空隙、各自一枚胶囊，
粉色块从一枚滑到另一枚时会经过空隙；但动效沿用分段那套弹簧，不再「点谁谁瞬间变色」。

位置在组合期就用 `rememberTextMeasurer` 量好，而不是等 `onGloballyPositioned` 回来：
底色和胶囊都画在同一层 draw 里，首帧就得知道坐标，否则会先闪一帧没有底色的标签。

`bleed` 用来抵消外层内容边距，让这一行能一直滚到屏幕边缘再被裁切（0 表示不扩）。
`contentStartPadding` 留在滚动区域内，让首枚标签经过这段空间时仍能完整绘制。
`elasticTravel` 让指示器接触时拉伸标签，并支持在标签间拖动选择。

```kotlin
@Composable
fun TeakSlidingChipRow(
    chips: List<TeakChip>,
    selectedKey: Any?,
    onSelect: (TeakChip) -> Unit,
    modifier: Modifier = Modifier,
    bleed: Dp = 0.dp,
    height: Dp = 32.dp,
    horizontalPadding: Dp = 16.dp,
    spacing: Dp = 8.dp,
    verticalPadding: Dp = 0.dp,
    fontSize: TextUnit = 13.sp,
    elasticTravel: Boolean = false,
    contentStartPadding: Dp = 0.dp,
    chipBackgroundColor: Color? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakSlidingChipRow.kt#L86)
