# 玻璃材质、绘制与内容容器

`Modifier.systemMaterial()` 配置随主题选择的材质；需要按压和拖动表面反馈时用 `interactive = true`。在页面录层外绘制需要采样正文的控件。`TeakContainer` 绘制主题底色及 G2 轮廓，自定义 Card 可用相同的 `teakContainerShape()`。

`TeakOverlayTopBarMaterial`（在 `BoxScope` 中调用）和 `ProgressiveTopBarMaterial` 都可接收 `scrollProgress`。Hyper 按 `0f..1f` 渐显玻璃，Color、Origin 保持常驻材质。留空时，渐进宿主读取页面提供的进度，浮层宿主可通过 `fallback` 提供 Hyper 自绘背景。`includeStatusBar` 控制渐进材质是否计算状态栏高度。

[`systemMaterial`](#systemmaterial) · [`TeakOverlayTopBarMaterial`](#teakoverlaytopbarmaterial) · [`ProgressiveTopBarMaterial`](#progressivetopbarmaterial) · [`TeakContainer`](#teakcontainer) · [`teakContainerShape`](#teakcontainershape) · [`TeakGlassSurface`](#teakglasssurface)

[返回 API 索引](README.md)

## GlassBoundaryDefinition.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassBoundaryDefinition.kt)

### teakGlassEdgeHighlight

给已有内容绘制独立的玻璃描边高光。默认使用当前材质的高光色和描边宽度，可用 `color` 和 `widthScale` 调整。

```kotlin
@Composable
fun Modifier.teakGlassEdgeHighlight(
    shape: Shape,
    color: Color = Color.Unspecified,
    widthScale: Float = 1f,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassBoundaryDefinition.kt#L29)

## ShapedSystemMaterial.kt

`com.aritxonly.teakui` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/ShapedSystemMaterial.kt)

### systemMaterial

让当前主题按这个轮廓取样、裁切和绘制材质，点击由调用方处理。

```kotlin
@OptIn(ThemeImplementation::class)
@Composable
fun Shape.systemMaterial(interactive: Boolean = false): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/ShapedSystemMaterial.kt#L15)

## SystemMaterial.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt)

### systemMaterial

```kotlin
fun Modifier.systemMaterial(): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L19)

COUI 可启用按压形变与跟手光斑，点击动作由控件负责。

```kotlin
fun Modifier.systemMaterial(interactive: Boolean): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L26)

### teakVideoOverlaySurface

放在视频上方的控件面板。视频与 Compose 分层时无需录制视频帧。

```kotlin
@Composable
fun Modifier.teakVideoOverlaySurface(shape: Shape): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L23)

### requestsSystemMaterial

```kotlin
@ThemeImplementation
fun Modifier.requestsSystemMaterial(): Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L36)

### requestsInteractiveSystemMaterial

```kotlin
@ThemeImplementation
fun Modifier.requestsInteractiveSystemMaterial(): Boolean
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L39)

### systemMaterialShadow

供自绘组件把材质外阴影放在裁剪层之外，透明度只影响投影。

```kotlin
@ThemeImplementation
@Composable
fun Modifier.systemMaterialShadow(
    shape: Shape,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L44)

### consumeSystemMaterial

```kotlin
@ThemeImplementation
fun Modifier.consumeSystemMaterial(motionEnabled: Boolean = true): Modifier
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/SystemMaterial.kt#L51)

## TeakContainer.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakContainer.kt)

### LocalTeakCornerRadius

未指定时，各类卡片继续使用自己的默认半径。

```kotlin
val LocalTeakCornerRadius
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakContainer.kt#L22)

### teakContainerRadius

内容容器和转场动画共用相同的半径。

```kotlin
@Composable
fun teakContainerRadius(defaultRadius: Dp = 22.dp): Dp
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakContainer.kt#L26)

### teakContainerShape

供已持有阴影、边框或点击手势的卡片共享同一 G2 轮廓。

```kotlin
@Composable
fun teakContainerShape(
    defaultRadius: Dp = 22.dp,
    roundTop: Boolean = true,
    roundBottom: Boolean = true,
): Shape
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakContainer.kt#L33)

### TeakContainer

裁剪正文并绘制同一轮廓的底色；间距在轮廓内部。

```kotlin
@Composable
fun TeakContainer(
    modifier: Modifier = Modifier,
    color: Color = TeakUI.colors.surface,
    shape: Shape = teakContainerShape(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    contentAlignment: Alignment = Alignment.TopStart,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakContainer.kt#L48)

## TeakOverlayTopBarMaterial.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakOverlayTopBarMaterial.kt)

### topBarMaterialProgress

三个主题的顶栏背景都按页面进度渐显。未传入参数时沿用页面提供的进度，页面也没有提供时背景从透明开始。

```kotlin
fun ThemeMode.topBarMaterialProgress(scrollProgress: Float?): Float?
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakOverlayTopBarMaterial.kt#L17)

### TeakOverlayTopBarMaterial

传入滚动进度使顶栏背景渐显。Hyper 的前景玻璃随进度变化，Color 和 Origin 的前景玻璃常驻。

```kotlin
@Composable
fun BoxScope.TeakOverlayTopBarMaterial(
    baseColor: Color? = null,
    dark: Boolean? = null,
    fallback: (@Composable BoxScope.() -> Unit)? = null,
    scrollProgress: Float? = null,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakOverlayTopBarMaterial.kt#L24)

## MiuixPageMaterialSource.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/MiuixPageMaterialSource.kt)

### rememberMiuixMaterialSource

已从 MIUIX 录制的页面直接交回原图层，保留原生区域裁剪和采样行为。

```kotlin
@ThemeImplementation
@Composable
fun rememberMiuixMaterialSource(source: TeakPageMaterialSource?): Backdrop?
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/MiuixPageMaterialSource.kt#L31)

## TeakContinuousCornerShape.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakContinuousCornerShape.kt)

### TeakContinuousCornerShape

连续曲率圆角（squircle），与 HyperOS / Miuix 的轮廓一致，
而不是普通圆弧圆角。

```kotlin
class TeakContinuousCornerShape(private val radius: Dp, private val bottomRadius: Dp) : Shape
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakContinuousCornerShape.kt#L16)

### TeakContinuousCornerShape.TeakContinuousCornerShape

```kotlin
constructor(radius: Dp) : this(radius, radius)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakContinuousCornerShape.kt#L17)

## TeakGlass.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGlass.kt)

### TeakGlass

页内玻璃控件（返回键 / 搜索条 / 消息键通用）。

Hyper 在页内直接绘制渐变、描边与投影，避免控件读取包含自身的录制层。
Color 跟随当前采样源使用 COUI 材质与阴影，可点击时启用其按压形变。

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun TeakGlass(
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    onClick: (() -> Unit)? = null,
    elevation: Dp = 6.dp,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGlass.kt#L44)

### teakGlassGlyphColor

玻璃控件里的图标色：浅色近黑、深色近白，与底栏图标同源。

```kotlin
@Composable
fun teakGlassGlyphColor(): Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakGlass.kt#L114)

## TeakPageLayers.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt)

### TeakRootLayerPage

保留页面原有的布局、手势和转场，各主题为浮层注册本页的采样源。

```kotlin
@Composable
fun TeakRootLayerPage(modifier: Modifier = Modifier, backdrop: Backdrop?, content: @Composable BoxScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L19)

### teakPageCapture

主题可以增加自己的录层；后续图层复用正文的显示列表。

```kotlin
@Composable
fun Modifier.teakPageCapture(): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L28)

### TeakPageSourceBox

```kotlin
@Composable
fun TeakPageSourceBox(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L31)

### TeakPageRecording

```kotlin
@Composable
fun TeakPageRecording(content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L36)

### ColorPageGlow

```kotlin
@Composable
fun ColorPageGlow(modifier: Modifier = Modifier, baseColor: Color? = null, dark: Boolean? = null)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L39)

### TeakPageMaterialFrom

搜索等独立浮层已录制自己的内容；位于它外侧的工具条可直接复用其显示列表。

```kotlin
@Composable
fun TeakPageMaterialFrom(source: Backdrop?, content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L44)

### TeakColorTopBarGlow

在自定义顶栏中把凝光层与正文合成后交给前景控件采样。

```kotlin
@Composable
fun BoxScope.TeakColorTopBarGlow(
    baseColor: Color? = null, dark: Boolean? = null, content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakPageLayers.kt#L54)

## TeakProgressiveBarBlur.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakProgressiveBarBlur.kt)

### progressiveTopBarBackdrop

```kotlin
fun Modifier.progressiveTopBarBackdrop(backdrop: Backdrop): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakProgressiveBarBlur.kt#L17)

### progressiveTopBarEdgeLayer

模糊半径归零时采样层依然在绘制。让末端的采样像素逐渐交还给底下的正文。

```kotlin
fun Modifier.progressiveTopBarEdgeLayer(progress: State<Float>): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakProgressiveBarBlur.kt#L25)

## TeakProgressiveTopBar.kt

`com.aritxonly.teakui.chrome` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakProgressiveTopBar.kt)

### ProgressiveTopBarMaterial

按主题选择渐进材质。背景与前景分开测量，两个主题共用正文避让和边缘留白。

实现要点：内容只组合、测量一次；顶部渐显由 `State` 在 draw 阶段读取。
这样滚动渐显期间不会重新 subcompose，也不会重新测量顶栏（对齐 MIUIX GlassTopAppBar 的结构）。

```kotlin
@OptIn(ThemeImplementation::class)
@Composable
fun ProgressiveTopBarMaterial(
    enabled: Boolean = true,
    modifier: Modifier = Modifier,

    includeStatusBar: Boolean = true,

    onMaterialHeightPx: ((Int) -> Unit)? = null,

    materialContentHeightLimit: Dp? = null,
    scrollProgress: Float? = null,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/chrome/TeakProgressiveTopBar.kt#L72)

## TopBarMaterial.kt

`com.aritxonly.teakui.chrome` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt)

### LocalTeakTopOverlayRevealed

```kotlin
val LocalTeakTopOverlayRevealed
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L10)

### LocalProgressiveTopBarMaterialHosted

```kotlin
val LocalProgressiveTopBarMaterialHosted
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L11)

### LocalTopBarScrollProgress

```kotlin
val LocalTopBarScrollProgress
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L12)

### LocalTopBarButtonMaterialProgress

顶栏按钮的材质进度。

这里故意暴露 `State<Float>` 而不是 Float：滚动渐显只应在 draw 阶段读取，
不能因为进度变化让整个顶栏重新组合、重新测量。按钮/阴影请用
`graphicsLayer { alpha = state.value }` 这类绘制期读法。

```kotlin
val LocalTopBarButtonMaterialProgress
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L21)

### rememberTopBarEdgeProgress

```kotlin
@Composable
fun rememberTopBarEdgeProgress(target: Float? = LocalTopBarScrollProgress.current): State<Float>
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L26)

### topBarToolMaterialProgress

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun topBarToolMaterialProgress(scrollProgress: Float): Float
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L32)

### topBarToolScrollState

只有工具材质本身需要随滚动变化时，才订阅宿主进度。

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun topBarToolScrollState(): State<Float>?
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L38)

### topBarMaterialAlphaProvider

顶栏按钮/阴影的 draw 期 alpha 提供器。

不在顶栏材质宿主内时返回 null，调用方继续使用静态 `materialAlpha`；
在宿主内时返回读取 `LocalTopBarButtonMaterialProgress` 的 lambda，
让进度只在绘制阶段生效。

```kotlin
@Composable
fun topBarMaterialAlphaProvider(): (() -> Float)?
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/chrome/TopBarMaterial.kt#L50)

## ColorGlassSurface.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/ColorGlassSurface.kt)

### teakMediaControlMaterial

为媒体控件提供主题材质，并用调用方指定的遮罩色维持前景对比度。

```kotlin
@Composable
fun Modifier.teakMediaControlMaterial(shape: Shape, scrim: Color): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/ColorGlassSurface.kt#L45)

## GlassMaterialModifier.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialModifier.kt)

### teakGlassMaterial

```kotlin
@Composable
fun Modifier.teakGlassMaterial(
    advancedMaterial: TeakMaterialSpec,
    backdrop: Backdrop?,
    shape: Shape,
    tint: Color,
    tintStyle: GlassTintStyle = GlassTintStyle.Neutral,
    isDark: Boolean,
    recipe: GlassMaterialRecipe,
    interaction: GlassMaterialInteraction = GlassMaterialInteraction(),
    blurRadiusOverride: Float? = null,
    tintAlphaOverride: Float? = null,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialModifier.kt#L25)

## GlassMaterialSpec.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt)

### GlassBlurSpec

```kotlin
@Immutable
data class GlassBlurSpec(
    val radiusMultiplier: Float = 1f,

    val maxRadius: Float = 150f,
    val noiseMultiplier: Float = 1f,
    val tintAlphaMultiplier: Float = 1f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L10)

### GlassRefractionSpec

```kotlin
@Immutable
data class GlassRefractionSpec(
    val enabled: Boolean = true,
    val height: Dp = 18.dp,
    val amount: Dp = 18.dp,
    val depthEffect: Float = 0.60f,
    val chromaticAberration: Dp = 1.dp,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L19)

### GlassEdgeOpticsSpec

```kotlin
@Immutable
data class GlassEdgeOpticsSpec(
    val rimWidth: Dp = 0.6.dp,
    val highlightAlpha: Float = 0.95f,
    val highlightGray: Float = 1f,
    val darkHighlightMultiplier: Float = 0.20f,
    val fallbackWidth: Dp = 0.5.dp,
    val fallbackLightAlpha: Float = 0.46f,
    val fallbackDarkAlpha: Float = 0.08f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L28)

### GlassGeometrySpec

```kotlin
@Immutable
data class GlassGeometrySpec(

    val cornerRadius: Dp? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L39)

### GlassLayeringSpec

```kotlin
@Immutable
data class GlassLayeringSpec(
    val postRefractionBlurEnabled: Boolean = true,
    val postRefractionBlurRadius: Dp = 0.5.dp,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L45)

### GlassMaterialRecipe

```kotlin
@Immutable
data class GlassMaterialRecipe(
    val surfaceRole: GlassSurfaceRole = GlassSurfaceRole.Control,
    val blur: GlassBlurSpec = GlassBlurSpec(),
    val refraction: GlassRefractionSpec = GlassRefractionSpec(),
    val edgeOptics: GlassEdgeOpticsSpec = GlassEdgeOpticsSpec(),
    val geometry: GlassGeometrySpec = GlassGeometrySpec(),
    val layering: GlassLayeringSpec = GlassLayeringSpec(),
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L51)

### GlassMaterialInteraction

```kotlin
@Immutable
data class GlassMaterialInteraction(
    val neutralTintProgress: Float = 0f,
    val refractionScale: Float = 1f,
    val highlightScale: Float = 1f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L61)

### GlassTintStyle

Controls how the tint is composited over the sampled glass backdrop.

```kotlin
enum class GlassTintStyle
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L68)

### GlassTintStyle.Neutral

A single neutral wash for navigation capsules and top-bar actions.

```kotlin
Neutral
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L70)

### GlassTintStyle.Chromatic

Preserves chroma with colorization and a restrained screen lift for tinted controls.

```kotlin
Chromatic
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L73)

### GlassTintStyle.SeedChromatic

Keeps a supplied seed's RGB visible while retaining transparent glass optics.

```kotlin
SeedChromatic
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L76)

### TeakGlassRecipes

```kotlin
object TeakGlassRecipes
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L79)

### TeakGlassRecipes.FloatingNavigation

```kotlin
val FloatingNavigation
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L80)

### TeakGlassRecipes.BottomSheet

A wider, denser lens so transient sheets read as frosted glass above their page.

```kotlin
val BottomSheet
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L92)

### TeakGlassRecipes.Dialog

A compact frosted lens for dialogs, with less distortion than a bottom sheet.

```kotlin
val Dialog
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L106)

### TeakGlassRecipes.floatingNavigation

```kotlin
fun floatingNavigation(
        fineTuning: TeakMaterialFineTuning,
    ): GlassMaterialRecipe
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L119)

### TeakGlassRecipes.bottomSheet

```kotlin
fun bottomSheet(
        fineTuning: TeakMaterialFineTuning,
    ): GlassMaterialRecipe
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L153)

### TeakGlassRecipes.dialog

```kotlin
fun dialog(
        fineTuning: TeakMaterialFineTuning,
    ): GlassMaterialRecipe
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L186)

### TeakGlassRecipes.immersiveDialogAdvancedHighlight

Uses pure Miuix advanced material for the dialog body plus a restrained gradient border.

```kotlin
fun immersiveDialogAdvancedHighlight(
        fineTuning: TeakMaterialFineTuning,
    ): GlassMaterialRecipe
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L220)

### softGlassTintColor

```kotlin
fun TeakMaterialFineTuning.softGlassTintColor(isDark: Boolean): Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassMaterialSpec.kt#L236)

## GlassShadowPreset.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt)

### GlassShadowPreset

Stable local preference keys; shader/material parameters are independent of these experiments.

```kotlin
enum class GlassShadowPreset(val key: String)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L4)

### GlassShadowPreset.BalancedDiffuse

```kotlin
BalancedDiffuse("balanced_diffuse")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L5)

### GlassShadowPreset.Clean

```kotlin
Clean("clean")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L6)

### GlassShadowPreset.Original

```kotlin
Original("original")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L7)

### GlassShadowPreset.Diffuse

```kotlin
Diffuse("diffuse")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L8)

### GlassShadowPreset.Compact

```kotlin
Compact("compact")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L9)

### GlassShadowPreset.Crisp

```kotlin
Crisp("crisp")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L10)

### GlassShadowPreset.Airy

```kotlin
Airy("airy")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L11)

### GlassShadowPreset.CloseFloat

```kotlin
CloseFloat("close_float")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L12)

### GlassShadowPreset.Elevated

```kotlin
Elevated("elevated")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L13)

### GlassShadowPreset.SoftContact

```kotlin
SoftContact("soft_contact")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L14)

### GlassShadowPreset.Minimal

```kotlin
Minimal("minimal")
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L15)

### GlassShadowPreset.Companion

```kotlin
companion object
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L17)

### GlassShadowPreset.Companion.Default

```kotlin
val Default
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L18)

### GlassShadowPreset.Companion.fromKey

```kotlin
fun fromKey(key: String?): GlassShadowPreset
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/GlassShadowPreset.kt#L19)

## HyperSegmentCapsule.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/HyperSegmentCapsule.kt)

### TeakLensCapsule

折射着色器用同一轮廓计算边界距离，避免短胶囊端部露出圆弧接缝。

```kotlin
val TeakLensCapsule: Shape
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/HyperSegmentCapsule.kt#L11)

## OfficialMiuixGlassMaterial.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt)

### GlassSurfaceRole

Application roles mapped to the unmodified material primitives from MIUIX PR #423.

```kotlin
enum class GlassSurfaceRole
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L18)

### GlassSurfaceRole.Control

```kotlin
Control
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L18)

### GlassSurfaceRole.FloatingBar

```kotlin
FloatingBar
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L18)

### GlassSurfaceRole.Panel

```kotlin
Panel
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L18)

### GlassSurfaceRole.TopBar

```kotlin
TopBar
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L18)

### officialMiuixGlassMaterial

No custom shader/blur/edge parameters are fed into the official presets.

```kotlin
fun Modifier.officialMiuixGlassMaterial(
    backdrop: Backdrop,
    shape: Shape,
    isDark: Boolean,
    role: GlassSurfaceRole,
    tint: Color = Color.Unspecified,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OfficialMiuixGlassMaterial.kt#L21)

## OriginGlassStyle.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt)

### originGlassWhiteOverlay

叠在 Origin 玻璃底片上，位于控件内容与材质高光下方。

```kotlin
@ThemeImplementation
fun originGlassWhiteOverlay(isLight: Boolean): Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt#L16)

### originGlassOpacity

为 Origin 底栏、工具和面板统一校准玻璃底色的不透明度。

```kotlin
@ThemeImplementation
fun originGlassOpacity(alpha: Float): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt#L21)

### originGlassBlur

统一 Origin 材质的模糊强度比例，各组件保留自己的半径设置。

```kotlin
@ThemeImplementation
fun originGlassBlur(radius: Dp): Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt#L24)

### originGlassShadowStyle

```kotlin
@ThemeImplementation
fun originGlassShadowStyle(isLight: Boolean): Shadow
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt#L27)

### originGlassShadow

```kotlin
@ThemeImplementation
fun Modifier.originGlassShadow(
    shape: Shape,
    isLight: Boolean,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/OriginGlassStyle.kt#L34)

## TeakFlashIndication.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakFlashIndication.kt)

### teakFlashIndication

程序触发的「闪一下灰」。

视觉完全复用设置页 Preference 被按下时的 MiuixIndication（同一份灰底与同一组弹簧），
只是按压由代码合成：跳转定位、发送成功等没有手指按下的场景也能看到和手动点击一致的反馈，
不再另写一套快速淡入淡出的高亮动画。

`flashKey` 为 null 表示不高亮；同一个目标重复触发时传入不同的值即可重新闪一次。

```kotlin
@Composable
fun Modifier.teakFlashIndication(
    flashKey: Any?,
    shape: Shape = RectangleShape,
    holdMillis: Long = 160L,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakFlashIndication.kt#L28)

## TeakGlassButton.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassButton.kt)

### TeakGlassButton

MIUIX 0.9.4-rc01 Button owns layout, accessibility and activation. The existing
Deadliner glass stack owns the surface, shadow and capability fallbacks.
Shares the page backdrop; never records itself or allocates another recorder.

```kotlin
@Composable
fun TeakGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    prominent: Boolean = false,
    capsule: Boolean = false,
    cornerRadius: Dp = 20.dp,
    minHeight: Dp = 48.dp,
    insideMargin: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
    colors: ButtonColors? = null,
    textStyle: TextStyle = MiuixTheme.textStyles.button,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    content: @Composable RowScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassButton.kt#L40)

## TeakGlassFloatingActionButton.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassFloatingActionButton.kt)

### TeakGlassFloatingActionButtonDefaults

```kotlin
object TeakGlassFloatingActionButtonDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassFloatingActionButton.kt#L18)

### TeakGlassFloatingActionButtonDefaults.Size

```kotlin
val Size
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassFloatingActionButton.kt#L19)

### TeakGlassFloatingActionButtonDefaults.IconSize

```kotlin
val IconSize
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassFloatingActionButton.kt#L20)

### TeakGlassFloatingActionButton

A colored soft-glass FAB for immersive compact surfaces.

```kotlin
@Composable
fun TeakGlassFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    size: Dp = TeakGlassFloatingActionButtonDefaults.Size,
    neutralTint: Boolean = false,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassFloatingActionButton.kt#L25)

## TeakGlassPanel.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassPanel.kt)

### TeakGlassPanel

弹窗底板，两种模式：
- 默认（页面上的弹窗、对话框）：真玻璃磨砂，平配方，没有圆形高光。
- `solid` = true：纯渐变表面，适用于正在录制的正文层。录制中的控件再次读取同一 backdrop 会造成循环采样。

```kotlin
@Composable
fun TeakGlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(26.dp),
    solid: Boolean = false,
    solidColor: Color = Color(0xFF1A1B20),
    tintAlpha: Float = 1f,

    baseAlpha: Float = 1f,

    materialAlpha: Float = 1f,
    backdropImage: ImageBitmap? = null,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassPanel.kt#L64)

## TeakGlassShadow.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassShadow.kt)

### teakContentControlShadow

详情控件沿用全局阴影，仅在相同顶栏/普通层次上轻微加深。

```kotlin
@Composable
fun Modifier.teakContentControlShadow(
    shape: Shape,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassShadow.kt#L193)

### teakGlassControlShadow

内容区玻璃控件的外侧阴影，也适用于底栏的独立按钮。

与 `TeakGlassIconButton` 内部选择的 profile 完全一致：有控件强调时用 ContentControl，
否则用 Standard/TopBarControl。搜索玻璃和唱片共用这一层，避免各自维护一套阴影配方。

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun Modifier.teakGlassControlShadow(
    shape: Shape,
    alpha: Float = 1f,
    alphaProvider: (() -> Float)? = null,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassShadow.kt#L214)

### hyperMaterialControlShadow

Hyper 适配器按控件所在的顶栏、详情页或普通内容区域选择阴影预设。

```kotlin
@ThemeImplementation
@Composable
fun Modifier.hyperMaterialControlShadow(
    shape: Shape,
    alpha: Float,
    alphaProvider: (() -> Float)?,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassShadow.kt#L227)

## TeakGlassSurface.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt)

### TeakGlassDefaults

```kotlin
object TeakGlassDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L47)

### TeakGlassDefaults.flatBackgroundAlpha

仅供原本有平面底色的控件使用，跟随应用主题而非系统主题。

```kotlin
@Composable
fun flatBackgroundAlpha(): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L50)

### TeakGlassDefaults.Shape

```kotlin
val Shape: Shape
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L53)

### TeakGlassDefaults.IconButtonSize

```kotlin
val IconButtonSize: Dp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L54)

### TeakGlassSurface

Layout-neutral high-level entry point for Deadliner's soft-glass material.

The caller owns size and padding. This layer only resolves the active material, backdrop,
tint strategy and optical recipe before delegating to `teakGlassMaterial`.

```kotlin
@Composable
fun TeakGlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = TeakGlassDefaults.Shape,
    recipe: GlassMaterialRecipe? = null,
    tint: Color? = null,
    tintStyle: GlassTintStyle = GlassTintStyle.Neutral,
    interaction: GlassMaterialInteraction = GlassMaterialInteraction(),
    materialAlpha: Float = 1f,

    materialAlphaProvider: (() -> Float)? = topBarMaterialAlphaProvider(),

    flatBackgroundAlpha: Float = 0f,
    baseAlpha: Float = 1f,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    contentAlignment: Alignment = Alignment.Center,
    flatBackgroundColor: Color? = null,
    neutralChrome: Boolean = false,
    content: @Composable BoxScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L64)

### TeakGlassIconButton

A circular soft-glass host for icon-only top-bar actions.

```kotlin
@Composable
fun TeakGlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: Dp = TeakGlassDefaults.IconButtonSize,
    recipe: GlassMaterialRecipe? = null,
    tint: Color? = null,
    tintStyle: GlassTintStyle = GlassTintStyle.Neutral,
    backdrop: Backdrop? = LocalTeakBackdrop.current,
    materialAlpha: Float = 1f,

    materialAlphaProvider: (() -> Float)? = topBarMaterialAlphaProvider(),
    flatBackgroundAlpha: Float = 0f,
    neutralTintProgress: Float = 0f,
    topBarTool: Boolean = false,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakGlassSurface.kt#L173)

## TeakMaterial.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt)

### TeakMaterialSpec

```kotlin
@Immutable
data class TeakMaterialSpec(
    val useOfficialMiuixGlass: Boolean = false,
    val shadowPreset: GlassShadowPreset = GlassShadowPreset.Default,
    val enabled: Boolean = false,
    val blurEnabled: Boolean = true,
    val blurRadius: Float = TeakMaterialTuning.DefaultBlurRadius,
    val blurRadiusX: Float? = null,
    val blurRadiusY: Float? = null,
    val noiseCoefficient: Float = TeakMaterialFineTuning.Default.noiseCoefficient,
    val blurBlendColors: List<BlendColorEntry> = emptyList(),
    val blurBrightness: Float = TeakMaterialFineTuning.Default.brightness,
    val blurContrast: Float = TeakMaterialFineTuning.Default.contrast,
    val blurSaturation: Float = TeakMaterialTuning.saturationForBlurRadius(
        TeakMaterialTuning.DefaultBlurRadius,
    ) * TeakMaterialFineTuning.Default.saturationMultiplier,
    val blurContentBlendMode: BlendMode = BlendMode.SrcOver,
    val navigationTintAlpha: Float = TeakMaterialFineTuning.Default.navigationTintAlpha,
    val topBarTintAlpha: Float = TeakMaterialFineTuning.Default.topBarTintAlpha,
    val fineTuning: TeakMaterialFineTuning = TeakMaterialFineTuning.Default,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L22)

### TeakMaterialSpec.resolvedBlurRadius

```kotlin
val resolvedBlurRadius: Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L42)

### TeakMaterialSpec.resolvedBlurRadiusX

```kotlin
val resolvedBlurRadiusX: Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L45)

### TeakMaterialSpec.resolvedBlurRadiusY

```kotlin
val resolvedBlurRadiusY: Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L48)

### TeakMaterialSpec.usesIndependentBlurRadii

```kotlin
val usesIndependentBlurRadii: Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L51)

### TeakMaterialSpec.textureBlurEnabled

```kotlin
val textureBlurEnabled: Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L54)

### rememberBlurColors

```kotlin
@Composable
fun TeakMaterialSpec.rememberBlurColors(
    additionalBlendColors: List<BlendColorEntry> = emptyList(),
): BlurColors
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L59)

### advancedTextureBlur

```kotlin
fun Modifier.advancedTextureBlur(
    advancedMaterial: TeakMaterialSpec,
    backdrop: Backdrop,
    shape: Shape,
    colors: BlurColors,
): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L68)

### LocalTeakMaterialSpec

```kotlin
val LocalTeakMaterialSpec
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L96)

### LocalTeakBackdrop

```kotlin
val LocalTeakBackdrop
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L98)

### LocalSystemGlassBackdrop

```kotlin
val LocalSystemGlassBackdrop
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterial.kt#L100)

## TeakMaterialFineTuning.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialFineTuning.kt)

### TeakMaterialFineTuning

```kotlin
data class TeakMaterialFineTuning(
    val saturationMultiplier: Float = 1.05f,
    val noiseCoefficient: Float = 0.095f,
    val brightness: Float = 0f,
    val contrast: Float = 1f,
    val topBarTintAlpha: Float = 0.85f,
    val navigationTintAlpha: Float = 0.90f,
    val dialogBackgroundAlpha: Float = TeakModalMaterialTuning.DialogDefaultBackgroundAlpha,
    val dialogBlurRadiusDp: Float = TeakModalMaterialTuning.DialogDefaultBlurRadiusDp,
    val bottomSheetBackgroundAlpha: Float = TeakModalMaterialTuning.BottomSheetDefaultBackgroundAlpha,
    val bottomSheetBlurRadiusDp: Float = TeakModalMaterialTuning.BottomSheetDefaultBlurRadiusDp,
    val glassBlurRadiusMultiplier: Float = 0.25f,
    val glassNoiseMultiplier: Float = 1f,
    val glassTintAlphaMultiplier: Float = 0.90f,
    val glassTintLightGray: Float = 1f,
    val glassTintDarkGray: Float = 0.12f,
    val refractionEnabled: Boolean = true,
    val refractionHeightDp: Float = 18f,
    val refractionAmountDp: Float = 18f,
    val refractionDepthEffect: Float = 0.60f,
    val chromaticAberrationDp: Float = 1f,
    val edgeHighlightAlpha: Float = 0.95f,
    val edgeHighlightGray: Float = 1f,
    val darkHighlightMultiplier: Float = 0.20f,
    val fallbackEdgeWidthDp: Float = 0.5f,
    val fallbackLightAlpha: Float = 0.46f,
    val fallbackDarkAlpha: Float = 0.08f,
    val postRefractionBlurEnabled: Boolean = true,
    val postRefractionBlurRadiusDp: Float = 0.5f,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialFineTuning.kt#L3)

### TeakMaterialFineTuning.normalized

```kotlin
fun normalized(): TeakMaterialFineTuning
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialFineTuning.kt#L33)

### TeakMaterialFineTuning.Companion

```kotlin
companion object
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialFineTuning.kt#L78)

### TeakMaterialFineTuning.Companion.Default

```kotlin
val Default
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialFineTuning.kt#L79)

## TeakMaterialLevel.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt)

### TeakMaterialLevel

```kotlin
enum class TeakMaterialLevel(
    val key: String,
    val blurRadius: Float,
    val blurSaturation: Float,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L3)

### TeakMaterialLevel.CrystalClear

```kotlin
CrystalClear("crystal_clear", 28f, 1.05f)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L8)

### TeakMaterialLevel.Light

```kotlin
Light("light", 60f, 1.02f)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L9)

### TeakMaterialLevel.Soft

```kotlin
Soft("soft", 128f, 1.00f)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L10)

### TeakMaterialLevel.Hazy

```kotlin
Hazy("hazy", 196f, 0.98f)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L11)

### TeakMaterialLevel.Deep

```kotlin
Deep("deep", 256f, 0.95f)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L12)

### TeakMaterialLevel.Companion

```kotlin
companion object
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L14)

### TeakMaterialLevel.Companion.fromKey

```kotlin
fun fromKey(value: String?): TeakMaterialLevel
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialLevel.kt#L15)

## TeakMaterialTuning.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt)

### TeakMaterialTuning

```kotlin
object TeakMaterialTuning
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L5)

### TeakMaterialTuning.MinBlurRadius

```kotlin
const val MinBlurRadius
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L6)

### TeakMaterialTuning.DefaultBlurRadius

```kotlin
const val DefaultBlurRadius
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L7)

### TeakMaterialTuning.MaxBlurRadius

```kotlin
const val MaxBlurRadius
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L8)

### TeakMaterialTuning.normalizeBlurRadius

```kotlin
fun normalizeBlurRadius(value: Float): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L9)

### TeakMaterialTuning.saturationForBlurRadius

```kotlin
fun saturationForBlurRadius(value: Float): Float
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L15)

### TeakMaterialTuning.nearestLevel

```kotlin
fun nearestLevel(value: Float): TeakMaterialLevel
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakMaterialTuning.kt#L27)

## TeakModalMaterialTuning.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt)

### TeakModalKind

```kotlin
enum class TeakModalKind
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L3)

### TeakModalKind.Dialog

```kotlin
Dialog
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L4)

### TeakModalKind.BottomSheet

```kotlin
BottomSheet
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L5)

### TeakModalMaterialTuning

```kotlin
data class TeakModalMaterialTuning(
    val backgroundAlpha: Float,
    val blurRadiusDp: Float,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L8)

### TeakModalMaterialTuning.Companion

```kotlin
companion object
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L12)

### TeakModalMaterialTuning.Companion.MinBackgroundAlpha

```kotlin
const val MinBackgroundAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L13)

### TeakModalMaterialTuning.Companion.MaxBackgroundAlpha

```kotlin
const val MaxBackgroundAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L14)

### TeakModalMaterialTuning.Companion.MinBlurRadiusDp

```kotlin
const val MinBlurRadiusDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L15)

### TeakModalMaterialTuning.Companion.MaxBlurRadiusDp

```kotlin
const val MaxBlurRadiusDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L16)

### TeakModalMaterialTuning.Companion.DialogDefaultBackgroundAlpha

```kotlin
const val DialogDefaultBackgroundAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L18)

### TeakModalMaterialTuning.Companion.DialogDefaultBlurRadiusDp

```kotlin
const val DialogDefaultBlurRadiusDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L19)

### TeakModalMaterialTuning.Companion.BottomSheetDefaultBackgroundAlpha

```kotlin
const val BottomSheetDefaultBackgroundAlpha
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L20)

### TeakModalMaterialTuning.Companion.BottomSheetDefaultBlurRadiusDp

```kotlin
const val BottomSheetDefaultBlurRadiusDp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L21)

### miuixModalMaterial

根据弹层种类读取对话框或底部面板对应的材质参数。

```kotlin
fun TeakMaterialFineTuning.miuixModalMaterial(kind: TeakModalKind): TeakModalMaterialTuning
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakModalMaterialTuning.kt#L27)

## TeakSlotButton.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakSlotButton.kt)

### TeakSlotButton

页面的按钮保留图标、文字和内边距，主题负责交互反馈与表面。

```kotlin
@Composable
fun TeakSlotButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    cornerRadius: Dp = ButtonDefaults.CornerRadius,
    minWidth: Dp = ButtonDefaults.MinWidth,
    minHeight: Dp = ButtonDefaults.MinHeight,
    colors: ButtonColors? = null,
    insideMargin: PaddingValues = ButtonDefaults.InsideMargin,
    content: @Composable RowScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakSlotButton.kt#L20)

## TeakTextAction.kt

`com.aritxonly.teakui.material` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakTextAction.kt)

### TeakTextAction

页内文本操作，Hyper 保留原始按钮默认值和可选的透明主色样式。

```kotlin
@Composable
fun TeakTextAction(text: String, onClick: () -> Unit, accent: Boolean = false, compact: Boolean = false)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/material/TeakTextAction.kt#L15)
