# 搜索栏与转场

这些接口用于独立搜索入口、搜索底栏及转场。应用继续持有查询内容、搜索页导航及提交动作。

[`TeakSearchDock`](#teaksearchdock) · [`teakSearchUnderlay`](#teaksearchunderlay)

[返回 API 索引](README.md)

## TeakSearchDock.kt

`com.aritxonly.teakui` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/TeakSearchDock.kt)

### TeakSearchDock

底部搜索框。页面持有查询和展开状态，组件处理输入法、清除按钮及浮动材质。

```kotlin
@Composable
fun TeakSearchDock(
    query: String,
    active: Boolean,
    placeholder: String,
    onActivate: () -> Unit,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    activePlaceholder: String = placeholder,
    onSearch: (String) -> Unit = {},
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/TeakSearchDock.kt#L16)

## TeakSearchTransition.kt

`com.aritxonly.teakui.search` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt)

### SineEaseInOut

官方用的 SineEaseInOut：0.5 - 0.5·cos(πx)。

```kotlin
val SineEaseInOut: Easing
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L22)

### TeakSearchTransitionDefaults

搜索展开动效参数。

数值全部取自 MIUI「文件管理 9.3.0.8」反编译结果
`com.android.fileexplorer.fragment.SearchTransitionAnimator`：

- 页面内容整体上移 106dp（`dp106ToPx`），弹簧 `FolmeEase.spring(0.97f, 0.4f)`；
- 底层顶栏 / 吸顶栏缩到 0.9 并淡出，同时叠 0 → 50 的高斯模糊（时长 150ms，线性）；
- 搜索栏、容器与遮罩：线性 100ms 淡入，容器与搜索栏各延迟 50ms；
- 退出时整套反向播放。

这里把「弹簧阻尼比 0.97 / 响应 0.4s」换算成 Compose 的
`spring(dampingRatio, stiffness)`：stiffness ≈ (2π / 0.4)² ≈ 247。

```kotlin
object TeakSearchTransitionDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L38)

### TeakSearchTransitionDefaults.ContentLift

搜索页展开时底层内容上移的距离。

```kotlin
val ContentLift
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L40)

### TeakSearchTransitionDefaults.UnderlayBlurPx

底层内容的最大模糊半径（px，和原实现的 RenderEffect 一致）。

```kotlin
const val UnderlayBlurPx
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L43)

### TeakSearchTransitionDefaults.UnderlayScale

底层正文的缩放比例。官方 SearchTransitionAnimator 对正文只做 TRANSLATION_Y，
缩到 0.9 的是顶栏和吸顶栏；正文这里保持 1f 才和官方一致。
想要"内容后退"的观感可以改回 0.92，只影响这一个值。

```kotlin
const val UnderlayScale
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L50)

### TeakSearchTransitionDefaults.UnderlayBlurMs

底层模糊的独立时长：官方用 150ms 线性 ValueAnimator，不跟弹簧。

```kotlin
const val UnderlayBlurMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L53)

### TeakSearchTransitionDefaults.LargeTitleShrink

大标题在一镜到底里的最大收缩比例（1 → 1 - 该值）。

大标题不是内容的一部分：内容整体上移时标题留在原位向自己的中心收缩，
和顶栏图标的"向内缩"是同一套语汇，不会被看成标题被内容顶走。

```kotlin
const val LargeTitleShrink
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L61)

### TeakSearchTransitionDefaults.SpringDampingRatio

原实现的 `FolmeEase.spring(0.97f, 0.4f)`。

```kotlin
const val SpringDampingRatio
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L64)

### TeakSearchTransitionDefaults.SpringStiffness

由 response = 0.4s 换算的刚度。

```kotlin
const val SpringStiffness
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L67)

### TeakSearchTransitionDefaults.UnderlayAlphaTo

底层内容在展开过程中的最终透明度：0 = 卡片完全渐隐退出。

```kotlin
const val UnderlayAlphaTo
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L70)

### TeakSearchTransitionDefaults.ChromeFadeMs

搜索栏 / 遮罩淡入淡出时长。

```kotlin
const val ChromeFadeMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L73)

### TeakSearchTransitionDefaults.ChromeFadeDelayMs

搜索栏与容器相对遮罩的延迟。

```kotlin
const val ChromeFadeDelayMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L76)

### TeakSearchTransitionDefaults.UnderlayAlphaMs

底层顶栏淡出的时长。

```kotlin
const val UnderlayAlphaMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L79)

### TeakSearchTransitionDefaults.WindowFadeMs

官方 SearchDetailActivity 的 window 进入：Fade 300ms + startDelay 60ms + SineEaseInOut。

```kotlin
const val WindowFadeMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L82)

### TeakSearchTransitionDefaults.WindowFadeDelayMs

```kotlin
const val WindowFadeDelayMs
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L83)

### TeakSearchTransitionDefaults.WindowSpringDampingRatio

官方返回时的 window 过渡：Fade 300ms + spring(damping 0.99, response 0.67)。

```kotlin
const val WindowSpringDampingRatio
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L86)

### TeakSearchTransitionDefaults.WindowSpringStiffness

```kotlin
const val WindowSpringStiffness
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L87)

### TeakSearchTransitionDefaults.TabBarSpringStiffness

底栏（miuix Navigator 那套）用的弹簧：spring(0.97f, 0.3f)。

```kotlin
const val TabBarSpringStiffness
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L90)

### TeakSearchTransitionDefaults.spec

搜索页进出使用的弹簧。

```kotlin
fun spec(): SpringSpec<Float>
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L93)

### TeakSearchTransitionDefaults.contentFadeSpec

```kotlin
fun contentFadeSpec(entering: Boolean)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L98)

### TeakSearchTransitionDefaults.windowInSpec

整页淡入淡出（原来由 Activity window 过渡完成，现在是同一 Activity 内的一层）。

```kotlin
fun windowInSpec()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L105)

### TeakSearchTransitionDefaults.windowOutSpec

```kotlin
fun windowOutSpec()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L111)

### TeakSearchTransitionDefaults.tabBarSpec

底栏独立下坠：阻尼比同样是 0.97，但 response 是 0.3，比搜索页快一档。

```kotlin
fun tabBarSpec(): SpringSpec<Float>
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L117)

### teakSearchForeground

搜索前景从下方弹入，退出时沿同一路径回落。

```kotlin
fun Modifier.teakSearchForeground(reveal: () -> Float, alpha: () -> Float): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L124)

### teakSearchUnderlay

搜索展开时套在「底层页面」上的退让效果：上移 + 轻微缩小 + 渐进模糊 + 渐隐。

`progress` 只驱动**几何**（位移 / 缩放 / 模糊），来自弹簧；
`alpha` 是独立的线性透明度（原实现里 alpha 用 `linear(150ms)`，
和弹簧是两条并行的时间线）。传 1f 表示不参与淡出。

```kotlin
@Composable
fun Modifier.teakSearchUnderlay(
    progress: Float,
    alpha: Float = 1f,
    blurProgress: Float = progress,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L137)

只有跨过起止阈值才增删图层；两条动画时间线在各自的图层中读取。

```kotlin
@Composable
fun Modifier.teakSearchUnderlay(
    progress: () -> Float,
    alpha: () -> Float,
    blurProgress: () -> Float = progress,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/search/TeakSearchTransition.kt#L168)
