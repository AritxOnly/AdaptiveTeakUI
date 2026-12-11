# 设置、表单与基础控件

`TeakSettingsPage` 支持 `section` DSL。已有列表可用 `TeakSettingsGroupCard` 拼入一组设置；其他表单可用 `TeakForm`。应用持有选中值、输入值和回调。带值选择器要求选项值唯一，非空选项中应包含当前值。

[`TeakSettingsPage`](#teaksettingspage) · [`TeakSectionScope`](#teaksectionscope) · [`TeakSettingsGroupCard`](#teaksettingsgroupcard) · [`TeakForm`](#teakform) · [`TeakPlainTextField`](#teakplaintextfield) · [`TeakButton`](#teakbutton)

[返回 API 索引](README.md)

## Components.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt)

### TeakOption

```kotlin
data class TeakOption<T>(val value: T, val label: String)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L12)

### TeakSettingsPage

```kotlin
@Composable
fun TeakSettingsPage(
    title: String,
    onBack: (() -> Unit)? = null,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L45)

```kotlin
@Composable
fun TeakSettingsPage(
    title: String,
    onBack: (() -> Unit)? = null,
    topBarAction: TeakBarAction?,
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L52)

### section

```kotlin
fun LazyListScope.section(title: String, content: TeakSectionScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L59)

### TeakSectionScope

```kotlin
class TeakSectionScope internal constructor()
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L64)

### TeakSectionScope.Toggle

```kotlin
fun Toggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, description: String? = null)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L67)

### TeakSectionScope.Picker

```kotlin
fun <T> Picker(title: String, options: List<TeakOption<T>>, selection: T, onSelect: (T) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L71)

### TeakSectionScope.NavigationRow

```kotlin
fun NavigationRow(title: String, value: String = "", onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L79)

```kotlin
fun NavigationRow(title: String, value: String = "", leading: (@Composable () -> Unit)?, onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L82)

### TeakSectionScope.ActionRow

```kotlin
fun ActionRow(title: String, value: String = "", onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L86)

### TeakSectionScope.Disclosure

```kotlin
fun Disclosure(title: String, expanded: Boolean, onExpandedChange: (Boolean) -> Unit, content: TeakSectionScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L90)

### TeakSectionScope.ValueRow

```kotlin
fun ValueRow(title: String, value: String)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L95)

### TeakSectionScope.TextField

```kotlin
fun TextField(title: String, value: String, onChange: (String) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L99)

### TeakSectionScope.content

```kotlin
fun content(block: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Components.kt#L103)

## Controls.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt)

### TeakButton

```kotlin
@Composable
fun TeakButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L10)

独立按钮复用弹层动作的主题色、文字色与危险操作样式。

```kotlin
@Composable
fun TeakButton(button: PresetButton, modifier: Modifier = Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L15)

### TeakSwitch

```kotlin
@Composable
fun TeakSwitch(checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L19)

### TeakRadioButton

```kotlin
@Composable
fun TeakRadioButton(selected: Boolean, onClick: (() -> Unit)?, modifier: Modifier = Modifier, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L23)

### TeakCheckbox

```kotlin
@Composable
fun TeakCheckbox(checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L27)

### TeakSlider

```kotlin
@Composable
fun TeakSlider(value: Float, onValueChange: (Float) -> Unit, modifier: Modifier = Modifier, range: ClosedFloatingPointRange<Float> = 0f..1f)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L31)

```kotlin
@Composable
fun TeakSlider(value: Float, onValueChange: (Float) -> Unit, enabled: Boolean, modifier: Modifier = Modifier,
    range: ClosedFloatingPointRange<Float> = 0f..1f)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L35)

### TeakTextField

```kotlin
@Composable
fun TeakTextField(title: String, value: String, onValueChange: (String) -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L40)

### TeakLoading

```kotlin
@Composable
fun TeakLoading(modifier: Modifier = Modifier)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L55)

### TeakPullToRefresh

```kotlin
@Composable
fun TeakPullToRefresh(refreshing: Boolean, onRefresh: () -> Unit, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L58)

### TeakOverlayHost

```kotlin
@Composable
fun TeakOverlayHost(content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L62)

```kotlin
@Composable
fun TeakOverlayHost(containerColor: Color, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L65)

### TeakIconButton

```kotlin
@Composable
fun TeakIconButton(onClick: () -> Unit, enabled: Boolean = true, content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L69)

### TeakMenuItem

```kotlin
@Composable
fun TeakMenuItem(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    selected: Boolean = false,
    contentColor: Color? = null,
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/Controls.kt#L73)

## TeakForm.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt)

### TeakForm

可直接嵌入业务卡片和自定义列表的主题控件。

```kotlin
val TeakForm: TeakFormControls
    @OptIn(ThemeImplementation::class)
    @Composable
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L15)

### TeakFormControls

```kotlin
interface TeakFormControls
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L19)

### TeakFormControls.Card

```kotlin
@Composable fun Card(modifier: Modifier, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L20)

### TeakFormControls.GroupCard

```kotlin
@Composable fun GroupCard(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L21)

### TeakFormControls.PreferenceCard

```kotlin
@Composable fun PreferenceCard(modifier: Modifier, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L22)

### TeakFormControls.PreferenceSurface

```kotlin
@Composable fun PreferenceSurface(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L23)

### TeakFormControls.NavigationPreference

```kotlin
@Composable fun NavigationPreference(title: String, selected: Boolean, modifier: Modifier, summary: String?, startAction: (@Composable () -> Unit)?, onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L24)

### TeakFormControls.ControlRow

```kotlin
@Composable fun ControlRow(title: String, enabled: Boolean, controls: @Composable RowScope.() -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L25)

### TeakFormControls.ValueRow

```kotlin
@Composable fun ValueRow(title: String, value: String)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L26)

### TeakFormControls.ActionRow

```kotlin
@Composable fun ActionRow(title: String, trailing: String, color: Color?, leading: (@Composable () -> Unit)?, onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L27)

### TeakFormControls.DropdownRow

```kotlin
@Composable fun DropdownRow(title: String, description: String, options: List<String>, selected: Int,
onSelected: (Int) -> Unit, modifier: Modifier, accentColor: Color?, panelWidth: Dp, closedValue: String?, onOpen: (() -> Unit)?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L28)

### TeakFormControls.RadioControl

```kotlin
@Composable fun RadioControl(selected: Boolean, onClick: (() -> Unit)?, modifier: Modifier, enabled: Boolean)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L30)

### TeakFormControls.CheckboxControl

```kotlin
@Composable fun CheckboxControl(state: ToggleableState, onClick: (() -> Unit)?, modifier: Modifier, enabled: Boolean, uncheckedBackground: Color?)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L31)

### TeakFormControls.PreferenceSlider

```kotlin
@Composable fun PreferenceSlider(title: String, value: Float, valueText: String, valueRange: ClosedFloatingPointRange<Float>,
keyPoints: List<Float>, magnetThreshold: Float, onValueChange: (Float) -> Unit, onValueChangeFinished: () -> Unit, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L32)

### TeakFormControls.PreferenceRows

```kotlin
@Composable fun PreferenceRows(rows: List<Pair<Any, @Composable () -> Unit>>)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L34)

### TeakFormControls.Link

```kotlin
@Composable fun Link(title: String, summary: String? = null, enabled: Boolean = true, onClick: () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L37)

### TeakFormControls.Dropdown

```kotlin
@Composable fun Dropdown(title: String, items: List<String>, selectedIndex: Int, onSelectedIndexChange: (Int) -> Unit, summary: String? = null, enabled: Boolean = true, showValue: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L38)

### TeakFormControls.Toggle

```kotlin
@Composable fun Toggle(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String? = null, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L39)

### TeakFormControls.Check

```kotlin
@Composable fun Check(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, summary: String? = null, enabled: Boolean = true)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L40)

### TeakFormControls.Radio

```kotlin
@Composable fun Radio(title: String, selected: Boolean, onClick: () -> Unit, summary: String? = null)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L41)

### TeakFormControls.Slider

```kotlin
@Composable fun Slider(value: Float, onValueChange: (Float) -> Unit, title: String, valueText: String, valueRange: ClosedFloatingPointRange<Float> = 0f..1f, steps: Int = 0)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L42)

### TeakFormControls.Input

```kotlin
@Composable fun Input(value: String, onValueChange: (String) -> Unit, label: String, enabled: Boolean = true, password: Boolean = false)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakForm.kt#L43)

## TeakPlainTextField.kt

`com.aritxonly.teakui` · [源码](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakPlainTextField.kt)

### LocalTeakFieldInSection

```kotlin
val LocalTeakFieldInSection
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakPlainTextField.kt#L21)

### TeakSectionContent

```kotlin
@Composable
fun TeakSectionContent(content: @Composable () -> Unit)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakPlainTextField.kt#L24)

### TeakPlainTextField

Section 负责绘制整组背景和行间分隔线，独立 Origin 输入框自己绘制焦点线。

```kotlin
@Composable
fun TeakPlainTextField(value: String, onValueChange: (String) -> Unit, label: String,
    modifier: Modifier = Modifier, enabled: Boolean = true, password: Boolean = false,
    singleLine: Boolean = true, minLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = if (password) KeyboardType.Password else KeyboardType.Text),
)
```

[声明位置](../adapter/src/main/kotlin/com/aritxonly/teakui/TeakPlainTextField.kt#L29)

## AdaptivePreference.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt)

### TeakNavigationPreference

页面提供原有图标、选中态和动作，各主题负责整行的触摸与排版。

```kotlin
@Composable
fun TeakNavigationPreference(
    title: String,
    modifier: Modifier = Modifier,
    summary: String? = null,
    startAction: @Composable (() -> Unit)? = null,
    onClick: () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L17)

```kotlin
@Composable
fun TeakNavigationPreference(
    title: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    summary: String? = null,
    startAction: @Composable (() -> Unit)? = null,
    onClick: () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L26)

### TeakSettingsControlRow

正文标题搭配自定义尾部控件，各主题沿用原生设置行的布局。

```kotlin
@Composable
fun TeakSettingsControlRow(title: String, enabled: Boolean, controls: @Composable RowScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L37)

### TeakCheckbox

复选框允许整行接管点击，保留空回调和半选态。

```kotlin
@Composable
fun TeakCheckbox(
    state: ToggleableState,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    uncheckedBackground: Color? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L42)

### TeakPreferenceSlider

拖动时只更新预览，抬手后由页面保存，避免字号变化中断手势。

```kotlin
@Composable
fun TeakPreferenceSlider(
    title: String,
    value: Float,
    valueText: String,
    valueRange: ClosedFloatingPointRange<Float>,
    keyPoints: List<Float>,
    magnetThreshold: Float,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L52)

```kotlin
@Composable
fun TeakPreferenceSlider(title: String, value: Float, valueText: String, valueRange: ClosedFloatingPointRange<Float>,
    keyPoints: List<Float>, magnetThreshold: Float, enabled: Boolean, onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/AdaptivePreference.kt#L64)

## TeakActivityWindows.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakActivityWindows.kt)

### hostActivity

从任意 Context 往上找宿主 Activity；找不到就返回 null。

```kotlin
fun Context.hostActivity(): Activity?
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakActivityWindows.kt#L12)

### matchSystemBars

让 Dialog 窗口的状态栏 / 导航栏图标明暗和宿主页面完全一致。

```kotlin
fun matchSystemBars(dialogWindow: Window?, hostWindow: Window?)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakActivityWindows.kt#L22)

## TeakAdaptiveCard.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakAdaptiveCard.kt)

### TeakPreferenceCard

单行设置入口，Hyper 保留原 22dp 圆角，Color 使用官方卡片。

```kotlin
@Composable
fun TeakPreferenceCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakAdaptiveCard.kt#L10)

### TeakSettingsSectionSurface

设置分组只调整容器 alpha，不改变内部文字和控件。

```kotlin
@Composable
fun TeakSettingsSectionSurface(alpha: Float, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakAdaptiveCard.kt#L15)

## TeakDebugLog.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakDebugLog.kt)

### TeakDebugLog

TeakUI 模块不能直接依赖 App 的日志实现，这里留一个很小的回调口。
App 启动时把 sink 接到 LogCollector，调试包就能把菜单事件写进「日志抓取」。

```kotlin
object TeakDebugLog
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakDebugLog.kt#L7)

### TeakDebugLog.enabled

只有 debug 包会打开；release 里所有埋点直接短路。

```kotlin
@Volatile
var enabled: Boolean
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakDebugLog.kt#L10)

### TeakDebugLog.sink

```kotlin
@Volatile
var sink: ((tag: String, message: String) -> Unit)?
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakDebugLog.kt#L13)

### TeakDebugLog.record

```kotlin
fun record(tag: String, message: String)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakDebugLog.kt#L15)

## TeakSectionSurface.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSectionSurface.kt)

### teakSectionSurface

经典分组原本不裁剪子内容，不能用矩形 clip 替代。

```kotlin
fun Modifier.teakSectionSurface(design: TeakDesign, modernShape: Shape, color: Color): Modifier
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSectionSurface.kt#L11)

## TeakSettings.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt)

### TeakSettingsPage

设置页外壳：滚动大标题 + 返回键进度 + 统一列表间距。

页面内容按 `LazyListScope` 追加；卡片本身用 `TeakSettingsCard`，
行用 `TeakSettingsSwitchRow` / `TeakSettingsDropdownRow` / `TeakSettingsActionRow`。

```kotlin
@Composable
fun TeakSettingsPage(
    title: String,
    modifier: Modifier = Modifier,
    pageState: TeakPageScrollState = com.aritxonly.teakui.chrome.LocalTeakPageScrollState.current,
    subtitle: String? = null,
    contentPadding: PaddingValues = PaddingValues(
        start = TeakUiStyle.design.contentInset(TeakChromeDefaults.ContentHorizontalPadding),
        end = TeakUiStyle.design.contentInset(TeakChromeDefaults.ContentHorizontalPadding),
        top = TeakChromeDefaults.ContentTopPadding,
        bottom = TeakChromeDefaults.ContentBottomPadding,
    ),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    listState: androidx.compose.foundation.lazy.LazyListState = rememberLazyListState(),
    content: LazyListScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L98)

### TeakSettingsCard

设置分组卡片：保持原来的连续曲率圆角卡片，只让内部每一行使用统一行样式。

```kotlin
@Composable
fun TeakSettingsCard(
    title: String? = null,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L157)

```kotlin
@Composable
fun TeakSettingsCard(
    title: String?, containerAlpha: Float, modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L164)

### TeakSettingsSwitchRow

```kotlin
@Composable
fun TeakSettingsSwitchRow(
    title: String,
    description: String = "",
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L194)

### TeakSettingsValueRow

```kotlin
@Composable
fun TeakSettingsValueRow(
    title: String,
    value: String,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L204)

### TeakSettingsActionRow

```kotlin
@Composable
fun TeakSettingsActionRow(
    title: String,
    trailing: String = "",
    color: Color? = null,
    leading: (@Composable () -> Unit)? = null,
    onClick: () -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L210)

### TeakSettingsDropdownRow

点击整行打开当前主题的设置选项菜单。

```kotlin
@Composable
fun TeakSettingsDropdownRow(
    title: String,
    description: String = "",
    options: List<String>,
    selected: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color? = null,
    panelWidth: Dp = if (LocalTeakThemeMode.current == ThemeMode.Origin) 160.dp else 220.dp,

    closedValue: String? = null,

    onOpen: (() -> Unit)? = null,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L220)

Maps stable preference values to the theme's indexed picker, including a retired saved value.

```kotlin
@Composable
fun <T> TeakSettingsDropdownRow(
    title: String,
    options: List<TeakOption<T>>,
    selectedValue: T,
    onValueChange: (T) -> Unit,
    modifier: Modifier = Modifier,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L252)

### TeakSettingsDivider

Optional separator for custom preference sections that manage their own rows.

```kotlin
@Composable
fun TeakSettingsDivider(visible: Boolean = true, onContainer: Boolean = true)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettings.kt#L240)

## TeakSettingsCategoryGlyph.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsCategoryGlyph.kt)

### TeakSettingsCategoryGlyph

分类图标使用行标题提供语义。Color 保留行首的对齐空间，直接以分类色绘制图形。

```kotlin
@Composable
fun TeakSettingsCategoryGlyph(icon: ImageVector, tint: Color, modifier: Modifier = Modifier)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsCategoryGlyph.kt#L20)

## TeakSettingsGroupCard.kt

`com.aritxonly.teakui.settings` · [源码](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsGroupCard.kt)

### TeakPreferenceGroupScope

一项对应一行。稳定键让增删和排序后的设置项保留自己的状态。

```kotlin
class TeakPreferenceGroupScope internal constructor()
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsGroupCard.kt#L9)

### TeakPreferenceGroupScope.item

```kotlin
fun item(key: Any, content: @Composable () -> Unit)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsGroupCard.kt#L12)

### TeakSettingsGroupCard

分组设置卡片。按当前主题绘制卡片、组标题和行间分隔线，透明度只作用于卡片背景。

```kotlin
@Composable
fun TeakSettingsGroupCard(
    title: String? = null,
    modifier: Modifier = Modifier,
    containerAlpha: Float = 1f,
    topSpacing: Dp = Dp.Unspecified,
    content: TeakPreferenceGroupScope.() -> Unit,
)
```

[声明位置](../components/src/main/kotlin/com/aritxonly/teakui/settings/TeakSettingsGroupCard.kt#L19)
