# AdaptiveTeakUI API 参考

按用途查找通用 Android Compose 接口和主题适配接口。各页列出 Kotlin 声明、重载、默认参数和源码位置。类型由 Kotlin 推断时，声明摘录保留源码写法；继承的接口成员可在定义它的类型下查找。主题实现和编译检查器放在适配页，第三方原生图库入口在图标页。

| 功能 | 主要入口 |
| --- | --- |
| [主题与设计令牌](theme.md) | `TeakUITheme`、`TeakTheme`、`ThemeMode`、`TeakUI` |
| [页面、滚动与顶栏](page.md) | `TeakPage`、`TeakListPage`、`TeakTopBar`、`TeakRootPage` |
| [导航、底栏与分段](navigation.md) | `TeakNavigationScaffold`、`AdaptiveDock`、`TeakHeaderSegments`、`TeakSegmentedBar` |
| [设置、表单与基础控件](settings-controls.md) | `TeakSettingsPage`、`section`、`TeakForm`、`TeakButton` |
| [玻璃材质、绘制与内容容器](material.md) | `systemMaterial`、`ProgressiveTopBarMaterial`、`TeakContainer` |
| [弹窗、面板与浮层](overlays.md) | `TeakAlert`、`TeakSheet`、`TeakActionSheet`、`TeakWindowDialog` |
| [图标与资源](icons.md) | `TeakIcons`、`AppGlyph`、`resourceFrom`、`scale`、[全量 Lucide](icons/README.md) |
| [交互、动画与加载占位](motion.md) | 按压反馈、粒子、占位、页面切换与一镜到底 |
| [搜索栏与转场](search.md) | `TeakSearchDock`、搜索背景和转场 |
| [主题适配 SPI 与平台实现](theme-adapters.md) | `ThemeAdapter`、`PageMaterialRenderer`、`TopBarRenderer`、分段编译检查器 |

首次使用见[接入指南](../docs/getting-started.md)。已有项目可从[迁移指南](../docs/migration.md)开始。
