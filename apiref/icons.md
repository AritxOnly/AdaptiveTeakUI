# 图标与资源

优先使用 `TeakIcons.*`。Hyper 使用 MIUIX 与常规 Lucide，Origin 使用较重字形，Color 默认仅对返回、设置使用 COUI。`TeakIcons.Hyper/Color/Origin` 取固定映射，`TeakIcons.miuix/coui` 暴露上游原生图库，需要导入上游扩展。

`enforceCOUIIcons()` 只在 Color 下作用于有 COUI 对应项的图标。`enforceWeight(w)` 接受 1..1000；MIUIX 取最接近的原生档位（300、350、400、500、600），显式指定单字重 COUI 的字重时使用对应 MIUIX 字形，Lucide 调整描边。`weight(ws)` 只覆盖表中指定的主题。`scale()` 以中心为轴调整绘制大小，保留原有布局尺寸；资源图标也可以在 `resourceFrom` 指定同一比例。

`Back` 表示离开当前页面，`ChevronBackward` 与 `ChevronForward` 用于前后翻项。`resourceFrom` 支持矢量、位图与其他 Android drawable。使用 `Image(painter = …)` 可保留图片原色。

完整 Lucide 名称（含上游别名）见 [Lucide 图标目录](icons/README.md)。

[`TeakIcons`](#teakicons) · [`TeakIcons.resourceFrom`](#teakiconsresourcefrom) · [`enforceCOUIIcons`](#enforcecouiicons) · [`enforceWeight`](#enforceweight) · [`weight`](#weight) · [`scale`](#scale) · [`AppGlyph`](#appglyph)

[返回 API 索引](README.md)

## AdaptiveTeakUIIcons.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt)

### AdaptiveTeakUIIcons

按当前主题选取轮廓。布局、颜色和无障碍说明由图标所在的控件持有。

```kotlin
@Immutable
class AdaptiveTeakUIIcons private constructor(private val mode: ThemeMode) :
    LucideCatalog(if (mode == ThemeMode.Origin) LucideCatalog.Bold else LucideCatalog.Regular)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L12)

### AdaptiveTeakUIIcons.lucide

```kotlin
val lucide
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L14)

### AdaptiveTeakUIIcons.drawables

```kotlin
val drawables
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L15)

### AdaptiveTeakUIIcons.Add

```kotlin
val Add: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L17)

### AdaptiveTeakUIIcons.Album

```kotlin
val Album: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L18)

### AdaptiveTeakUIIcons.All

```kotlin
val All: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L19)

### AdaptiveTeakUIIcons.Background

```kotlin
val Background: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L20)

### AdaptiveTeakUIIcons.BankCards

```kotlin
val BankCards: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L21)

### AdaptiveTeakUIIcons.Blocklist

```kotlin
val Blocklist: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L22)

### AdaptiveTeakUIIcons.Back

```kotlin
val Back: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L23)

### AdaptiveTeakUIIcons.ChevronBackward

```kotlin
val ChevronBackward: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L24)

### AdaptiveTeakUIIcons.ChevronForward

```kotlin
val ChevronForward: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L25)

### AdaptiveTeakUIIcons.Close

```kotlin
val Close: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L26)

### AdaptiveTeakUIIcons.Community

```kotlin
val Community: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L27)

### AdaptiveTeakUIIcons.ContactsBook

```kotlin
val ContactsBook: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L28)

### AdaptiveTeakUIIcons.ContactsCircle

```kotlin
val ContactsCircle: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L29)

### AdaptiveTeakUIIcons.Copy

```kotlin
val Copy: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L30)

### AdaptiveTeakUIIcons.Delete

```kotlin
val Delete: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L31)

### AdaptiveTeakUIIcons.Download

```kotlin
val Download: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L32)

### AdaptiveTeakUIIcons.ExpandMore

```kotlin
val ExpandMore: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L33)

### AdaptiveTeakUIIcons.Filter

```kotlin
val Filter: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L34)

### AdaptiveTeakUIIcons.Folder

```kotlin
val Folder: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L35)

### AdaptiveTeakUIIcons.Home

```kotlin
val Home: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L36)

### AdaptiveTeakUIIcons.Image

```kotlin
val Image: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L37)

### AdaptiveTeakUIIcons.Info

```kotlin
val Info: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L38)

### AdaptiveTeakUIIcons.Link

```kotlin
val Link: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L39)

### AdaptiveTeakUIIcons.Lock

```kotlin
val Lock: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L40)

### AdaptiveTeakUIIcons.Messages

```kotlin
val Messages: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L41)

### AdaptiveTeakUIIcons.More

```kotlin
val More: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L42)

### AdaptiveTeakUIIcons.Ok

```kotlin
val Ok: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L43)

### AdaptiveTeakUIIcons.Phone

```kotlin
val Phone: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L44)

### AdaptiveTeakUIIcons.Play

```kotlin
val Play: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L45)

### AdaptiveTeakUIIcons.Playlist

```kotlin
val Playlist: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L46)

### AdaptiveTeakUIIcons.Promotions

```kotlin
val Promotions: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L47)

### AdaptiveTeakUIIcons.Recent

```kotlin
val Recent: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L48)

### AdaptiveTeakUIIcons.Refresh

```kotlin
val Refresh: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L49)

### AdaptiveTeakUIIcons.Reply

```kotlin
val Reply: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L50)

### AdaptiveTeakUIIcons.Report

```kotlin
val Report: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L51)

### AdaptiveTeakUIIcons.Reset

```kotlin
val Reset: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L52)

### AdaptiveTeakUIIcons.RotateLeft

```kotlin
val RotateLeft: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L53)

### AdaptiveTeakUIIcons.ScreenMirroring

```kotlin
val ScreenMirroring: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L54)

### AdaptiveTeakUIIcons.Search

```kotlin
val Search: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L55)

### AdaptiveTeakUIIcons.SearchDevice

```kotlin
val SearchDevice: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L56)

### AdaptiveTeakUIIcons.Send

```kotlin
val Send: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L57)

### AdaptiveTeakUIIcons.Settings

```kotlin
val Settings: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L58)

### AdaptiveTeakUIIcons.Tune

```kotlin
val Tune: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L59)

### AdaptiveTeakUIIcons.Undo

```kotlin
val Undo: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L60)

### AdaptiveTeakUIIcons.Unlock

```kotlin
val Unlock: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L61)

### AdaptiveTeakUIIcons.VolumeOff

```kotlin
val VolumeOff: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L62)

### AdaptiveTeakUIIcons.VolumeUp

```kotlin
val VolumeUp: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L63)

### AdaptiveTeakUIIcons.Share

```kotlin
val Share: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L64)

### AdaptiveTeakUIIcons.ArrowRight

```kotlin
val ArrowRight: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L65)

### AdaptiveTeakUIIcons.SearchCleanup

```kotlin
val SearchCleanup: ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L66)

### AdaptiveTeakUIIcons.Companion

```kotlin
companion object
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L68)

### AdaptiveTeakUIIcons.Companion.Hyper

```kotlin
val Hyper
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L69)

### AdaptiveTeakUIIcons.Companion.Color

```kotlin
val Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L70)

### AdaptiveTeakUIIcons.Companion.Origin

```kotlin
val Origin
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L71)

### AdaptiveTeakUIIcons.Companion.forTheme

```kotlin
fun forTheme(mode: ThemeMode): AdaptiveTeakUIIcons
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L73)

### AdaptiveTeakUIIcons.Companion.current

```kotlin
val current: AdaptiveTeakUIIcons
            @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AdaptiveTeakUIIcons.kt#L79)

## AntialiasedIconPainter.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/AntialiasedIconPainter.kt)

### rememberAntialiasedIconPainter

小尺寸细线先以双倍像素缓存再缩小，避免旋转/非整数密度下直接放大低分辨率缓存。

```kotlin
@Composable
fun rememberAntialiasedIconPainter(source: Painter): Painter
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AntialiasedIconPainter.kt#L15)

## AppGlyph.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/AppGlyph.kt)

### AppGlyph

两个来源使用同一尺寸入口；图形大小不承担按钮的触摸区域。

```kotlin
@Composable
fun AppGlyph(
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
    contentDescription: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AppGlyph.kt#L17)

```kotlin
@Composable
fun AppGlyph(
    @DrawableRes icon: Int,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
    contentDescription: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AppGlyph.kt#L28)

```kotlin
@Composable
fun AppGlyph(
    icon: Painter,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
    contentDescription: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/AppGlyph.kt#L40)

## IconScale.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/IconScale.kt)

### scale

只改变视口内的绘制大小，保留固有尺寸、RTL 镜像和裁剪。

```kotlin
fun ImageVector.scale(scale: Float): ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/IconScale.kt#L17)

资源 Painter 使用与矢量相同的中心和缩放规则。

```kotlin
@Composable
fun Painter.scale(scale: Float): Painter
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/IconScale.kt#L59)

## LucideIcons.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt)

### LucideIcons

固定的已审阅素材；由 tools/icons/generate_lucide.py 生成，调用方共用同一资源。

```kotlin
object LucideIcons
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L6)

### LucideIcons.ArchiveArrowDown

```kotlin
val ArchiveArrowDown
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L7)

### LucideIcons.ArchiveArrowUp

```kotlin
val ArchiveArrowUp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L8)

### LucideIcons.Filter

```kotlin
val Filter
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L9)

### LucideIcons.CirclePlay

```kotlin
val CirclePlay
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L10)

### LucideIcons.SquareText

```kotlin
val SquareText
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L11)

### LucideIcons.SquarePlay

```kotlin
val SquarePlay
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L12)

### LucideIcons.AtSign

```kotlin
val AtSign
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L13)

### LucideIcons.ThumbsUp

```kotlin
val ThumbsUp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L14)

### LucideIcons.ThumbsUpFilled

```kotlin
val ThumbsUpFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L15)

### LucideIcons.ThumbsDown

```kotlin
val ThumbsDown
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L16)

### LucideIcons.ThumbsDownFilled

```kotlin
val ThumbsDownFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L17)

### LucideIcons.BookHeadphonesFilled

```kotlin
val BookHeadphonesFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L18)

### LucideIcons.CoinsFilled

```kotlin
val CoinsFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L19)

### LucideIcons.SendHorizontalFilled

```kotlin
val SendHorizontalFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L20)

### LucideIcons.ZapFilled

```kotlin
val ZapFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L21)

### LucideIcons.ArrowLeftRight

```kotlin
val ArrowLeftRight
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L22)

### LucideIcons.ArrowUp

```kotlin
val ArrowUp
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L23)

### LucideIcons.Captions

```kotlin
val Captions
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L24)

### LucideIcons.Cast

```kotlin
val Cast
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L25)

### LucideIcons.CircleFadingPlay

```kotlin
val CircleFadingPlay
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L26)

### LucideIcons.CirclePile

```kotlin
val CirclePile
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L27)

### LucideIcons.Clock

```kotlin
val Clock
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L28)

### LucideIcons.ClockFading

```kotlin
val ClockFading
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L29)

### LucideIcons.FaceGrinning

```kotlin
val FaceGrinning
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L30)

### LucideIcons.FaceSlightlyFrowning

```kotlin
val FaceSlightlyFrowning
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L31)

### LucideIcons.Gauge

```kotlin
val Gauge
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L32)

### LucideIcons.GraphStar

```kotlin
val GraphStar
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L33)

### LucideIcons.Headphones

```kotlin
val Headphones
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L34)

### LucideIcons.LampCeiling

```kotlin
val LampCeiling
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L35)

### LucideIcons.MirrorRectangular

```kotlin
val MirrorRectangular
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L36)

### LucideIcons.Palette

```kotlin
val Palette
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L37)

### LucideIcons.PictureInPicture2

```kotlin
val PictureInPicture2
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L38)

### LucideIcons.Repeat2

```kotlin
val Repeat2
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L39)

### LucideIcons.Send

```kotlin
val Send
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L40)

### LucideIcons.Star

```kotlin
val Star
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L41)

### LucideIcons.StarFilled

```kotlin
val StarFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L42)

### LucideIcons.Sun

```kotlin
val Sun
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L43)

### LucideIcons.Timer

```kotlin
val Timer
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L44)

### LucideIcons.Users

```kotlin
val Users
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L45)

### LucideIcons.Volume1

```kotlin
val Volume1
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L46)

### LucideIcons.ArrowUpToLine

```kotlin
val ArrowUpToLine
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L47)

### LucideIcons.ArrowDownToLine

```kotlin
val ArrowDownToLine
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L48)

### LucideIcons.LocateFixedFilled

```kotlin
val LocateFixedFilled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L49)

### LucideIcons.ChevronDown

```kotlin
val ChevronDown
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/LucideIcons.kt#L50)

## MiuixIconScopes.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt)

### Basic

通过实例形式的 miuix 入口访问上游嵌套对象时，仍返回相同的字重目录。

```kotlin
val MiuixIcons.Basic
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L6)

### Light

```kotlin
val MiuixIcons.Light
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L7)

```kotlin
val MiuixIcons.Glass.Light
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L14)

### Normal

```kotlin
val MiuixIcons.Normal
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L8)

```kotlin
val MiuixIcons.Glass.Normal
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L15)

### Regular

```kotlin
val MiuixIcons.Regular
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L9)

```kotlin
val MiuixIcons.Glass.Regular
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L16)

### Medium

```kotlin
val MiuixIcons.Medium
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L10)

```kotlin
val MiuixIcons.Glass.Medium
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L17)

### Demibold

```kotlin
val MiuixIcons.Demibold
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L11)

```kotlin
val MiuixIcons.Glass.Demibold
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L18)

### Glass

```kotlin
val MiuixIcons.Glass
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/MiuixIconScopes.kt#L12)

## ResourceGlyph.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/ResourceGlyph.kt)

### ResourceGlyph

```kotlin
@Composable
fun ResourceGlyph(
    @DrawableRes res: Int,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 16.dp,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/ResourceGlyph.kt#L15)

## TeakBackIcon.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakBackIcon.kt)

### teakBackIcon

返回导航的图标随主题切换，尺寸、颜色和无障碍文案由原按钮决定。

```kotlin
@Composable
@OptIn(ThemeImplementation::class)
fun teakBackIcon(hyperIcon: ImageVector = AdaptiveTeakUIIcons.current.Back): ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakBackIcon.kt#L11)

## TeakDrawableIcons.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt)

### TeakDrawableIcons

预设选定的 Lucide 图标。由 generate_lucide.py 从同一份轮廓生成两种线宽。

```kotlin
@Immutable
class TeakDrawableIcons internal constructor(private val bold: Boolean)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L9)

### TeakDrawableIcons.ArchiveArrowDown

```kotlin
@get:DrawableRes val ArchiveArrowDown: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L10)

### TeakDrawableIcons.ArchiveArrowUp

```kotlin
@get:DrawableRes val ArchiveArrowUp: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L11)

### TeakDrawableIcons.Filter

```kotlin
@get:DrawableRes val Filter: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L12)

### TeakDrawableIcons.CirclePlay

```kotlin
@get:DrawableRes val CirclePlay: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L13)

### TeakDrawableIcons.SquareText

```kotlin
@get:DrawableRes val SquareText: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L14)

### TeakDrawableIcons.SquarePlay

```kotlin
@get:DrawableRes val SquarePlay: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L15)

### TeakDrawableIcons.AtSign

```kotlin
@get:DrawableRes val AtSign: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L16)

### TeakDrawableIcons.ThumbsUp

```kotlin
@get:DrawableRes val ThumbsUp: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L17)

### TeakDrawableIcons.ThumbsUpFilled

```kotlin
@get:DrawableRes val ThumbsUpFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L18)

### TeakDrawableIcons.ThumbsDown

```kotlin
@get:DrawableRes val ThumbsDown: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L19)

### TeakDrawableIcons.ThumbsDownFilled

```kotlin
@get:DrawableRes val ThumbsDownFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L20)

### TeakDrawableIcons.BookHeadphonesFilled

```kotlin
@get:DrawableRes val BookHeadphonesFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L21)

### TeakDrawableIcons.CoinsFilled

```kotlin
@get:DrawableRes val CoinsFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L22)

### TeakDrawableIcons.SendHorizontalFilled

```kotlin
@get:DrawableRes val SendHorizontalFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L23)

### TeakDrawableIcons.ZapFilled

```kotlin
@get:DrawableRes val ZapFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L24)

### TeakDrawableIcons.ArrowLeftRight

```kotlin
@get:DrawableRes val ArrowLeftRight: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L25)

### TeakDrawableIcons.ArrowUp

```kotlin
@get:DrawableRes val ArrowUp: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L26)

### TeakDrawableIcons.Captions

```kotlin
@get:DrawableRes val Captions: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L27)

### TeakDrawableIcons.Cast

```kotlin
@get:DrawableRes val Cast: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L28)

### TeakDrawableIcons.CircleFadingPlay

```kotlin
@get:DrawableRes val CircleFadingPlay: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L29)

### TeakDrawableIcons.CirclePile

```kotlin
@get:DrawableRes val CirclePile: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L30)

### TeakDrawableIcons.Clock

```kotlin
@get:DrawableRes val Clock: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L31)

### TeakDrawableIcons.ClockFading

```kotlin
@get:DrawableRes val ClockFading: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L32)

### TeakDrawableIcons.FaceGrinning

```kotlin
@get:DrawableRes val FaceGrinning: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L33)

### TeakDrawableIcons.FaceSlightlyFrowning

```kotlin
@get:DrawableRes val FaceSlightlyFrowning: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L34)

### TeakDrawableIcons.Gauge

```kotlin
@get:DrawableRes val Gauge: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L35)

### TeakDrawableIcons.GraphStar

```kotlin
@get:DrawableRes val GraphStar: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L36)

### TeakDrawableIcons.Headphones

```kotlin
@get:DrawableRes val Headphones: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L37)

### TeakDrawableIcons.LampCeiling

```kotlin
@get:DrawableRes val LampCeiling: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L38)

### TeakDrawableIcons.MirrorRectangular

```kotlin
@get:DrawableRes val MirrorRectangular: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L39)

### TeakDrawableIcons.Palette

```kotlin
@get:DrawableRes val Palette: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L40)

### TeakDrawableIcons.PictureInPicture2

```kotlin
@get:DrawableRes val PictureInPicture2: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L41)

### TeakDrawableIcons.Repeat2

```kotlin
@get:DrawableRes val Repeat2: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L42)

### TeakDrawableIcons.Send

```kotlin
@get:DrawableRes val Send: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L43)

### TeakDrawableIcons.Star

```kotlin
@get:DrawableRes val Star: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L44)

### TeakDrawableIcons.StarFilled

```kotlin
@get:DrawableRes val StarFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L45)

### TeakDrawableIcons.Sun

```kotlin
@get:DrawableRes val Sun: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L46)

### TeakDrawableIcons.Timer

```kotlin
@get:DrawableRes val Timer: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L47)

### TeakDrawableIcons.Users

```kotlin
@get:DrawableRes val Users: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L48)

### TeakDrawableIcons.Volume1

```kotlin
@get:DrawableRes val Volume1: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L49)

### TeakDrawableIcons.ArrowUpToLine

```kotlin
@get:DrawableRes val ArrowUpToLine: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L50)

### TeakDrawableIcons.ArrowDownToLine

```kotlin
@get:DrawableRes val ArrowDownToLine: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L51)

### TeakDrawableIcons.LocateFixedFilled

```kotlin
@get:DrawableRes val LocateFixedFilled: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L52)

### TeakDrawableIcons.ChevronDown

```kotlin
@get:DrawableRes val ChevronDown: Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L53)

### TeakDrawableIcons.like

```kotlin
@DrawableRes fun like(selected: Boolean): Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L55)

### TeakDrawableIcons.dislike

```kotlin
@DrawableRes fun dislike(selected: Boolean): Int
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakDrawableIcons.kt#L56)

## TeakIcons.kt

`com.aritxonly.teakui.icons` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt)

### TeakIcons

当前主题的语义图标。显式的 coui 命名空间可在组合之外使用。

```kotlin
object TeakIcons
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L16)

### TeakIcons.Hyper

```kotlin
val Hyper
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L17)

### TeakIcons.Color

```kotlin
val Color
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L18)

### TeakIcons.Origin

```kotlin
val Origin
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L19)

### TeakIcons.miuix

```kotlin
val miuix
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L21)

### TeakIcons.coui

```kotlin
val coui
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L22)

### TeakIcons.resourceFrom

使用当前 Android 配置和主题加载矢量、位图、nine-patch 或 XML Drawable。

```kotlin
@Composable
fun resourceFrom(@DrawableRes res: Int, scale: Float = 1f): Painter
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L26)

### TeakIcons.lucide

```kotlin
val lucide @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L34)

### TeakIcons.drawables

```kotlin
val drawables @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L35)

### TeakIcons.Add

```kotlin
val Add: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L37)

### TeakIcons.Album

```kotlin
val Album: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L38)

### TeakIcons.All

```kotlin
val All: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L39)

### TeakIcons.Background

```kotlin
val Background: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L40)

### TeakIcons.BankCards

```kotlin
val BankCards: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L41)

### TeakIcons.Blocklist

```kotlin
val Blocklist: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L42)

### TeakIcons.Back

```kotlin
val Back: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L43)

### TeakIcons.ChevronBackward

```kotlin
val ChevronBackward: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L44)

### TeakIcons.ChevronForward

```kotlin
val ChevronForward: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L45)

### TeakIcons.Close

```kotlin
val Close: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L46)

### TeakIcons.Community

```kotlin
val Community: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L47)

### TeakIcons.ContactsBook

```kotlin
val ContactsBook: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L48)

### TeakIcons.ContactsCircle

```kotlin
val ContactsCircle: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L49)

### TeakIcons.Copy

```kotlin
val Copy: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L50)

### TeakIcons.Delete

```kotlin
val Delete: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L51)

### TeakIcons.Download

```kotlin
val Download: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L52)

### TeakIcons.ExpandMore

```kotlin
val ExpandMore: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L53)

### TeakIcons.Filter

```kotlin
val Filter: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L54)

### TeakIcons.Folder

```kotlin
val Folder: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L55)

### TeakIcons.Home

```kotlin
val Home: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L56)

### TeakIcons.Image

```kotlin
val Image: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L57)

### TeakIcons.Info

```kotlin
val Info: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L58)

### TeakIcons.Link

```kotlin
val Link: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L59)

### TeakIcons.Lock

```kotlin
val Lock: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L60)

### TeakIcons.Messages

```kotlin
val Messages: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L61)

### TeakIcons.More

```kotlin
val More: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L62)

### TeakIcons.Ok

```kotlin
val Ok: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L63)

### TeakIcons.Phone

```kotlin
val Phone: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L64)

### TeakIcons.Play

```kotlin
val Play: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L65)

### TeakIcons.Playlist

```kotlin
val Playlist: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L66)

### TeakIcons.Promotions

```kotlin
val Promotions: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L67)

### TeakIcons.Recent

```kotlin
val Recent: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L68)

### TeakIcons.Refresh

```kotlin
val Refresh: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L69)

### TeakIcons.Reply

```kotlin
val Reply: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L70)

### TeakIcons.Report

```kotlin
val Report: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L71)

### TeakIcons.Reset

```kotlin
val Reset: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L72)

### TeakIcons.RotateLeft

```kotlin
val RotateLeft: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L73)

### TeakIcons.ScreenMirroring

```kotlin
val ScreenMirroring: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L74)

### TeakIcons.Search

```kotlin
val Search: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L75)

### TeakIcons.SearchDevice

```kotlin
val SearchDevice: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L76)

### TeakIcons.Send

```kotlin
val Send: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L77)

### TeakIcons.Settings

```kotlin
val Settings: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L78)

### TeakIcons.Tune

```kotlin
val Tune: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L79)

### TeakIcons.Undo

```kotlin
val Undo: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L80)

### TeakIcons.Unlock

```kotlin
val Unlock: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L81)

### TeakIcons.VolumeOff

```kotlin
val VolumeOff: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L82)

### TeakIcons.VolumeUp

```kotlin
val VolumeUp: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L83)

### TeakIcons.Share

```kotlin
val Share: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L84)

### TeakIcons.ArrowRight

```kotlin
val ArrowRight: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L85)

### TeakIcons.SearchCleanup

```kotlin
val SearchCleanup: ImageVector @Composable
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L86)

### enforceCOUIIcons

在 Color 主题选择此语义对应的原生图标。其它主题沿用调用方传入的图形。

```kotlin
@Composable
fun ImageVector.enforceCOUIIcons(): ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L91)

### enforceWeight

权重使用 1..1000。MIUIX 选取最接近的原生字重，Lucide 按轮廓重新绘制。

```kotlin
fun ImageVector.enforceWeight(w: Int): ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L95)

### WeightRole

使用现有主题枚举，新增主题时可直接进入权重表。

```kotlin
typealias WeightRole = com.aritxonly.teakui.ThemeMode
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L98)

### weight

```kotlin
@Composable
fun ImageVector.weight(ws: Map<WeightRole, Int>): ImageVector
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/icons/TeakIcons.kt#L101)

## LucideCatalog.kt

`com.aritxonly.teakui.icons.lucide` · [源码](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt)

### LucideCatalog

图标按需解析，两个字重各自缓存最近使用的图形。未引用的扩展属性可由 R8 移除。

```kotlin
open class LucideCatalog private constructor(
    private val weight: Int,
    private val recent: LinkedHashMap<String, ImageVector>,
)
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L14)

### LucideCatalog.LucideCatalog

固定主题的图标目录和对应字重复用同一缓存。

```kotlin
protected constructor(catalog: LucideCatalog) : this(catalog.weight, catalog.recent)
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L21)

### LucideCatalog.Companion

```kotlin
companion object
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L62)

### LucideCatalog.Companion.Regular

```kotlin
val Regular
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L63)

### LucideCatalog.Companion.Bold

```kotlin
val Bold
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L64)

### LucideCatalog.Companion.withWeight

根据原始几何重新绘制，重复切换权重不会累积描边。

```kotlin
fun withWeight(vector: ImageVector, weight: Int): ImageVector
```

[声明位置](../lucide/src/main/kotlin/com/aritxonly/teakui/icons/lucide/LucideCatalog.kt#L70)

## PlayerGlyphs.kt

`com.aritxonly.teakui.player` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/player/PlayerGlyphs.kt)

### PixelIcon

```kotlin
@Composable
fun PixelIcon(
    @DrawableRes res: Int,
    modifier: Modifier = Modifier,
    tint: Color? = null,
    contentDescription: String? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/player/PlayerGlyphs.kt#L22)

### PauseGlyph

```kotlin
@Composable
fun PauseGlyph(tint: Color = Color.White)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/player/PlayerGlyphs.kt#L40)

### PlayGlyph

```kotlin
@Composable
fun PlayGlyph(res: Int, tint: Color = Color.White, size: androidx.compose.ui.unit.Dp = 24.dp)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/player/PlayerGlyphs.kt#L52)
