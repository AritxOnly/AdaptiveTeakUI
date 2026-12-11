# 主题适配 SPI 与平台实现

适配入口位于 `adapter`，主题实现使用标注为 `ThemeImplementation` 的接口。应用正常接入依赖 `:teakui`；具体平台实现和编译检查器的接口也可在本页查询。实现类继承的成员见对应接口。

[`ThemeImplementation`](#themeimplementation) · [`ThemeAdapter`](#themeadapter) · [`PageMaterialRenderer`](#pagematerialrenderer) · [`TopBarRenderer`](#topbarrenderer) · [`ProgressiveTopBarLayers`](#progressivetopbarlayers)

[返回 API 索引](README.md)

## ContourDepthMask.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ContourDepthMask.kt)

### contourDepthMask

```kotlin
@ThemeImplementation
fun contourDepthMask(path: Path, bounds: Rect, reach: Float): BitmapShader
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ContourDepthMask.kt#L20)

## ControlRenderer.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt)

### ControlRenderer

```kotlin
@ThemeImplementation
interface ControlRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L8)

### ControlRenderer.SearchDock

```kotlin
@Composable fun SearchDock(query: String, active: Boolean, hint: String, onActivate: () -> Unit,
onQueryChange: (String) -> Unit, onSearch: (String) -> Unit, compact: Boolean, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L9)

### ControlRenderer.MenuItem

```kotlin
@Composable fun MenuItem(text: String, onClick: () -> Unit, enabled: Boolean, selected: Boolean, contentColor: androidx.compose.ui.graphics.Color?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L11)

### ControlRenderer.Loading

```kotlin
@Composable fun Loading(modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L12)

### ControlRenderer.Refresh

```kotlin
@Composable fun Refresh(refreshing: Boolean, onRefresh: () -> Unit, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L13)

### ControlRenderer.OverlayHost

```kotlin
@Composable fun OverlayHost(containerColor: androidx.compose.ui.graphics.Color?, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L14)

### ControlRenderer.IconAction

```kotlin
@Composable fun IconAction(onClick: () -> Unit, enabled: Boolean, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L15)

### ControlRenderer.Button

```kotlin
@Composable fun Button(label: String, click: () -> Unit, modifier: Modifier, enabled: Boolean)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L16)

### ControlRenderer.Check

```kotlin
@Composable fun Check(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L17)

### ControlRenderer.ToggleControl

```kotlin
@Composable fun ToggleControl(checked: Boolean, change: (Boolean) -> Unit, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L18)

### ControlRenderer.Level

```kotlin
@Composable fun Level(value: Float, change: (Float) -> Unit, modifier: Modifier, range: ClosedFloatingPointRange<Float>, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L19)

### OverlayRenderer

```kotlin
@ThemeImplementation
interface OverlayRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L23)

### OverlayRenderer.Alert

```kotlin
@Composable fun Alert(visible: Boolean, title: String, message: String?, dismiss: () -> Unit,
body: (@Composable () -> Unit)?, actions: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L24)

### OverlayRenderer.AlertButton

```kotlin
@Composable fun AlertButton(button: PresetButton, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L26)

### OverlayRenderer.Sheet

```kotlin
@Composable fun Sheet(visible: Boolean, title: String, dismiss: () -> Unit, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ControlRenderer.kt#L27)

## OverlayTopBarMaterialRenderer.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/OverlayTopBarMaterialRenderer.kt)

### OverlayTopBarMaterialRenderer

```kotlin
@ThemeImplementation
interface OverlayTopBarMaterialRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/OverlayTopBarMaterialRenderer.kt#L8)

### OverlayTopBarMaterialRenderer.OverlayTopBarMaterial

```kotlin
@Composable
fun BoxScope.OverlayTopBarMaterial(
    baseColor: Color?, dark: Boolean?,
    fallback: @Composable BoxScope.() -> Unit,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/OverlayTopBarMaterialRenderer.kt#L10)

## PageMaterialRenderer.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt)

### TeakPageMaterialSource

页面已录制的绘制结果。坐标、缩放及亚像素补偿在实际绘制时读取。

```kotlin
interface TeakPageMaterialSource
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L11)

### TeakPageMaterialSource.isCoordinatesDependent

```kotlin
val isCoordinatesDependent: Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L12)

### TeakPageMaterialSource.backdropCoordinates

```kotlin
val backdropCoordinates: LayoutCoordinates?
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L13)

### TeakPageMaterialSource.offsetResidualX

```kotlin
val offsetResidualX: Float
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L14)

### TeakPageMaterialSource.offsetResidualY

```kotlin
val offsetResidualY: Float
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L15)

### TeakPageMaterialSource.draw

```kotlin
fun draw(scope: DrawScope, density: Density, coordinates: LayoutCoordinates?,
        transform: (GraphicsLayerScope.() -> Unit)?, downscaleFactor: Float)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L16)

### PageMaterialRenderer

```kotlin
@ThemeImplementation
interface PageMaterialRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L21)

### PageMaterialRenderer.ProvidePageMaterial

页面可以复用传入的录层，也可在此建立主题自己的采样源。

```kotlin
@Composable fun ProvidePageMaterial(source: TeakPageMaterialSource?, blurEnabled: Boolean, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L23)

### PageMaterialRenderer.capturePageMaterial

```kotlin
@Composable fun capturePageMaterial(modifier: Modifier): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L25)

### PageMaterialRenderer.RecordPageMaterial

正文录制时切断对自己的采样，避免循环读取正在绘制的图层。

```kotlin
@Composable fun RecordPageMaterial(content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L27)

### PageMaterialRenderer.ProvideMaterialSource

为独立搜索浮层等临时切换材质源。

```kotlin
@Composable fun ProvideMaterialSource(source: TeakPageMaterialSource?, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/PageMaterialRenderer.kt#L29)

## ProgressiveTopBarLayers.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ProgressiveTopBarLayers.kt)

### ProgressiveTopBarLayers

每个顶栏持有自己的层。先绘制背景，再让前景控件采样正文和本栏刚绘制的材质。

```kotlin
@ThemeImplementation
interface ProgressiveTopBarLayers
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ProgressiveTopBarLayers.kt#L9)

### ProgressiveTopBarLayers.targetProgress

```kotlin
fun targetProgress(scrollProgress: Float?): Float
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ProgressiveTopBarLayers.kt#L10)

### ProgressiveTopBarLayers.Background

```kotlin
@Composable fun Background(progress: State<Float>, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ProgressiveTopBarLayers.kt#L11)

### ProgressiveTopBarLayers.Foreground

```kotlin
@Composable fun Foreground(content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/ProgressiveTopBarLayers.kt#L12)

## Renderer.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt)

### ThemeImplementation

```kotlin
@RequiresOptIn(message = "AdaptiveTeakUI theme implementation contract")
annotation class ThemeImplementation
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L12)

### TeakPalette

```kotlin
@ThemeImplementation
object TeakPalette
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L15)

### TeakPalette.HyperBlue

```kotlin
val HyperBlue
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L16)

### PageRenderer

```kotlin
@ThemeImplementation
interface PageRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L20)

### PageRenderer.colors

```kotlin
val colors: com.aritxonly.teakui.TeakColors @Composable
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L21)

### PageRenderer.body

```kotlin
val body: androidx.compose.ui.text.TextStyle @Composable
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L22)

### PageRenderer.CustomPage

```kotlin
@Composable fun CustomPage(title: String, scroll: com.aritxonly.teakui.TeakPageScroll?, back: (() -> Unit)?, content: @Composable (androidx.compose.foundation.layout.PaddingValues) -> Unit,
background: @Composable () -> Unit = {})
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L23)

### PageRenderer.Page

```kotlin
@Composable fun Page(title: String, back: (() -> Unit)?, dock: @Composable () -> Unit, overlays: @Composable () -> Unit, action: com.aritxonly.teakui.TeakBarAction?, segments: com.aritxonly.teakui.TeakHeaderSegments?, listState: androidx.compose.foundation.lazy.LazyListState?, content: LazyListScope.() -> Unit,
background: @Composable () -> Unit = {}, edgeToEdgeContent: Boolean = false)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L25)

### PreferenceRenderer

```kotlin
@ThemeImplementation
interface PreferenceRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L30)

### PreferenceRenderer.Action

```kotlin
@Composable fun Action(title: String, value: String, click: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L31)

### PreferenceRenderer.Group

```kotlin
@Composable fun Group(title: String, rows: List<@Composable () -> Unit>)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L32)

### PreferenceRenderer.Switch

```kotlin
@Composable fun Switch(title: String, description: String?, checked: Boolean, change: (Boolean) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L33)

### PreferenceRenderer.Picker

```kotlin
@Composable fun Picker(title: String, labels: List<String>, index: Int, change: (Int) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L34)

### PreferenceRenderer.Row

```kotlin
@Composable fun Row(title: String, value: String, click: (() -> Unit)?, leading: (@Composable () -> Unit)? = null)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L35)

### PreferenceRenderer.Input

```kotlin
@Composable fun Input(title: String, value: String, change: (String) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L36)

### NavigationRenderer

```kotlin
@ThemeImplementation
interface NavigationRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L40)

### NavigationRenderer.useSegmentForPagerTabs

用主题 Segment 承载原有分页和频道栏。Hyper 沿用原版式的宽度和进度动画。

```kotlin
val useSegmentForPagerTabs: Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L42)

### NavigationRenderer.backIcon

```kotlin
fun backIcon(fallback: androidx.compose.ui.graphics.vector.ImageVector): androidx.compose.ui.graphics.vector.ImageVector
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L43)

### NavigationRenderer.Segment

```kotlin
@Composable fun Segment(labels: List<String>, selected: Int, select: (Int) -> Unit,
modifier: androidx.compose.ui.Modifier, material: Boolean, position: androidx.compose.runtime.State<Float>?, overflowSlots: Int?)
@Composable fun Segment(labels: List<String>, selected: Int, select: (Int) -> Unit,
modifier: androidx.compose.ui.Modifier, material: Boolean, position: androidx.compose.runtime.State<Float>?, overflowSlots: Int?,
fullWidth: Boolean)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L44)

### NavigationRenderer.AdaptiveDock

```kotlin
@Composable fun AdaptiveDock(items: List<com.aritxonly.teakui.AdaptiveDockItem>, selected: String, select: (String) -> Unit, modifier: androidx.compose.ui.Modifier, selectedColor: androidx.compose.ui.graphics.Color, action: (@Composable () -> Unit)?)
@Composable fun AdaptiveDock(items: List<com.aritxonly.teakui.AdaptiveDockItem>, selected: String, select: (String) -> Unit, modifier: androidx.compose.ui.Modifier, selectedColor: androidx.compose.ui.graphics.Color, dragSelect: (String) -> Unit, action: (@Composable () -> Unit)?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L51)

### NavigationRenderer.Rail

```kotlin
@Composable fun Rail(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L48)

### NavigationRenderer.Dock

```kotlin
@Composable fun Dock(tabs: List<TeakTab>, selected: String, select: (String) -> Unit, action: TeakAction?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L49)

### MaterialRenderer

```kotlin
@ThemeImplementation
interface MaterialRenderer : PageMaterialRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L53)

### MaterialRenderer.systemMaterialShadow

```kotlin
@Composable fun systemMaterialShadow(
    shape: androidx.compose.ui.graphics.Shape,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L54)

### MaterialRenderer.actionMenuCornerRadius

非空时，操作菜单的材质、圆角和内容边距由当前主题接管。

```kotlin
val actionMenuCornerRadius: androidx.compose.ui.unit.Dp?
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L60)

### MaterialRenderer.actionMenuSurface

```kotlin
@Composable fun actionMenuSurface(shape: androidx.compose.ui.graphics.Shape, useMaterial: Boolean): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L61)

### MaterialRenderer.glassSurface

有独立采样源的页内玻璃。空源表示宿主禁止采样，防止读回自身。

```kotlin
@Composable fun glassSurface(
    shape: androidx.compose.ui.graphics.Shape, source: TeakPageMaterialSource?,
    tint: androidx.compose.ui.graphics.Color?, neutral: Boolean, panel: Boolean,
    recipe: @Composable () -> androidx.compose.ui.Modifier,
): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L63)

### MaterialRenderer.videoOverlaySurface

视频 SurfaceView 独立合成，白色控件需要可透视的深色面板。

```kotlin
@Composable fun videoOverlaySurface(shape: androidx.compose.ui.graphics.Shape, scrim: androidx.compose.ui.graphics.Color): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L69)

### MaterialRenderer.systemMaterialSurface

```kotlin
@Composable fun systemMaterialSurface(): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L71)

```kotlin
@Composable fun systemMaterialSurface(
    shape: androidx.compose.ui.graphics.Shape,
    interactive: Boolean,
): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L74)

### MaterialRenderer.interactiveSystemMaterialSurface

```kotlin
@Composable fun interactiveSystemMaterialSurface(): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L72)

### MaterialRenderer.topBarToolMaterial

```kotlin
@Composable fun topBarToolMaterial(interactive: Boolean): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L79)

### MaterialRenderer.systemMaterialInteraction

```kotlin
@Composable fun systemMaterialInteraction(): androidx.compose.ui.Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L81)

### ThemeAdapter

```kotlin
@ThemeImplementation
interface ThemeAdapter : TopBarRenderer, com.aritxonly.teakui.TeakFormControls, MaterialRenderer, PageRenderer, PreferenceRenderer, NavigationRenderer, ControlRenderer, OverlayRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L85)

### LocalThemeAdapter

```kotlin
@ThemeImplementation
val LocalThemeAdapter
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/Renderer.kt#L88)

## TopBarRenderer.kt

`com.aritxonly.teakui.adapter` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt)

### TopBarRenderer

页面的滚动、搜索和插槽是公共契约。标题归属、系统栏留白及表面材质由主题实现。

```kotlin
@ThemeImplementation
interface TopBarRenderer : OverlayTopBarMaterialRenderer
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L14)

### TopBarRenderer.toolMaterialFollowsScroll

```kotlin
val toolMaterialFollowsScroll: Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L15)

### TopBarRenderer.progressiveTopBarLayers

```kotlin
@Composable fun progressiveTopBarLayers(): ProgressiveTopBarLayers
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L16)

### TopBarRenderer.ProvideTopBar

```kotlin
@Composable fun ProvideTopBar(title: String?, pageState: TeakPageScrollState, pinned: Boolean, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L17)

### TopBarRenderer.TopBar

```kotlin
@Composable fun TopBar(bar: TeakRootBar, pageState: TeakPageScrollState, transition: TeakRootTransition, modifier: Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L18)

### TopBarRenderer.ActionTopBar

```kotlin
@Composable fun ActionTopBar(modifier: Modifier, actions: @Composable RowScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L19)

### TopBarRenderer.TopBarSurface

```kotlin
@Composable fun TopBarSurface(modifier: Modifier, content: @Composable BoxScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L20)

### TopBarRenderer.PinnedTopBarHeight

```kotlin
@Composable fun PinnedTopBarHeight(preferred: Dp): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L21)

### TopBarRenderer.OverlayTitleInset

```kotlin
@Composable fun OverlayTitleInset(): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L22)

### TopBarRenderer.TitlePlaceholder

原生顶栏接管列表标题时，绘制占位并返回 true。

```kotlin
@Composable fun TitlePlaceholder(title: String, subtitle: String?, modifier: Modifier): Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/TopBarRenderer.kt#L24)

## ChannelSegment.kt

`com.aritxonly.teakui.adapter.segment` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/ChannelSegment.kt)

### ChannelSegmentStyle

```kotlin
@ThemeImplementation
data class ChannelSegmentStyle(
    val selectedText: Color,
    val unselectedText: Color,
    val indicator: Modifier,
    val motionEnabled: Boolean = true,
    val underline: Boolean = false,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/ChannelSegment.kt#L41)

### ChannelSegmentContent

为各主题提供一致的分段布局、拖动、分页跟随与吸附，表面和选中指示由主题绘制。

```kotlin
@Composable
@ThemeImplementation
fun ChannelSegmentContent(
    options: List<String>, selected: Int, onSelect: (Int) -> Unit,
    itemWidth: Dp, position: State<Float>?, maxDisplay: Int, style: ChannelSegmentStyle,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/ChannelSegment.kt#L52)

## SegmentPalette.kt

`com.aritxonly.teakui.adapter.segment` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt)

### SegmentSelection

同一个选中框的底色与文字成对使用，外轮廓和阴影交给各主题。

```kotlin
@Immutable
data class SegmentSelection(val indicator: Color, val label: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L10)

### SegmentSelection.Companion

```kotlin
companion object
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L11)

### SegmentSelection.Companion.PagerIndicatorAlpha

```kotlin
const val PagerIndicatorAlpha
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L12)

### SegmentSelection.Companion.channel

```kotlin
fun channel(primary: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L14)

### SegmentSelection.Companion.pager

```kotlin
fun pager(primary: Color, onBackground: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L16)

### SegmentSelection.Companion.immersive

```kotlin
fun immersive(onSurface: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L19)

### SegmentPalette

常规顶栏采用中性选中框；频道栏和二级页面可在局部指定自己的配色。

```kotlin
@Immutable
data class SegmentPalette(val resting: SegmentSelection, val tracking: SegmentSelection = resting)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L28)

### SegmentPalette.selection

```kotlin
fun selection(hasPosition: Boolean, hasOverflow: Boolean): SegmentSelection
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L29)

### LocalSegmentPalette

```kotlin
val LocalSegmentPalette
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/adapter/segment/SegmentPalette.kt#L33)

## HyperSmallTitle.kt

`com.aritxonly.teakui.chrome` · [源码](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/HyperSmallTitle.kt)

### TeakTopBar

固定顶栏：渐变模糊背景 + 居中小标题。

小标题只在 `collapse` 超过 `TeakChromeDefaults.SmallTitleThreshold` 后出现，
且始终用固定的 260ms 补间（淡入 + 去模糊 + 微量上移），不会因为手指滚动速度
而忽快忽慢。

```kotlin
@Composable
fun TeakTopBar(
    title: String,
    collapse: Float,
    modifier: Modifier = Modifier,
    barHeight: Dp = TeakChromeDefaults.TopBarHeight,
    titleThreshold: Float = TeakChromeDefaults.SmallTitleThreshold,
    revealDurationMs: Float = TeakChromeDefaults.SmallTitleRevealDurationMs,

    titleAlwaysVisible: Boolean = false,

    barBlurFraction: Float = 1f,

    topBarMaterialProgress: Float? = null,
)
```

[声明位置](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/HyperSmallTitle.kt#L24)

## WideFoldTopAppBar.kt

`com.aritxonly.teakui.chrome` · [源码](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/WideFoldTopAppBar.kt)

### WideFoldTopAppBar

App-owned fixed variant of MIUIX 0.9.4-rc01; retains the surrounding glass host.

```kotlin
@Composable
fun WideFoldTopAppBar(
    title: String,
    subtitle: String = "",
    modifier: Modifier = Modifier,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    titleColor: Color = MiuixTheme.colorScheme.onSurface,
    subtitleColor: Color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
    titleTextStyle: TextStyle = MiuixTheme.textStyles.title2,
    bottomContent: @Composable () -> Unit = {},

    overlayTitle: String? = null,
    overlayTitleProgress: Float = 0f,
)
```

[声明位置](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/WideFoldTopAppBar.kt#L22)

### AdaptiveMiuixTopAppBar

Same call shape used by the modern list, with the upstream compact behavior intact.

```kotlin
@Composable
fun AdaptiveMiuixTopAppBar(
    title: String,
    largeTitle: String = title,
    modifier: Modifier = Modifier,
    color: Color = MiuixTheme.colorScheme.surface,
    scrollBehavior: ScrollBehavior? = null,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    bottomContent: @Composable () -> Unit = {},
)
```

[声明位置](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/WideFoldTopAppBar.kt#L77)

```kotlin
@Composable
fun AdaptiveMiuixTopAppBar(
    title: String,
    largeTitle: String = title,
    modifier: Modifier = Modifier,
    color: Color = MiuixTheme.colorScheme.surface,
    scrollBehavior: ScrollBehavior? = null,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    bottomContent: @Composable () -> Unit = {},
    subtitle: String,
)
```

[声明位置](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/chrome/WideFoldTopAppBar.kt#L89)

## ColorAdapter.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorAdapter.kt)

### ColorAdapter

```kotlin
@ThemeImplementation
object ColorAdapter : ThemeAdapter, TopBarRenderer by ColorTopBars, com.aritxonly.teakui.TeakFormControls by ColorForm, MaterialRenderer by ColorMaterial, ControlRenderer by ColorControls, OverlayRenderer by ColorControls
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorAdapter.kt#L27)

## ColorChromeBackdrop.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt)

### ProvideColorChromeBackdrop

```kotlin
@Composable
fun ProvideColorChromeBackdrop(backdrop: CouiBackdrop?, content: @Composable () -> Unit)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L40)

### ColorPageRecording

```kotlin
@Composable
fun ColorPageRecording(content: @Composable () -> Unit)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L51)

### ColorPageGlow

```kotlin
@Composable
fun ColorPageGlow(modifier: Modifier = Modifier, baseColor: Color? = null, dark: Boolean? = null,
    progress: State<Float> = rememberTopBarEdgeProgress(),
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L57)

### colorChromePopupSurface

```kotlin
@Composable
fun Modifier.colorChromePopupSurface(shape: Shape): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L81)

### rememberColorChromeWithOverlay

```kotlin
@Composable
fun rememberColorChromeWithOverlay(overlay: CouiBackdrop?): CouiBackdrop?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L95)

### ColorTopBarGlow

在自定义顶栏中把凝光层与正文合成后交给前景控件采样。

```kotlin
@Composable
fun BoxScope.ColorTopBarGlow(
    baseColor: Color? = null, dark: Boolean? = null, progress: State<Float> = rememberTopBarEdgeProgress(1f),
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorChromeBackdrop.kt#L100)

## ColorFloatingShadow.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorFloatingShadow.kt)

### colorMaterialOpacity

淡出时需为外投影留出离屏绘制空间，布局与触摸边界仍按原来的尺寸。

```kotlin
@ThemeImplementation
fun Modifier.colorMaterialOpacity(opacity: Float): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorFloatingShadow.kt#L36)

## ColorMaterial.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterial.kt)

### colorSystemMaterial

```kotlin
@Composable
fun colorSystemMaterial(shape: Shape): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterial.kt#L36)

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun colorSystemMaterial(shape: Shape, interactive: Boolean): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterial.kt#L40)

### colorMaterialBase

```kotlin
@Composable
@ThemeImplementation
fun colorMaterialBase(shape: Shape): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterial.kt#L48)

## ColorMaterialLighting.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterialLighting.kt)

### colorSurfaceStroke

```kotlin
@Composable
@ThemeImplementation
fun Modifier.colorSurfaceStroke(shape: Shape, opacity: Float = 1f): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterialLighting.kt#L49)

### colorMaterialTouchLight

```kotlin
@Composable
@ThemeImplementation
fun Modifier.colorMaterialTouchLight(shape: Shape): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorMaterialLighting.kt#L130)

## CouiBlur.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt)

### LocalCouiBlurEnabled

Whether the COUI 17 material blur is used at all (wire it to a user setting).

```kotlin
val LocalCouiBlurEnabled
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L28)

### LocalPageBackdrop

The backdrop recording the current page, provided by `CouiPageScaffold` so dialogs, sheets and
menus opened from the page can blur it.

```kotlin
val LocalPageBackdrop
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L34)

### rememberPageBackdrop

Returns a backdrop recording a page over the window background, or null when the blur is off.

```kotlin
@Composable
fun rememberPageBackdrop(): LayerBackdrop?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L38)

### rememberMaterialBackdropProvider

Bridges a backdrop to coui-ui's `LocalMaterialBackdrop` (buttons, floating bars, FAB, toolbar).
The backdrop must record what is behind those elements, never the elements themselves.

```kotlin
@Composable
fun rememberMaterialBackdropProvider(backdrop: Backdrop?): MaterialBackdropProvider?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L52)

### rememberPopupMaterialBlur

Bridges a backdrop to coui-ui's `LocalPopupMaterialBlur` (dropdowns, list popups, context menus).

```kotlin
@Composable
fun rememberPopupMaterialBlur(backdrop: Backdrop?): MaterialBlurProvider?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L67)

### PanelBlur

The COUI 17 blurred panel of a dialog or bottom sheet: pass `backgroundModifier` and
`backgroundColor` to the component's `backgroundModifier` / `backgroundColor`.

```kotlin
@Immutable
class PanelBlur(val backgroundModifier: Modifier, val backgroundColor: Color)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L85)

### panelBlur

Returns the panel blur for the page behind, or null (keep the opaque surface).

@param style e.g. `MaterialBlurDefaults::dialog` or `MaterialBlurDefaults::bottomSheet`.

```kotlin
@Composable
fun panelBlur(style: (isDark: Boolean) -> MaterialBlurStyle): PanelBlur?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L93)

### rememberCombinedColorBackdrop

在正文之后叠加独立录制的顶栏，透明区域继续显示正文。

```kotlin
@Composable
fun rememberCombinedColorBackdrop(first: Backdrop?, second: Backdrop?): Backdrop?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L127)

### rememberColorOverlayBackdrop

```kotlin
@Composable
fun rememberColorOverlayBackdrop(): LayerBackdrop?
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiBlur.kt#L150)

## CouiPage.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt)

### CouiTopBarStyle

The top bar layouts a `CouiPageScaffold` can use.

```kotlin
enum class CouiTopBarStyle
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L72)

### CouiTopBarStyle.Large

A collapsing large title; with `wide = true` the pinned small bar of wide windows.

```kotlin
Large
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L74)

### CouiTopBarStyle.Small

Always the pinned small bar.

```kotlin
Small
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L77)

### CouiTopBarStyle.SettingsHome

The ColorOS Settings home bar: 116dp tall, 40sp title, 24dp / 18dp margins.

```kotlin
SettingsHome
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L80)

### CouiPageContentScope

What page content needs to lay out under the page chrome.

```kotlin
@Stable
class CouiPageContentScope(
    val contentPadding: PaddingValues,
    val scrollBehavior: ScrollBehavior,
    val backdrop: LayerBackdrop?,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L85)

### couiPageScroll

The scroll modifiers every page list uses: scroll-end haptic, COUI over-scroll, top bar nested scroll.

```kotlin
fun Modifier.couiPageScroll(scope: CouiPageContentScope): Modifier
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L92)

### isWideWindow

Whether the window is wide enough for the pinned small top bar: 840dp, or 600dp in landscape.

```kotlin
@Composable
fun isWideWindow(): Boolean
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L100)

### CouiPageScaffold

A COUI page: top bar with the COUI 17 glow, the page recorded into `LocalPageBackdrop` (so
overlays blur it), and bar / FAB / toolbar slots that get the page as their material backdrop.

```kotlin
@Composable
fun CouiPageScaffold(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    topBarStyle: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    topBarBottomContent: @Composable () -> Unit = {},
    topBarContainer: @Composable (topBar: @Composable () -> Unit) -> Unit = { topBar -> topBar() },
    topBarSearchState: TopAppBarSearchState? = null,
    snackbarHostState: SnackbarHostState? = null,
    bottomBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    floatingToolbar: @Composable () -> Unit = {},
    floatingToolbarPosition: ToolbarPosition = ToolbarPosition.BottomCenter,
    background: @Composable () -> Unit = {},
    content: @Composable (CouiPageContentScope) -> Unit,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L114)

### CouiPage

`edgeToEdgeContent` 控制页面横向内边距，`limitContentWidth` 在宽屏启用共享的居中滚动视口。

A `CouiPageScaffold` whose content is a lazy list with the page scroll behaviour and a scroll bar.

@param wide Use the pinned small bar of wide windows, e.g. `wide = isWideWindow()`.
@param overlays Dialogs and bottom sheets of the page. They live here, beside the list, so they
keep the page backdrop and are not disposed when a lazy item scrolls out of view.

```kotlin
@Composable
fun CouiPage(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    topBarStyle: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    topBarBottomContent: @Composable () -> Unit = {},
    snackbarHostState: SnackbarHostState? = null,
    bottomBar: @Composable () -> Unit = {},
    topBarContainer: @Composable (@Composable () -> Unit) -> Unit = { it() },
    listState: LazyListState = rememberLazyListState(),
    overlays: @Composable () -> Unit = {},
    background: @Composable () -> Unit = {},
    edgeToEdgeContent: Boolean = true,
    limitContentWidth: Boolean = true,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L214)

### CouiToolbarBackButton

ColorOS 标题栏的返回按钮，整颗按钮和图标共享一个可访问性名称。

```kotlin
@Composable
fun CouiToolbarBackButton(onBack: () -> Unit, tint: Color = COUITheme.colorScheme.labelPrimary)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L278)

### CouiPageTopBar

The page top bar, with the COUI 17 condensed-light glow when the page is recorded into `backdrop`.

```kotlin
@Composable
fun CouiPageTopBar(
    title: String,
    scrollBehavior: ScrollBehavior,
    backdrop: LayerBackdrop?,
    modifier: Modifier = Modifier,
    subtitle: String = "",
    onBack: (() -> Unit)? = null,
    style: CouiTopBarStyle = CouiTopBarStyle.Large,
    wide: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    searchState: TopAppBarSearchState? = null,
    bottomContent: @Composable () -> Unit = {},
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/CouiPage.kt#L286)

## SegmentCompilerPlugin.kt

`com.aritxonly.teakui.compiler` · [源码](../segment-compiler/src/main/kotlin/com/aritxonly/teakui/compiler/SegmentCompilerPlugin.kt)

### SegmentCompilerPlugin

```kotlin
@OptIn(ExperimentalCompilerApi::class)
class SegmentCompilerPlugin : CompilerPluginRegistrar()
```

[声明位置](../segment-compiler/src/main/kotlin/com/aritxonly/teakui/compiler/SegmentCompilerPlugin.kt#L33)

## HyperAdapter.kt

`com.aritxonly.teakui.hyper` · [源码](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/hyper/HyperAdapter.kt)

### HyperAdapter

```kotlin
@ThemeImplementation
object HyperAdapter : ThemeAdapter, TopBarRenderer by HyperTopBars, com.aritxonly.teakui.TeakFormControls by HyperForm, MaterialRenderer by HyperMaterial, ControlRenderer by HyperControls, OverlayRenderer by HyperControls
```

[声明位置](../theme-hyper/src/main/kotlin/com/aritxonly/teakui/hyper/HyperAdapter.kt#L28)

## OriginAdapter.kt

`com.aritxonly.teakui.origin` · [源码](../theme-origin/src/main/kotlin/com/aritxonly/teakui/origin/OriginAdapter.kt)

### OriginAdapter

```kotlin
@ThemeImplementation
object OriginAdapter : ThemeAdapter by HyperAdapter
```

[声明位置](../theme-origin/src/main/kotlin/com/aritxonly/teakui/origin/OriginAdapter.kt#L31)

## ColorAccentControls.kt

`com.aritxonly.teakui.color` · [源码](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorAccentControls.kt)

### ColorPrimaryButton

使用 COUI 原生主按钮的材质和交互。可传入主题色之外的底色，前景会在需要时调整对比度。

```kotlin
@Composable
fun ColorPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    cornerRadius: Dp,
    minHeight: Dp,
    insideMargin: PaddingValues,
    containerColor: Color?,
    contentColor: Color?,
    disabledColor: Color?,
    disabledContentColor: Color?,
    content: @Composable RowScope.(Color) -> Unit,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorAccentControls.kt#L37)

### ColorFloatingActionButton

使用 COUI 原生浮动操作按钮。`neutral` 选择中性玻璃，其他状态使用 `containerColor` 或主题 `primary`。

```kotlin
@Composable
fun ColorFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    size: Dp,
    containerColor: Color,
    contentColor: Color,
    neutral: Boolean,
    content: @Composable (Color) -> Unit,
)
```

[声明位置](../theme-color/src/main/kotlin/com/aritxonly/teakui/color/ColorAccentControls.kt#L81)
