# 交互、动画与加载占位

使用占位、按压、页面切换及粒子动画时，由调用方管理内容加载或交互状态。修改器附加在实际参与对应交互的节点上。

[`TeakSkeletonBlock`](#teakskeletonblock) · [`TeakLoadingIndicator`](#teakloadingindicator) · [`TeakParticleBurstLayer`](#teakparticleburstlayer) · [`TeakPageSwitchSpec`](#teakpageswitchspec)

[返回 API 索引](README.md)

## 一镜到底 · TeakOneTake

`com.aritxonly.teakui.motion`，Android API 33+。同一应用进程内，把列表卡片展开到单独的 Activity，返回时缩回原位。使用场景见 [Catalog](../catalog/src/main/kotlin/com/aritxonly/teakui/catalog/OneTakeActivity.kt)。

### 从 Compose 卡片启动

每张卡片记住一个锚点。把外边距放在 `anchor.modifier` 前面，把裁剪、背景和点击放在它后面。点击时读取窗口坐标，滚动时不写 Compose 状态。

```kotlin
val source = LocalActivity.current ?: return
val anchor = rememberTeakOneTakeAnchor()
val radius = with(LocalDensity.current) { 20.dp.toPx() }
val style = TeakOneTakeStyle(
    backgroundColor = listColor.copy(alpha = 1f).toArgb(),
    cornerRadiusPx = radius,
)
Box(Modifier.padding(16.dp).then(anchor.modifier)
    .clip(RoundedCornerShape(20.dp)).clickable {
        anchor.launch(source, Intent(source, DetailActivity::class.java), style)
    }) {
    CardContent()
}
```

原生 View 也可以直接调用 `TeakOneTake.launch(source, intent, anchorInWindow, style)`。矩形使用 `android.graphics.Rect` 和窗口像素坐标。传入列表的不透明底色，用于遮住原位卡片。可调节 `dim`、`blurRadiusPx` 或通过 `cachePage = false` 关闭临时硬件图层。可选的 `surface` 只支持同窗口、未受保护、未旋转且位于窗口内容下方的单个 SurfaceView。

### 接入详情页

使用显式 Intent、标准启动模式和全窗口布局。仅在新建时绑定。根布局使用单个无位移、无缩放的全屏 View。保持详情自身的首屏内容与数据请求，只有不可见的工作适合延迟。

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent { DetailContent() }
    val transition = if (savedInstanceState == null) TeakOneTake.attach(this) else null
    transition?.bindBack()
    transition?.afterOpen { preloadOffscreenItems() } ?: preloadOffscreenItems()
}
```

- `bindBack()` 注册支持预测返回的回调。自定义返回处理可跳过这一步，自行调用 `preview(0f..1f)`、`cancelPreview()`、`finish()`。详情页内的返回按钮可交给 `onBackPressedDispatcher`。不要在 Activity 的 `finish()` 重写里再次调用转场的 `finish()`。
- `afterOpen` 在展开完成或无法执行展开时调用一次。若用户提前退出或页面销毁，待执行的任务被丢弃。`isRunning` 可用于跳过昂贵的屏幕采样。
- 展开 360 ms，收起 560 ms，遵循系统动画时长倍率。收起只让位置越过目标，尺寸归位后按整像素平移。低内存设备关闭背景模糊及页面硬件缓存，截图限制在 150 万像素，其他设备为 450 万像素。
- 安全窗口、无效锚点、系统停用动画、`enabled = false` 或截图失败时普通启动。截图只在当前进程内保存，等待交接的缓存最多两项，四秒失效。任务恢复、窗口尺寸变化或不支持的布局使用普通返回。若页面包含敏感内容或来源列表在后台会改变，请关闭该次转场。

## TeakLoadingIndicator.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLoadingIndicator.kt)

### TeakLoadingLabelStyle

```kotlin
val TeakLoadingLabelStyle
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLoadingIndicator.kt#L32)

### TeakLoadingIndicator

Miuix 默认尺寸（20dp）的「环形 + 环绕圆点」加载动画。

页面/列表级占位统一带一行加载文案；按钮、卡片内的小图标传 `label = null` 保持紧凑。

```kotlin
@Composable
fun TeakLoadingIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 20.dp,
    label: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLoadingIndicator.kt#L40)

### TeakLoadingRow

列表里的整行加载占位：水平居中并留上下空白。

```kotlin
@Composable
fun TeakLoadingRow(
    modifier: Modifier = Modifier,
    size: Dp = 20.dp,
    verticalPadding: Dp = 36.dp,
    label: String? = "正在加载…",
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLoadingIndicator.kt#L72)

### TeakLoadingArea

首屏加载占位：图标固定在**整个窗口的中心**。

它作为列表项出现，列表的 contentPadding 会把这一项整体往下推；这里用自己实际落在窗口里的
y 坐标反推偏移量，所以不管顶栏/tab/留白有多少，图标都在屏幕正中（`extraTopInset` 已不再需要，
仅为调用方源码兼容保留）。

```kotlin
@Composable
fun TeakLoadingArea(
    modifier: Modifier = Modifier,
    size: Dp = 20.dp,
    @Suppress("UNUSED_PARAMETER") extraTopInset: Dp = 0.dp,
    label: String? = "正在加载…",
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakLoadingIndicator.kt#L94)

## TeakManualProgress.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakManualProgress.kt)

### rememberManualProgress

手动补间：不依赖 frame clock 的 `Animatable`，用 `delay` 逐帧推进。

目标值变化时从**当前值**重新起跑，因此中途反转也是连贯的。

```kotlin
@Composable
fun rememberManualProgress(
    target: Float,
    durationMs: Float = 160f,
    easing: Easing = FastOutSlowInEasing,
): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakManualProgress.kt#L19)

### rememberSpringFloat

真弹簧：用阻尼谐振子逐帧积分，有真实的过冲与回弹。
target 变化时从当前值和当前速度继续，所以中途打断也连贯。

```kotlin
@Composable
fun rememberSpringFloat(
    target: Float,
    stiffness: Float = 320f,
    damping: Float = 22f,
    mass: Float = 1f,
): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakManualProgress.kt#L53)

## TeakMotion.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakMotion.kt)

### TeakMotion

全局动效开关：关闭后所有手写补间/弹簧直接落到目标值。

```kotlin
object TeakMotion
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakMotion.kt#L4)

### TeakMotion.enabled

```kotlin
@Volatile
var enabled: Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakMotion.kt#L6)

## BlockTouches.kt

`com.aritxonly.teakui.interaction` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/interaction/BlockTouches.kt)

### blockTouches

透明但仍在屏幕上的控件会抢点击：用它把手势吃掉。

```kotlin
fun Modifier.blockTouches(blocked: Boolean): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/interaction/BlockTouches.kt#L7)

## TeakBlankTap.kt

`com.aritxonly.teakui.interaction` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/interaction/TeakBlankTap.kt)

### teakBlankTap

等控件处理完手势再判断是否为空白点击，保留点击、滑动和长按。

```kotlin
@Composable
fun Modifier.teakBlankTap(enabled: Boolean, onTap: () -> Unit): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/interaction/TeakBlankTap.kt#L19)

### teakDismissKeyboardOnBlank

```kotlin
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Modifier.teakDismissKeyboardOnBlank(): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/interaction/TeakBlankTap.kt#L41)

## TeakParticleBurst.kt

`com.aritxonly.teakui.motion` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt)

### TeakParticleBurstState

列表（懒列表 / 网格）删除一项时的粒子爆炸。

和 `TeakParticleFlow` 的区别：那边是 FlowRow 自己重排，爆炸中心天然就在组件坐标里；
这里宿主和卡片不在同一棵子树（宿主画在页面顶层，卡片在 LazyGrid 里，还会被回收），
所以拆成三步：

1. `teakParticleAnchor`：卡片每次布局都把**窗口矩形**登记到 state；
2. `TeakParticleRemovalSync`：比较「上一帧的 key 集合」，只对真正从数据里消失的 key 炸；
3. `TeakParticleBurstLayer`：宿主自己记录窗口原点，把窗口坐标换成自己的坐标后绘制。

为什么不认 `onDispose`：滚出视口的卡片也会 dispose，那样一滚动就满屏碎屑。
只有「数据里已经没有这一项」才算删除。

爆炸按**被删项自己的矩形**铺开：整行视频卡片就炸满整行，小胶囊就只炸一小簇，
视觉尺寸跟着被删的东西走，不用调用方自己算半径。颜色同样只取被删项自己的颜色
（视频卡片是封面平均色），不给颜色就跳过爆炸、只做列表重排。

```kotlin
class TeakParticleBurstState internal constructor(
    private val scope: CoroutineScope,
    private val density: Density,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L46)

### TeakParticleBurstState.recordAnchor

卡片每次被测量时登记一次；同一项只保留最后一次位置。

```kotlin
fun recordAnchor(key: Any, windowBounds: Rect, color: Color)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L70)

### TeakParticleBurstState.clearPendingRemovals

页面切换 / 整批换数据不是删除；调用方可以借此清掉还没消费的删除声明。

```kotlin
fun clearPendingRemovals()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L75)

### TeakParticleBurstState.expectRemoval

声明这些 key 是用户手动删除的；等它们真正从 keys 里消失时再炸。

```kotlin
fun expectRemoval(keys: Collection<Any>)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L80)

### TeakParticleBurstState.sync

比较 key 集合并炸掉消失的项。

`generation` 变化（切收藏夹 / 切历史分类 / 换搜索词）时只重置基线不炸：
整页换内容不是"删了一项"，否则一换分类就会炸一屏。
`expectedRemovals` 是本轮用户手动删除的 key；只有它们从列表里消失时才炸，
因此页面切换、刷新、分页补位都不会误触发粒子。

```kotlin
fun sync(generation: Any?, keys: List<Any>, expectedRemovals: Collection<Any> = emptyList())
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L92)

### TeakParticleBurstState.burstRecorded

在已登记的项目位置触发用户确认的删除效果。

```kotlin
fun burstRecorded(key: Any)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L117)

### TeakParticleBurstState.burstAtWindow

直接在一个窗口矩形上炸一簇（给没有卡片测量的场景用）。

```kotlin
fun burstAtWindow(windowBounds: Rect, color: Color)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L123)

### rememberTeakParticleBurstState

```kotlin
@Composable
fun rememberTeakParticleBurstState(): TeakParticleBurstState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L155)

### TeakParticleBurstLayer

挂在页面顶层（Box 的最后一项）的爆炸绘制层：完全透明，不吃点击。

它同时把宿主原点记进 state，卡片登记的是窗口坐标也能画在正确位置。

```kotlin
@Composable
fun TeakParticleBurstLayer(state: TeakParticleBurstState, modifier: Modifier = Modifier)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L167)

### teakParticleAnchor

给列表项挂上"删除时在这里炸"的能力。

`key` 必须和 `TeakParticleRemovalSync` 传进来的 key 一致；`color` 是被删项自己的颜色，
爆炸范围直接取这一项被测量到的矩形。

```kotlin
@Composable
fun Modifier.teakParticleAnchor(
    state: TeakParticleBurstState?,
    key: Any,
    color: Color,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L188)

### TeakParticleRemovalSync

把当前 key 列表交给 state 做差分；只有"少了某一项"才炸。

调用方把 `keys` 换成不可变列表即可（`rows.map { it.bvid }`），
相同内容不会重复触发：Compose 的 LaunchedEffect 按 equals 比较。

```kotlin
@Composable
fun TeakParticleRemovalSync(
    state: TeakParticleBurstState,
    generation: Any?,
    keys: List<Any>,

    expectedRemovals: Collection<Any> = emptyList(),
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurst.kt#L207)

## TeakParticleBurstModel.kt

`com.aritxonly.teakui.motion` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt)

### TeakParticleDefaults

粒子飘散的可调参数；改观感只动这里，不要散落到调用方。

```kotlin
object TeakParticleDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L20)

### TeakParticleDefaults.MinParticles

一簇爆炸最少 / 最多的碎屑数量。

```kotlin
const val MinParticles
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L22)

### TeakParticleDefaults.MaxParticles

```kotlin
const val MaxParticles
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L23)

### TeakParticleDefaults.AreaPerParticleDp

平均多少 dp² 面积一颗碎屑：被删项越大，炸得越满（整行卡片 ≈ 40 颗）。

```kotlin
const val AreaPerParticleDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L26)

### TeakParticleDefaults.DurationMs

一次爆炸的总时长。屏幕上的飞行靠缓动曲线减速，不需要更长的线性时间。

```kotlin
const val DurationMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L29)

### TeakParticleDefaults.BoundsMs

剩余标签滑到新位置的时长，和卡片高度收缩的 320ms 对齐。

```kotlin
const val BoundsMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L32)

### TeakParticleDefaults.MinTravelFraction

碎屑从起点往外飞的距离，按被删项最长边的比例算：整行卡片和小胶囊观感一致。

```kotlin
const val MinTravelFraction
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L35)

### TeakParticleDefaults.TravelFractionRange

```kotlin
const val TravelFractionRange
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L36)

### TeakParticleDefaults.MinSizeDp

碎屑边长范围（dp）。

```kotlin
const val MinSizeDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L39)

### TeakParticleDefaults.SizeRangeDp

```kotlin
const val SizeRangeDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L40)

### TeakParticleDefaults.SpinDegrees

碎屑自转的总角度范围（度），正负各一半。

```kotlin
const val SpinDegrees
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L43)

### TeakParticleDefaults.MaxDelay

起飞延迟占整段动画的比例，制造先后错落。

```kotlin
const val MaxDelay
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L46)

### TeakParticleDefaults.GravityDp

下坠加速度（dp/s² 量级）：只按本地时间平方叠加，不做真实物理积分。

```kotlin
const val GravityDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleBurstModel.kt#L49)

## TeakParticleFlow.kt

`com.aritxonly.teakui.motion` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleFlow.kt)

### TeakParticleFlow

可删除的标签流：某一项从 `items` 消失时，在它原来的位置炸出一簇粒子，
其余项用 `animateBounds` 滑到新位置，不会整块瞬间重排。

为什么放在 TeakUI：搜索历史、标签编辑、收藏夹多选都要「删一项、别的项别瞬移」
这个过渡，粒子只是过渡上的装饰层；实现留在业务包里，下一个页面就只能复制一份。

粒子颜色只取 `burstColor`——**被删项自己的那个颜色**（通常是它的底色）。
不要在这里混主题强调色或文字色：灰胶囊炸出红/黑碎屑会比不炸还突兀。
层次感靠同色的透明度差异，不靠换色。

@param items 当前存在的项；消失的项会触发一次爆炸。
@param itemKey 稳定标识，必须和 Compose 的 key 一样能区分每一项，
否则删中间项时槽位会被复用，表现出来是「原地换字」而不是滑动。
@param burstColor 被删项的颜色；返回透明色时跳过这一次爆炸（只做重排）。
@param itemContent 单项内容，尺寸由它自己决定。

```kotlin
@Composable
fun <T> TeakParticleFlow(
    items: List<T>,
    itemKey: (T) -> Any,
    burstColor: (T) -> Color,
    modifier: Modifier = Modifier,
    horizontalSpacing: Dp = 8.dp,
    verticalSpacing: Dp = 8.dp,
    itemContent: @Composable (T) -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/motion/TeakParticleFlow.kt#L62)

## ReactionPressVisual.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt)

### reactionPressVisual

为反应操作提供按压缩放反馈，可附加按压模糊。

```kotlin
fun Modifier.reactionPressVisual(blur: Boolean = false, press: () -> Float): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L26)

### animateReactionRelease

```kotlin
suspend fun animateReactionRelease(initial: Float, onFrame: (Float) -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L38)

### TeakReactionPressState

```kotlin
class TeakReactionPressState internal constructor(private val scope: CoroutineScope)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L47)

### TeakReactionPressState.visual

```kotlin
val visual: Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L51)

### TeakReactionPressState.click

点击本身启动回弹，覆盖极短触摸以及键盘和无障碍点击。

```kotlin
fun click()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L65)

### rememberTeakReactionPress

```kotlin
@Composable
fun rememberTeakReactionPress(interaction: InteractionSource): TeakReactionPressState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/ReactionPressVisual.kt#L72)

## TeakPageSwitch.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPageSwitch.kt)

### TeakPageSwitchDurationMs

旧版三次方减速补间的时长为 350 ms，供显式使用该补间的调用方复用。

```kotlin
const val TeakPageSwitchDurationMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPageSwitch.kt#L8)

### TeakPageSwitchEasing

```kotlin
val TeakPageSwitchEasing: Easing
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPageSwitch.kt#L11)

### TeakPageSwitchSpec

分页切换与松手吸附共用的弹簧动画，阻尼比为 0.9，刚度为 322.27。

```kotlin
fun TeakPageSwitchSpec(): AnimationSpec<Float>
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPageSwitch.kt#L17)

## TeakPressScale.kt

`com.aritxonly.teakui.navigation` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPressScale.kt)

### teakPressScale

与分区胶囊一致的轻微按压与弹簧回弹。

```kotlin
@Composable
fun Modifier.teakPressScale(interaction: InteractionSource): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPressScale.kt#L14)

```kotlin
@Composable
fun Modifier.teakPressScale(pressed: Boolean): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/navigation/TeakPressScale.kt#L20)

## TeakSkeleton.kt

`com.aritxonly.teakui.skeleton` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt)

### rememberTeakSkeletonSweep

全局共用的骨架屏：灰色块 + 一道白色高光从左往右扫。

高光在**每个灰块自己的坐标系**里扫，短条也能看到反光；灰色块的颜色只在这里定义，
各页面可以按真实布局放置骨架块，复用统一的扫光进度。同一作用域可使用一个进度驱动多个占位块。

```kotlin
@Composable
fun rememberTeakSkeletonSweep(): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L37)

### teakSkeletonBase

骨架灰块的基准色；浅色主题略深，深色主题略亮，保证块始终"看得见"。

```kotlin
@Composable
fun teakSkeletonBase(): Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L51)

### teakSkeletonHighlight

扫光高光：深色主题用更亮的灰，浅色主题才用白光。

```kotlin
@Composable
fun teakSkeletonHighlight(): Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L55)

### teakSkeleton

给任意灰块套上扫光；调用方先决定尺寸和形状。

```kotlin
@Composable
fun Modifier.teakSkeleton(
    progress: Float,
    shape: Shape = RoundedCornerShape(4.dp),
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L62)

### TeakSkeletonBlock

最常用的组合：占位灰块（默认 4dp 圆角）。

```kotlin
@Composable
fun TeakSkeletonBlock(
    progress: Float,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(4.dp),
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L82)

### TeakSkeletonVideoCard

通用视频/直播卡片骨架：封面 + 两行标题 + 底部元信息。

不画卡片底色，交给调用方决定放在网格还是列表里；封面比例默认 16:9，
竖版封面可传入其他宽高比，例如 3:4。

```kotlin
@Composable
fun TeakSkeletonVideoCard(
    progress: Float,
    modifier: Modifier = Modifier,
    coverAspectRatio: Float = 16f / 9f,
    coverShape: Shape = RoundedCornerShape(12.dp),
    titleHeight: androidx.compose.ui.unit.Dp = 13.dp,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L97)

### TeakSkeletonVideoRow

横向媒体列表行的骨架：封面、两行标题与底部元信息。

```kotlin
@Composable
fun TeakSkeletonVideoRow(
    progress: Float,
    modifier: Modifier = Modifier,
    coverWidth: androidx.compose.ui.unit.Dp = 150.dp,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/skeleton/TeakSkeleton.kt#L121)
