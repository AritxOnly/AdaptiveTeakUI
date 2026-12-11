# 页面、滚动与顶栏

列表优先用 `TeakListPage`。保留自有布局时，用 `TeakPage` 并同时将同一滚动状态交给正文和 `teakScroll`，将页面传下的 `PaddingValues` 用于滚动内容。自建主屏可使用 `TeakRootPage` 并用槽位放置顶栏、正文和浮层。

[`TeakListPage`](#teaklistpage) · [`TeakPage`](#teakpage) · [`teakScroll`](#teakscroll) · [`TeakTopBar`](#teaktopbar) · [`TeakRootPage`](#teakrootpage) · [`TeakPageScaffold`](#teakpagescaffold) · [`TrackTeakPageScroll`](#trackteakpagescroll)

[返回 API 索引](README.md)

## Components.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt)

### TeakListPage

```kotlin
@Composable
fun TeakListPage(
    title: String,
    onBack: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    overlays: @Composable () -> Unit = {},
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L18)

```kotlin
@Composable
fun TeakListPage(
    title: String,
    onBack: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    overlays: @Composable () -> Unit = {},
    topBarAction: TeakBarAction?,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L27)

```kotlin
@Composable
fun TeakListPage(
    title: String,
    segments: TeakHeaderSegments,
    overlays: @Composable () -> Unit = {},
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L37)

使用页面持有的列表状态，在切换主导航时保留阅读位置。

```kotlin
@Composable
fun TeakListPage(
    title: String,
    listState: androidx.compose.foundation.lazy.LazyListState,
    segments: TeakHeaderSegments? = null,
    topBarAction: TeakBarAction? = null,
    bottomBar: @Composable () -> Unit = {},
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L115)

固定于视口的业务背景，与列表一起参与顶栏和底栏的材质采样。

```kotlin
@Composable
fun TeakListPage(
    title: String,
    listState: androidx.compose.foundation.lazy.LazyListState,
    segments: TeakHeaderSegments? = null,
    topBarAction: TeakBarAction? = null,
    bottomBar: @Composable () -> Unit = {},
    background: @Composable () -> Unit,
    edgeToEdgeContent: Boolean = false,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L126)

## Page.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt)

### TeakPageScroll

```kotlin
sealed interface TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L11)

### TeakPageScroll.Column

```kotlin
data class Column(val state: ScrollState) : TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L12)

### TeakPageScroll.List

```kotlin
data class List(val state: LazyListState) : TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L13)

### TeakPageScroll.Grid

```kotlin
data class Grid(val state: LazyGridState) : TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L14)

### teakScroll

```kotlin
fun teakScroll(state: ScrollState): TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L17)

```kotlin
fun teakScroll(state: LazyListState): TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L18)

```kotlin
fun teakScroll(state: LazyGridState): TeakPageScroll
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L19)

### TeakPage

```kotlin
@Composable
fun TeakPage(
    title: String,
    scroll: TeakPageScroll? = null,
    onBack: (() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L22)

```kotlin
@Composable
fun TeakPage(
    title: String,
    scroll: TeakPageScroll? = null,
    onBack: (() -> Unit)? = null,
    background: @Composable () -> Unit,
    content: @Composable (PaddingValues) -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Page.kt#L31)

## TeakTopBar.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt)

### TeakTopBar

独立标题栏也使用页面脚手架的主题实现。

```kotlin
@Composable
fun TeakTopBar(title: String, modifier: Modifier = Modifier, onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {})
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L17)

```kotlin
@Composable
fun TeakTopBar(bar: TeakRootBar, pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    transition: TeakRootTransition = TeakRootTransition(), modifier: Modifier = Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L24)

### TeakActionTopBar

```kotlin
@Composable
fun TeakActionTopBar(modifier: Modifier = Modifier, actions: @Composable RowScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L37)

### TeakTopBarSurface

```kotlin
@Composable
fun TeakTopBarSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L41)

### teakPinnedTitleBarHeight

```kotlin
@Composable
fun teakPinnedTitleBarHeight(preferred: Dp = Dp.Unspecified): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L45)

### teakOverlayTitleBarInset

```kotlin
@Composable
fun teakOverlayTitleBarInset(): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L48)

### TeakPageTitle

当原生标题栏已经绘制该标题时保留占位，否则显示页面提供的标题内容。

```kotlin
@Composable
fun TeakPageTitle(title: String, subtitle: String? = null, modifier: Modifier = Modifier, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakTopBar.kt#L52)

## ListContentWidth.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/ListContentWidth.kt)

### centeredListWidth

仅限制可读宽度；需要宽屏留白可滚动时使用TeakScrollContainer。

```kotlin
fun Modifier.centeredListWidth(maxWidth: Dp? = null): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/ListContentWidth.kt#L9)

## TeakComposerBackground.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakComposerBackground.kt)

### TeakComposerBackground

两种输入栏共用背景；保持背景与内容为兄弟节点，不接管 IME 或内容布局。

```kotlin
@Composable
fun BoxScope.TeakComposerBackground()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakComposerBackground.kt#L14)

## TeakGlassBackButton.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGlassBackButton.kt)

### TeakGlassBackButton

页面级返回键：progress = 0 时只有箭头（无背景），滚出顶部后逐渐露出玻璃底。

按钮组件为 Teak 新写；玻璃背景和 recipe 直接复用 HyperPiliPlus 的玻璃材质实现。
来源记录见 docs/PROVENANCE.md。

`revealed` 为 true 时与底栏、顶栏使用同一套 recipe / 同一块 backdrop；
`light` = true 用于视频 / 评论页（背后是 SurfaceView，采不到画面），固定白色箭头。

必须由采集层之外的覆盖层绘制，否则 backdrop 会与当前页面形成 RenderNode 自引用。

```kotlin
@Composable
fun TeakGlassBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = TeakChromeDefaults.currentTopBarButtonSize,
    revealed: Boolean = true,
    light: Boolean = false,

    glyphColor: Color? = null,
    flatBackgroundAlpha: Float = 0f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGlassBackButton.kt#L41)

## TeakGrabberBar.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGrabberBar.kt)

### TeakGrabberBar

Sheet 顶部那根拖拽条。

抽出来给两种宿主复用：
- 底部 Sheet 的 `com.aritxonly.teakui.modal.sheet` 头部；
- 动态 UP 页顶部的下拉退出手势。

尺寸/透明度/按压反馈都是同一套常量，改观感只改这里。

```kotlin
@Composable
fun TeakGrabberBar(
    modifier: Modifier = Modifier,
    width: Dp = 45.dp,
    pressed: Boolean = false,
    color: Color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGrabberBar.kt#L28)

### TeakGrabberStripHeight

拖拽条所在的可点击/可拖拽区域高度。

```kotlin
val TeakGrabberStripHeight: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGrabberBar.kt#L46)

## TeakLargeTitle.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLargeTitle.kt)

### TeakLargeTitle

滚动大标题：固定在内容顶部的固定位置（返回键下方 52dp），
随 `TeakPageScrollState.collapse` 淡出并模糊。

```kotlin
@Composable
fun TeakLargeTitle(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    topSpacer: Dp = TeakChromeDefaults.LargeTitleTopSpacer,

    titleColor: Color = MiuixTheme.colorScheme.onBackground,
    subtitleColor: Color = MiuixTheme.colorScheme.onBackgroundVariant,

    drawnAsPinnedCopy: Boolean = false,
    showOnWide: Boolean = false,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLargeTitle.kt#L36)

### HasTeakTitleForeground

顶栏前景里的大标题：与 MIUIX 一致，标题属于顶栏前景而不是页面录制层，
因此只会被自己的折叠模糊处理一次，不会被顶栏的 progressive blur 二次采样。

位移、折叠进度、以及页面自己登记的一镜到底退让（`TeakLargeTitleSearchUnderlay`）
全部在绘制阶段读取：滚动 / 搜索动画期间只失效绘制层，不重组。

```kotlin
@Composable
fun HasTeakTitleForeground(): Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLargeTitle.kt#L138)

### TeakLargeTitleForeground

```kotlin
@Composable
fun TeakLargeTitleForeground(pageState: TeakPageScrollState, transition: TeakRootTransition)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLargeTitle.kt#L141)

## TeakPageBottomShade.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageBottomShade.kt)

### TeakPageBottomShade

全 App 唯一的页面底部内容渐隐（首页悬浮底栏那一份）。

高度只由系统导航条、底栏高度和收尾留白决定，所有页面共用同一套数值；
页面各自的显隐条件（竖屏、界面风格、全屏/画中画）和透明度仍由调用方决定。

@param background 渐变终点色：与页面自身底色一致，否则底部会出现一条异色带。
@param lift 底栏抬起的高度（只有首页「底栏抬高」会传非 0）。
@param alignment 分栏页面贴到右侧时传入，配合 `fillWidth` = false 收窄宽度。

```kotlin
@Composable
fun BoxScope.TeakPageBottomShade(
    modifier: Modifier = Modifier,
    alpha: () -> Float = { 1f },
    background: Color = MiuixTheme.colorScheme.background,
    lift: Dp = 0.dp,
    alignment: Alignment = Alignment.BottomCenter,
    fillWidth: Boolean = true,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageBottomShade.kt#L33)

## TeakPageChrome.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt)

### TeakPageScrollState

页面标题折叠 / 返回键玻璃显隐的进度状态。

统一描述“内容滚到哪、大标题折叠到哪、返回键露出多少”，
由页面在滚动时写入，由 scaffold / 顶栏 / 返回键读取。

```kotlin
@Stable
class TeakPageScrollState
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L24)

### TeakPageScrollState.scrollableState

```kotlin
var scrollableState
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L25)

### TeakPageScrollState.backRevealed

是否已经滚出顶部，决定返回键是否露出玻璃背景。

```kotlin
var backRevealed
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L28)

### TeakPageScrollState.collapse

大标题折叠进度：0 = 还在内容里，1 = 已经收进顶栏。

```kotlin
var collapse
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L32)

### TeakPageScrollState.titleOffsetPx

大标题相对静止位置已经上滑的距离（px）；回弹位移不计入，所以标题不会被带下去。

```kotlin
var titleOffsetPx
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L36)

### TeakPageScrollState.materialProgress

```kotlin
var materialProgress
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L39)

### TeakPageScrollState.scrollAway

手指上滑收起、下滑重新出现的进度：0 = 完全显示，1 = 已收起。

和 `materialProgress` 的区别是它看的是「这一次滑动的方向」，不是滚了多远：
只要往上滑就收起且保持收起，往下滑一点就重新露出，避免 tab 栏长期挡住内容。

```kotlin
var scrollAway
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L48)

### TeakPageScrollState.reset

```kotlin
fun reset()
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L53)

### TeakPageScrollState.update

根据滚动偏移更新状态。

`offsetPx` 是列表第一项内部已滚动的距离；`firstVisibleItemIndex > 0` 视为完全折叠。

```kotlin
fun update(
        firstVisibleItemIndex: Int,
        offsetPx: Float,
        thresholdPx: Float = DefaultThresholdPx,
        collapseRangePx: Float = DefaultCollapseRangePx,
        density: Float = 1f,
    )
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L67)

### TeakPageScrollState.Companion

```kotlin
companion object
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L95)

### TeakPageScrollState.Companion.DefaultThresholdPx

```kotlin
const val DefaultThresholdPx
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L96)

### TeakPageScrollState.Companion.DefaultCollapseRangePx

```kotlin
const val DefaultCollapseRangePx
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L97)

### TeakPageChrome

进程级默认的页面 chrome 状态。

单 Activity / App 层绘制返回键的工程可以直接用它；需要页面级隔离时，
用 `rememberTeakPageScrollState` 创建独立实例并显式传给
`TeakPageScaffold` / `TeakTopBar` / `TeakLargeTitle`。

```kotlin
object TeakPageChrome
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L108)

### TeakPageChrome.state

```kotlin
val state
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L109)

### TeakPageChrome.reset

```kotlin
fun reset()
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L111)

### rememberTeakPageScrollState

```kotlin
@Composable
fun rememberTeakPageScrollState(): TeakPageScrollState
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L115)

### TrackTeakPageScroll

LazyColumn / LazyRow 版：页面滚动时更新 `TeakPageScrollState`。

```kotlin
@Composable
fun TrackTeakPageScroll(
    state: LazyListState,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    thresholdPx: Float = TeakPageScrollState.DefaultThresholdPx,
    collapseRangePx: Float = TeakPageScrollState.DefaultCollapseRangePx,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L119)

verticalScroll 版：个人主页等普通滚动容器用。

```kotlin
@Composable
fun TrackTeakPageScroll(
    state: androidx.compose.foundation.ScrollState,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    thresholdPx: Float = TeakPageScrollState.DefaultThresholdPx,
    collapseRangePx: Float = TeakPageScrollState.DefaultCollapseRangePx,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L137)

LazyVerticalGrid 版：收藏 / 历史 / 稍后再看等卡片网格用。

```kotlin
@Composable
fun TrackTeakPageScroll(
    state: LazyGridState,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    thresholdPx: Float = TeakPageScrollState.DefaultThresholdPx,
    collapseRangePx: Float = TeakPageScrollState.DefaultCollapseRangePx,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L155)

Masonry feeds use the same actual-position observer as lists and regular grids.

```kotlin
@Composable
fun TrackTeakPageScroll(
    state: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L181)

### LocalTeakPageScrollState

```kotlin
val LocalTeakPageScrollState
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L177)

### BindTeakPageScrollState

只连接宽屏留白的滚动，不改变固定顶栏的材质或折叠进度。

```kotlin
@Composable
fun BindTeakPageScrollState(
    state: androidx.compose.foundation.gestures.ScrollableState,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageChrome.kt#L195)

## TeakPageScaffold.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt)

### isCompactPortraitTopBar

紧凑竖屏（手机）：尺寸向 Miuix 靠拢；宽屏/折叠保持现有布局。

```kotlin
@Composable
fun isCompactPortraitTopBar(): Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L34)

### TeakChromeDefaults

页面 chrome 的统一尺寸 / 动画常量。

这些值决定了“大标题在内容里的固定位置”和“小标题收进顶栏后的固定位置”，
所有使用 TeakCommonModule 的页面共享同一套视觉节奏。

```kotlin
object TeakChromeDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L46)

### TeakChromeDefaults.TopBarHeight

顶栏内容高度（不含状态栏）。

```kotlin
val TopBarHeight: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L48)

### TeakChromeDefaults.ContentHorizontalPadding

页面内容的标准水平内边距。

```kotlin
val ContentHorizontalPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L51)

### TeakChromeDefaults.ContentTopPadding

页面内容的标准顶部 / 底部内边距。

```kotlin
val ContentTopPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L54)

### TeakChromeDefaults.ContentBottomPadding

```kotlin
val ContentBottomPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L55)

### TeakChromeDefaults.LargeTitleTopSpacer

大标题上方留白：让大标题落在返回键下方。

```kotlin
val LargeTitleTopSpacer: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L58)

### TeakChromeDefaults.LargeTitleStartPadding

大标题 / 副标题相对内容区的左边距，以及两者间距。

```kotlin
val LargeTitleStartPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L61)

### TeakChromeDefaults.SubtitleStartPadding

```kotlin
val SubtitleStartPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L62)

### TeakChromeDefaults.TitleSubtitleGap

```kotlin
val TitleSubtitleGap: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L63)

### TeakChromeDefaults.LargeTitleFontSize

```kotlin
val LargeTitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L65)

### TeakChromeDefaults.SmallTitleFontSize

```kotlin
val SmallTitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L66)

### TeakChromeDefaults.SubtitleFontSize

```kotlin
val SubtitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L67)

### TeakChromeDefaults.TopBarButtonSize

顶部 overlay：返回键 / 操作按钮所在这一行的高度与内边距。

```kotlin
val TopBarButtonSize: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L70)

### TeakChromeDefaults.TopBarIconSize

```kotlin
val TopBarIconSize: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L71)

### TeakChromeDefaults.currentTopBarButtonSize

```kotlin
val currentTopBarButtonSize: Dp
        @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L72)

### TeakChromeDefaults.currentTopBarIconSize

```kotlin
val currentTopBarIconSize: Dp
        @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L74)

### TeakChromeDefaults.TopOverlayHorizontalPadding

```kotlin
val TopOverlayHorizontalPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L76)

### TeakChromeDefaults.TopOverlayVerticalPadding

```kotlin
val TopOverlayVerticalPadding: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L77)

### TeakChromeDefaults.TopOverlayHeight

```kotlin
val TopOverlayHeight: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L78)

### TeakChromeDefaults.TopOverlayItemSpacing

```kotlin
val TopOverlayItemSpacing: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L79)

### TeakChromeDefaults.CollapseFadeFraction

大标题开始折叠到完全消失时对应的滚动比例。

```kotlin
const val CollapseFadeFraction
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L82)

### TeakChromeDefaults.CollapseBlurRadius

大标题折叠时的最大模糊半径。

```kotlin
val CollapseBlurRadius: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L85)

### TeakChromeDefaults.SmallTitleThreshold

小标题在折叠进度超过该阈值后出现。

```kotlin
const val SmallTitleThreshold
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L88)

### TeakChromeDefaults.SmallTitleRevealDurationMs

小标题出现动画固定 260ms，不随手指滚动速度变化。

```kotlin
const val SmallTitleRevealDurationMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L91)

### TeakChromeDefaults.SmallTitleBlurRadius

小标题未完全出现时的最大模糊半径。

```kotlin
val SmallTitleBlurRadius: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L94)

### TeakChromeDefaults.CompactLargeTitleFontSize

紧凑竖屏（手机）按 Miuix 官方顶栏的字号；宽屏/折叠仍用上面那组。

```kotlin
val CompactLargeTitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L97)

### TeakChromeDefaults.CompactSmallTitleFontSize

```kotlin
val CompactSmallTitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L98)

### TeakChromeDefaults.CompactSubtitleFontSize

```kotlin
val CompactSubtitleFontSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L99)

### TeakChromeDefaults.SmallTitleRise

小标题出现时从下方上移的距离。

```kotlin
val SmallTitleRise: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L102)

### TeakChromeDefaults.SmallTitleLift

小标题相对顶栏视觉中心再上移的距离。

```kotlin
val SmallTitleLift: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L105)

### TeakChromeDefaults.BarBlurRadius

渐进顶栏使用 Deadliner 的顶部模糊和表面染色参数。

```kotlin
const val BarBlurRadius
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L108)

### TeakChromeDefaults.BarTintAlpha

```kotlin
const val BarTintAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L109)

### TeakChromeDefaults.BarBlurStartFraction

```kotlin
const val BarBlurStartFraction
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L110)

### TeakChromeDefaults.BarBlurEndFraction

```kotlin
const val BarBlurEndFraction
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L111)

### TeakChromeDefaults.BarBlurCurve

```kotlin
const val BarBlurCurve
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L112)

### TeakChromeDefaults.RaisedBottomBarExtra

未开启系统导航条时，底栏/视频页回复框额外抬高的距离。

```kotlin
val RaisedBottomBarExtra: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L115)

### TeakChromeDefaults.BottomShadeSpacing

页面底部内容渐隐与底栏之间的间隙。

```kotlin
val BottomShadeSpacing: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L118)

### TeakChromeDefaults.BottomShadeTail

页面底部内容渐隐在底栏之外再多压的收尾留白。

```kotlin
val BottomShadeTail: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L121)

### teakProgressiveBarBlur

顶栏渐变模糊：顶栏底部清晰 -> 顶部完全模糊，底部用页面底色染色，
因此顶栏和内容之间没有明显接缝。

```kotlin
@Composable
fun Modifier.teakProgressiveBarBlur(
    color: Color = MiuixTheme.colorScheme.background,
    tintAlpha: Float = TeakChromeDefaults.BarTintAlpha,
    blurRadius: Float = TeakChromeDefaults.BarBlurRadius,

    backdropOverride: top.yukonga.miuix.kmp.blur.LayerBackdrop? = null,
    materialProgress: androidx.compose.runtime.State<Float>? = null,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L139)

### teakClassicBarGlass

经典样式的顶栏底：用 Miuix 自带的玻璃材质整块模糊，不做渐变；
关闭高级材质时退化为平面底色，也不再画分割线。

```kotlin
@Composable
fun Modifier.teakClassicBarGlass(): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L177)

### TeakPageScaffold

通用页面外壳：主题外部注入，这里负责
1. 建立玻璃 backdrop 采样层；
2. 固定顶栏的渐变模糊与小标题；
3. 左上角玻璃返回键；
4. 独立的 overlay 层（可安全读取 backdrop 做真模糊）。

`content` 在采集层内；`overlay` 与返回键在采集层外。

```kotlin
@Composable
fun TeakPageScaffold(
    title: String?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    pageState: TeakPageScrollState = LocalTeakPageScrollState.current,
    backRevealed: Boolean? = null,
    showBackButton: Boolean = true,
    backgroundColor: Color = MaterialTheme.colorScheme.background,
    contentModifier: Modifier = Modifier,
    limitContentWidth: Boolean = true,
    showTopBar: Boolean = true,
    topBarLeading: @Composable RowScope.() -> Unit = {},
    topBarCenter: @Composable BoxScope.() -> Unit = {},
    topBarActions: @Composable RowScope.() -> Unit = {},

    topBarGlyphColor: Color? = null,
    overlay: @Composable BoxScope.() -> Unit = {},

    menuOverlay: @Composable BoxScope.() -> Unit = {},

    topOverlay: @Composable BoxScope.() -> Unit = {},

    underlayProgress: Float = 0f,
    underlayAlpha: Float = 1f,
    underlayBlurProgress: Float = 0f,

    topBarAlpha: Float = 1f,
    titleAlwaysVisible: Boolean = false,

    barBlurFraction: Float = 1f,

    topBarMaterialProgress: Float? = null,

    searchTitle: String? = null,

    searchTitleProgress: Float = 0f,
    background: @Composable () -> Unit = {},
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageScaffold.kt#L209)

## TeakPinnedLargeTitle.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPinnedLargeTitle.kt)

### TeakLargeTitleSearchUnderlay

页面内容自己只对**局部内容**做「一镜到底」时（如设置页搜索：底部搜索框要留在原地，
只有列表退让），把当前退让参数登记给页面外壳，让吸顶大标题和内容走同一份位移 / 淡出 / 模糊。

走 `TeakPageScaffold` 的 `underlayProgress` 那一套的页面不需要调用它，
外壳会直接用自己那份参数；两者同时存在时按叠加处理。

```kotlin
@Composable
fun TeakLargeTitleSearchUnderlay(
    progress: Float,
    alpha: Float = 1f,
    blur: Float = 0f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPinnedLargeTitle.kt#L70)

## TeakRootBar.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootBar.kt)

### TeakRootBar

固定顶栏与其前景插槽。

```kotlin
class TeakRootBar(
    val title: String?, val onBack: () -> Unit,
    val show: Boolean = true, val showBack: Boolean = true, val backRevealed: Boolean? = null,
    val titleAlwaysVisible: Boolean = false, val blurFraction: Float = 1f,
    val materialProgress: Float? = null, val glyphColor: Color? = null,
    val slots: TeakRootBarSlots = TeakRootBarSlots(),
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootBar.kt#L9)

### TeakRootBarSlots

```kotlin
class TeakRootBarSlots(
    val leading: @Composable RowScope.() -> Unit = {},
    val center: @Composable BoxScope.() -> Unit = {},
    val actions: @Composable RowScope.() -> Unit = {},
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootBar.kt#L17)

### TeakRootTransition

页面搜索切换的原始动画参数。

```kotlin
data class TeakRootTransition(
    val progress: Float = 0f, val alpha: Float = 1f, val blur: Float = 0f,
    val topBarAlpha: Float = 1f, val searchTitle: String? = null, val searchTitleProgress: Float = 0f,

    val contentSearchProgress: () -> Float = { 0f },
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootBar.kt#L24)

### TeakRootTransition.searchProgress

```kotlin
fun searchProgress(): Float
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootBar.kt#L30)

## TeakRootPage.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootPage.kt)

### TeakRootOverlays

```kotlin
class TeakRootOverlays(
    val content: @Composable BoxScope.() -> Unit = {},
    val menu: @Composable BoxScope.() -> Unit = {},
    val top: @Composable BoxScope.() -> Unit = {},
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootPage.kt#L22)

### TeakRootPage

保持正文录层和各浮层的绘制次序，让业务页面共享同一根页面契约。

```kotlin
@Composable
fun TeakRootPage(
    bar: TeakRootBar, transition: TeakRootTransition, overlays: TeakRootOverlays,
    pageState: TeakPageScrollState, contentModifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.background, limitContentWidth: Boolean = true,
    modifier: Modifier = Modifier, content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakRootPage.kt#L30)

## TeakScrollContainer.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakScrollContainer.kt)

### TeakScrollContainer

居中的页面滚动视口。内容保持原来的 LazyColumn/Grid/verticalScroll 和滚动状态。

宽屏左右留白是内容的兄弟节点，只转发留白里的拖动/惯性到同一状态；
不在内容祖先再次安装 scrollable，避免同一次拖动或 fling 经两层处理。

```kotlin
@Composable
fun TeakScrollContainer(
    scrollState: ScrollableState?,
    modifier: Modifier = Modifier,
    maxWidth: Dp? = null,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakScrollContainer.kt#L26)

## TeakStatusBarScrollToTop.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt)

### TeakStatusBarScrollToTop

点顶栏回顶：全站常开，不提供开关。

只铺在状态栏 + 顶栏这一条上，并且**画在顶栏按钮下面**：返回键 / 搜索框 / 分段
仍然优先拿到点击，只有点到顶栏空白处（或状态栏没被系统吃掉的那一段）才回顶。
页面没滚动（`canScrollBackward == false`）时点它也没有副作用。

```kotlin
@Composable
fun TeakStatusBarScrollToTop(
    pageState: TeakPageScrollState,
    modifier: Modifier = Modifier,
    belowStatusBar: Dp = 0.dp,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L35)

### TeakTopBarScrollToTop

```kotlin
@Composable
fun TeakTopBarScrollToTop(
    pageState: TeakPageScrollState, modifier: Modifier, belowStatusBar: Dp, requireStatusBar: Boolean,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L42)

### TeakStatusBarTapBridge

当前页面的状态栏回顶动作；由 `TeakStatusBarScrollToTop` 登记，系统回顶回调通过它复用。

用栈而不是单个 handler：页面壳（主壳 / 二级页）可能同时存在，最近组合的那一份优先；
它退出时只移除自己，主壳的动作仍然保留，不会把回顶能力一并清掉。

```kotlin
object TeakStatusBarTapBridge
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L77)

### TeakStatusBarTapBridge.register

```kotlin
fun register(action: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L80)

### TeakStatusBarTapBridge.unregister

```kotlin
fun unregister(action: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L85)

### TeakStatusBarTapBridge.request

```kotlin
fun request(): Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakStatusBarScrollToTop.kt#L89)

## TeakToolGroup.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt)

### topBarToolMaterial

```kotlin
@OptIn(ThemeImplementation::class)
@Composable
fun topBarToolMaterial(interactive: Boolean = true)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L15)

### teakOriginChromeFeedback

为 Origin 的自定义顶栏触控区叠加玻璃按压效果，由调用方负责点击。

```kotlin
@OptIn(ThemeImplementation::class)
@Composable
fun Modifier.teakOriginChromeFeedback(): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L21)

### TeakToolArrangement

```kotlin
enum class TeakToolArrangement
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L25)

### TeakToolArrangement.Joined

```kotlin
Joined
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L25)

### TeakToolArrangement.Separate

```kotlin
Separate
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L25)

### TeakToolGroup

在顶栏 actions 或 leading 插槽里组织工具，每个按钮保留各自的动作和语义。

```kotlin
@Composable
fun TeakToolGroup(arrangement: TeakToolArrangement = TeakToolArrangement.Joined,
    content: @Composable RowScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakToolGroup.kt#L31)

## TeakTopBarCompat.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopBarCompat.kt)

### teakPinnedTitleBarHeight

```kotlin
@Composable
fun teakPinnedTitleBarHeight(hyperHeight: Dp = Dp.Unspecified): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopBarCompat.kt#L10)

### TeakTopBarSurface

```kotlin
@Composable
fun TeakTopBarSurface(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopBarCompat.kt#L13)

### TeakActionTopBar

```kotlin
@Composable
fun TeakActionTopBar(modifier: Modifier = Modifier, actions: @Composable RowScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopBarCompat.kt#L17)

## TeakTopOverlay.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopOverlay.kt)

### TeakTopOverlay

页面顶部 overlay 的统一布局。

左边默认是返回键，也可以放别的引导内容；右边放操作按钮；中间可放标题/筛选。
所有内容都在 backdrop 采集层之外，玻璃按钮可以安全采样页面背景。

```kotlin
@Composable
fun TeakTopOverlay(
    revealed: Boolean,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    light: Boolean = false,

    glyphColor: Color? = null,
    leading: @Composable RowScope.() -> Unit = {},
    trailing: @Composable RowScope.() -> Unit = {},
    center: @Composable BoxScope.() -> Unit = {},
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopOverlay.kt#L40)

### TeakTopGlassButton

顶部通用玻璃圆钮：与返回键同一套 300ms 渐显。
必须放在 `TeakTopOverlay` 的 leading/trailing 里使用。

```kotlin
@Composable
fun TeakTopGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakTopOverlay.kt#L96)

## TopBarWindow.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarWindow.kt)

### LocalWideFoldTopBarOverride

分栏保留真实窗口大小供弹层定位；页面壳可显式沿用外层宽屏策略。

```kotlin
val LocalWideFoldTopBarOverride
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarWindow.kt#L8)

### isWideFoldTopBar

```kotlin
@Composable
fun isWideFoldTopBar(): Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarWindow.kt#L15)
