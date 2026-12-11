# 弹窗、面板与浮层

常见确认交互用 `TeakAlert`，底部内容用 `TeakSheet`。外层业务维护可见状态，按钮回调处理提交或关闭。优先使用页面的 `overlays` 插槽，让浮层能取得正文的材质采样源。

[`TeakAlert`](#teakalert) · [`TeakSheet`](#teaksheet) · [`TeakActionSheet`](#teakactionsheet) · [`TeakWindowDialog`](#teakwindowdialog) · [`TeakAnchoredGlassMenu`](#teakanchoredglassmenu)

[返回 API 索引](README.md)

## Alert.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt)

### PresetButtonRole

```kotlin
enum class PresetButtonRole
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L14)

### PresetButtonRole.PRIMARY

```kotlin
PRIMARY
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L14)

### PresetButtonRole.NORMAL

```kotlin
NORMAL
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L14)

### PresetButtonRole.WARNING

```kotlin
WARNING
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L14)

### PresetButtonRole.ERROR

```kotlin
ERROR
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L14)

### PresetButtonColors

```kotlin
data class PresetButtonColors(val containerColor: Color, val contentColor: Color)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L16)

### PresetButton

```kotlin
data class PresetButton(
    val name: String,
    val role: PresetButtonRole = PresetButtonRole.PRIMARY,
    val color: PresetButtonColors? = null,
    val onClick: () -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L18)

### TeakAlert

按钮派发动作，调用方控制 visible。点遮罩或系统返回默认执行取消动作。

```kotlin
@Composable
fun TeakAlert(
    confirmButton: PresetButton,
    dismissButton: PresetButton,
    actionButtons: List<PresetButton> = emptyList(),
    title: String,
    content: String,
    visible: Boolean = true,
    onDismissRequest: () -> Unit = dismissButton.onClick,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L27)

```kotlin
@Composable
fun TeakAlert(
    confirmButton: PresetButton,
    dismissButton: PresetButton,
    actionButtons: List<PresetButton> = emptyList(),
    title: String,
    visible: Boolean = true,
    onDismissRequest: () -> Unit = dismissButton.onClick,
    content: @Composable () -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L38)

### TeakDialogActions

传入每个按钮的布局修饰符，使自定义窗口也能跟随主题排列操作。

```kotlin
@Composable
fun TeakDialogActions(modifier: Modifier = Modifier, horizontalSpacing: androidx.compose.ui.unit.Dp = 8.dp,
    dismiss: (@Composable (Modifier) -> Unit)? = null, confirm: @Composable (Modifier) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Alert.kt#L70)

## Controls.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt)

### TeakAlert

```kotlin
@Composable
fun TeakAlert(visible: Boolean, title: String, message: String, confirmLabel: String, onConfirm: () -> Unit, onDismiss: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L44)

### TeakSheet

```kotlin
@Composable
fun TeakSheet(visible: Boolean, title: String, onDismiss: () -> Unit, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L50)

## AdvancedMaterialDialogBlur.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt)

### AdvancedMaterialDialogBlurHostState

```kotlin
@Stable
class AdvancedMaterialDialogBlurHostState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L17)

### AdvancedMaterialDialogBlurHostState.modalBackdrop

```kotlin
var modalBackdrop
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L36)

### AdvancedMaterialDialogBlurHostState.registerBackdrop

```kotlin
fun registerBackdrop(backdrop: LayerBackdrop)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L39)

### AdvancedMaterialDialogBlurHostState.unregisterBackdrop

```kotlin
fun unregisterBackdrop(backdrop: LayerBackdrop)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L44)

### LocalAdvancedMaterialDialogBlurHostState

```kotlin
val LocalAdvancedMaterialDialogBlurHostState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L53)

### rememberAdvancedMaterialDialogBlurHostState

```kotlin
@Composable
fun rememberAdvancedMaterialDialogBlurHostState(): AdvancedMaterialDialogBlurHostState
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L57)

### ProvideAdvancedMaterialDialogBlurHost

Place above the root Scaffold so its popup Sheets share this state and window recorder.

```kotlin
@Composable
fun ProvideAdvancedMaterialDialogBlurHost(
    content: @Composable () -> Unit
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L63)

### RegisterAdvancedMaterialModalBackdrop

Makes an already captured page backdrop available to sibling dialogs and sheets.

```kotlin
@Composable
fun RegisterAdvancedMaterialModalBackdrop(backdrop: LayerBackdrop?)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AdvancedMaterialDialogBlur.kt#L80)

## AlertDialog.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/AlertDialog.kt)

### AlertDialog

Deadliner 基础 AlertDialog 组件
使用 MIUIX 的 state-based 显示机制。

```kotlin
@Composable
fun AlertDialog(
    // 💥 核心修改：强制要求传入 show 状态，用来兼容 MIUIX 的动画生命周期
    show: Boolean,
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = AlertDialogDefaults.shape,
    containerColor: Color = AlertDialogDefaults.containerColor,
    renderTextContentInMiuix: Boolean = false,

    // ==========================================
    // MIUIX 专属辅助参数
    // ==========================================
    miuixTitle: String? = null,
    miuixSummary: String? = null,
    miuixMaxWidth: Dp = TeakModalDefaults.DialogMaxWidth,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AlertDialog.kt#L23)

## AnchoredGlassMenu.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/AnchoredGlassMenu.kt)

### TeakAnchoredGlassMenu

閿氬畾鍦ㄩ〉闈笂鐨?Miuix 鐜荤拑涓嬫媺鑿滃崟澶栧３銆?

瑙嗛鎿嶄綔鑿滃崟銆佽缃?璇勮鍖洪暱鎸夎彍鍗曞叡鐢ㄨ繖涓€浠?Dialog 绐楀彛銆佸潗鏍囨崲绠椾笌閫€鍦轰繚娲伙紱
鍚勪笟鍔″彧鎻愪緵鍐呭锛岄伩鍏嶆瘡涓皟鐢ㄧ偣鍚勫啓涓€閬?mounted/orientation/origin 閫昏緫銆?

```kotlin
@Composable
fun TeakAnchoredGlassMenu(
    visible: Boolean,
    onDismiss: () -> Unit,
    anchorInWindow: Rect,
    modifier: Modifier = Modifier,
    minWidth: Dp = 168.dp,
    maxWidth: Dp = 300.dp,
    maxHeight: Dp = 420.dp,
    content: @Composable ColumnScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/AnchoredGlassMenu.kt#L58)

## Button.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/Button.kt)

### Button

Deadliner 基础 Button 组件 (实心按钮)

```kotlin
@Composable
fun Button(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.shape,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    forceMaterial3: Boolean = false,
    destructive: Boolean = false,
    content: @Composable RowScope.() -> Unit
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/Button.kt#L86)

### TextButton

Deadliner 基础 TextButton 组件 (文本按钮)

```kotlin
@Composable
fun TextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.textShape,
    colors: ButtonColors = ButtonDefaults.textButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.TextButtonContentPadding,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    forceMaterial3: Boolean = false,

    // MIUIX 专属辅助参数
    miuixText: String = "",
    useMiuixDialogActionColors: Boolean = true,

    primary: Boolean = false,

    destructive: Boolean = false,
    content: @Composable RowScope.() -> Unit
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/Button.kt#L133)

## MiuixBottomSheet.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixBottomSheet.kt)

### MiuixBottomSheet

Page-scoped glass sheet with a fixed-height Scaffold and fading content beneath its header.
Pass `content`'s padding to LazyColumn.contentPadding, or inside a verticalScroll modifier,
so scrolling content can travel beneath the header. The overlay owns IME/drag handling;
the inner Scaffold owns navigation-bar padding and reserves no status-bar space.

```kotlin
@Composable
fun MiuixBottomSheet(
    show: Boolean,
    title: String? = null,
    onDismissRequest: () -> Unit,
    onDismissFinished: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    startAction: @Composable (() -> Unit)? = null,
    endAction: @Composable (() -> Unit)? = null,
    allowDismiss: Boolean = true,
    sheetHeight: SheetHeight = SheetHeight.MEDIUM,

    maxBodyHeight: Dp? = null,
    enterFrom: Rect? = null,
    bottomBar: @Composable () -> Unit = {},
    headerContent: @Composable () -> Unit = {},
    sampleContentForBottomBar: Boolean = false,
    contentFadeHeight: Dp = 24.dp,
    content: @Composable (PaddingValues) -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixBottomSheet.kt#L66)

## MiuixModalSurface.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixModalSurface.kt)

### MiuixModalSurface

```kotlin
@Immutable
data class MiuixModalSurface(
    val modifier: Modifier,
    val backgroundColor: Color,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixModalSurface.kt#L24)

### rememberMiuixModalSurface

Resolves one material policy for every Miuix modal surface.

Advanced material off uses an opaque container; enabled material uses shared soft-glass optics.

```kotlin
@Composable
fun rememberMiuixModalSurface(
    kind: TeakModalKind,
    shape: Shape,
    recipe: GlassMaterialRecipe,
    backdrop: Backdrop? = null,
): MiuixModalSurface
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixModalSurface.kt#L35)

### MiuixDialog

Root-hosted Miuix dialog; conditional callers may disappear before its exit finishes.

```kotlin
@Composable
fun MiuixDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    title: String? = null,
    summary: String? = null,
    modifier: Modifier = Modifier,
    maxWidth: Dp = TeakModalDefaults.DialogMaxWidth,
    insideMargin: androidx.compose.ui.unit.DpSize? = null,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/MiuixModalSurface.kt#L81)

## OriginButtonSurface.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/OriginButtonSurface.kt)

### OriginButtonSurface

```kotlin
@Composable
fun OriginButtonSurface(onClick: () -> Unit, modifier: Modifier, enabled: Boolean, primary: Boolean,
    destructive: Boolean, colors: PresetButtonColors? = null, content: @Composable RowScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/OriginButtonSurface.kt#L23)

## Scaffold.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/Scaffold.kt)

### Scaffold

Deadliner 基础脚手架
函数签名 1:1 复制自 Material 3，业务代码无需任何修改即可无缝迁移

```kotlin
@Composable
fun Scaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    snackbarHost: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(containerColor),
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/Scaffold.kt#L25)

## SheetHeight.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/SheetHeight.kt)

### SheetHeight

FULL leaves an 8dp gap below the top system safe area; MEDIUM retains the 600dp body.

```kotlin
enum class SheetHeight
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/SheetHeight.kt#L8)

### SheetHeight.MEDIUM

```kotlin
MEDIUM
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/SheetHeight.kt#L8)

### SheetHeight.FULL

```kotlin
FULL
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/SheetHeight.kt#L8)

## TeakActionSheet.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakActionSheet.kt)

### TeakActionSheet

兼容旧操作入口，显示与拖拽生命周期统一交给 Deadliner Sheet。

```kotlin
@Composable
fun TeakActionSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    title: String? = null,
    allowDismiss: Boolean = true,

    maxBodyHeight: androidx.compose.ui.unit.Dp? = null,
    content: @Composable ColumnScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakActionSheet.kt#L15)

## TeakModalHost.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakModalHost.kt)

### TeakModalHost

全局弹层位于页面录制层之外；嵌套主题复用同一宿主。

```kotlin
@Composable
fun TeakModalHost(content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakModalHost.kt#L10)

## TeakOverlaySheet.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakOverlaySheet.kt)

### TeakOverlaySheet

带自定义高度和内容槽的标题弹层。

```kotlin
@Composable
fun TeakOverlaySheet(visible: Boolean, title: String, onDismiss: () -> Unit,
    modifier: Modifier = Modifier, content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakOverlaySheet.kt#L16)

## TeakWindowDialog.kt

`com.aritxonly.teakui.modal` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakWindowDialog.kt)

### TeakWindowDialog

独立窗口弹层，适用于播放器全屏等需要保留原生窗口行为的页面。

```kotlin
@Composable
fun TeakWindowDialog(
    show: Boolean,
    title: String,
    summary: String? = null,
    onDismissRequest: () -> Unit,
    insideMargin: DpSize? = null,
    content: @Composable () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/TeakWindowDialog.kt#L16)

## MiuixSheetContentLayout.kt

`com.aritxonly.teakui.modal.sheet` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt)

### BottomSheetDefaults

```kotlin
object BottomSheetDefaults
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L931)

### BottomSheetDefaults.backgroundColor

The default background color of the bottom sheet.

```kotlin
@Composable
fun backgroundColor()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L937)

### BottomSheetDefaults.dragHandleColor

The default color of the drag handle.

```kotlin
@Composable
fun dragHandleColor()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L943)

### BottomSheetDefaults.cornerRadius

The default corner radius of the bottom sheet.

```kotlin
val cornerRadius
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L948)

### BottomSheetDefaults.maxWidth

The default maximum width of the bottom sheet.

```kotlin
val maxWidth
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L953)

### BottomSheetDefaults.outsideMargin

The default margin outside the bottom sheet.

```kotlin
val outsideMargin
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L958)

### BottomSheetDefaults.insideMargin

The default margin inside the bottom sheet.

```kotlin
val insideMargin
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/modal/sheet/MiuixSheetContentLayout.kt#L963)
