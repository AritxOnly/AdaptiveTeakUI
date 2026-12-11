# 主题与设计令牌

在应用根节点用 `TeakUITheme` 选择主题和明暗。嵌套 `TeakTheme(cornerRadius = …)` 可覆盖当前子树的容器圆角；省略时由组件采用默认半径，`0.dp` 绘制直角。颜色、字体、尺寸和触觉优先读取当前主题提供的值。

`deviceThemeMode()` 在 OPPO、OnePlus、realme 上选择 Color，在 vivo、iQOO 上选择 Origin，其他设备使用 Hyper。主题切换器可读取 `supportedModes`；`ThemeMode.Material3` 为预留值。

[`TeakUITheme`](#teakuitheme) · [`TeakTheme`](#teaktheme) · [`ThemeMode`](#thememode) · [`supportedModes`](#supportedmodes) · [`TeakUI`](#teakui)

[返回 API 索引](README.md)

## Components.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt)

### ThemeMode

```kotlin
enum class ThemeMode
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L9)

### ThemeMode.Material3

```kotlin
Material3
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L9)

### ThemeMode.Hyper

```kotlin
Hyper
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L9)

### ThemeMode.Origin

```kotlin
Origin
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L9)

### ThemeMode.Color

```kotlin
Color
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L9)

## DeviceTheme.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/DeviceTheme.kt)

### deviceThemeMode

```kotlin
fun deviceThemeMode(manufacturer: String = Build.MANUFACTURER): ThemeMode
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/DeviceTheme.kt#L6)

### LocalTeakThemeMode

```kotlin
val LocalTeakThemeMode
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/DeviceTheme.kt#L13)

## TeakUITheme.kt

`com.aritxonly.teakui` · [源码](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt)

### supportedModes

```kotlin
val supportedModes: Set<ThemeMode>
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L15)

### TeakTheme

在根节点建立设备主题，在已有主题中只覆盖当前子树的容器圆角。

```kotlin
@Composable
fun TeakTheme(cornerRadius: Dp = LocalTeakCornerRadius.current, content: @Composable () -> Unit)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L21)

### TeakUITheme

```kotlin
@Composable
fun TeakUITheme(mode: ThemeMode = deviceThemeMode(), content: @Composable () -> Unit)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L38)

```kotlin
@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean, content: @Composable () -> Unit)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L43)

```kotlin
@Composable
fun TeakUITheme(mode: ThemeMode, dark: Boolean = isSystemInDarkTheme(), accentColor: Color, content: @Composable () -> Unit)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L49)

```kotlin
@Composable
fun TeakUITheme(
    dark: Boolean = isSystemInDarkTheme(),
    lightColors: Colors,
    darkColors: Colors,
    materialColors: ColorScheme,
    blurEnabled: Boolean = true,
    refractionEnabled: Boolean = true,
    fontScale: Float = 1f,
    hapticsEnabled: Boolean = true,
    predictiveBackEnabled: Boolean = false,
    mode: ThemeMode = LocalTeakThemeMode.current,
    content: @Composable () -> Unit,
)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L58)

```kotlin
@Composable
fun TeakUITheme(
    dark: Boolean = isSystemInDarkTheme(),
    lightColors: Colors,
    darkColors: Colors,
    materialColors: ColorScheme,
    blurEnabled: Boolean = true,
    refractionEnabled: Boolean = true,
    fontScale: Float = 1f,
    hapticsEnabled: Boolean = true,
    predictiveBackEnabled: Boolean = false,
    mode: ThemeMode = LocalTeakThemeMode.current,
    cornerRadius: Dp,
    content: @Composable () -> Unit,
)
```

[声明位置](../teakui/src/main/kotlin/com/aritxonly/teakui/TeakUITheme.kt#L74)

## Tokens.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Tokens.kt)

### TeakColors

```kotlin
@Immutable
data class TeakColors(val accent: Color, val surface: Color, val content: Color, val secondaryContent: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Tokens.kt#L11)

### TeakUI

```kotlin
object TeakUI
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Tokens.kt#L13)

### TeakUI.colors

```kotlin
val colors: TeakColors @Composable
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Tokens.kt#L14)

### TeakUI.body

```kotlin
val body: TextStyle @Composable
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Tokens.kt#L15)

## OriginTextStyles.kt

`com.aritxonly.teakui.theme` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt)

### OriginTextStyles

```kotlin
object OriginTextStyles
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L8)

### OriginTextStyles.title

```kotlin
val title
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L9)

### OriginTextStyles.compact

```kotlin
val compact
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L10)

### OriginTextStyles.body

```kotlin
val body
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L11)

### OriginTextStyles.summary

```kotlin
val summary
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L12)

### OriginTextStyles.button

```kotlin
val button
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/OriginTextStyles.kt#L13)

## TeakContentColors.kt

`com.aritxonly.teakui.theme` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentColors.kt)

### TeakContentColors

平铺内容页使用绝对黑白底色，分组区域使用独立中性色，避免跟随卡片色阶。

```kotlin
data class TeakContentColors(val background: Color, val groupedBackground: Color, val glassHighlight: Color = Color.White)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentColors.kt#L7)

### LocalTeakContentColors

```kotlin
val LocalTeakContentColors
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentColors.kt#L15)

### LocalTeakControlEmphasis

黑白详情页只增强控件内容及柔光，不增加底色或外描边。

```kotlin
val LocalTeakControlEmphasis
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentColors.kt#L18)

## TeakContentTheme.kt

`com.aritxonly.teakui.theme` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentTheme.kt)

### LocalTeakPredictiveBackEnabled

```kotlin
val LocalTeakPredictiveBackEnabled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentTheme.kt#L27)

### TeakContentTheme

```kotlin
@Composable
fun TeakContentTheme(
    dark: Boolean,
    lightColors: Colors,
    darkColors: Colors,
    materialColors: ColorScheme,
    blurEnabled: Boolean = true,
    refractionEnabled: Boolean = true,
    fontScale: Float = 1f,
    hapticsEnabled: Boolean = true,
    predictiveBackEnabled: Boolean = false,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakContentTheme.kt#L49)

## TeakHaptics.kt

`com.aritxonly.teakui.theme` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakHaptics.kt)

### LocalHapticsEnabled

全局触感开关。

Miuix 组件内部统一走 Compose 的 `androidx.compose.ui.platform.LocalHapticFeedback`，
宿主只需要在 `TeakTheme` 传入设置值；关闭时根节点提供空实现，
组件本身不需要各自判断设置，也不会漏掉某个入口。

```kotlin
val LocalHapticsEnabled
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakHaptics.kt#L18)

### rememberTeakTapFeedback

```kotlin
@Composable
fun rememberTeakTapFeedback(): () -> Unit
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/theme/TeakHaptics.kt#L21)
