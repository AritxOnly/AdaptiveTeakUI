@file:OptIn(com.aritxonly.teakui.adapter.ThemeImplementation::class)

package com.aritxonly.teakui.catalog

import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.TeakForm
import com.aritxonly.teakui.TeakSearchDock
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.adapter.LocalThemeAdapter
import com.aritxonly.teakui.adapter.ProgressiveTopBarLayers
import com.aritxonly.teakui.adapter.TeakPageMaterialSource
import com.aritxonly.teakui.adapter.ThemeAdapter
import com.aritxonly.teakui.material.LocalTeakBackdrop
import com.aritxonly.teakui.chrome.*
import com.aritxonly.teakui.settings.TeakSettingsGroupCard
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class ThemeAdapterDispatchTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun settingsPageUsesTheProvidedRendererForItsBarGroupAndSearch() {
        val mode = mutableStateOf(ThemeMode.Hyper)
        val events = mutableListOf<String>()
        rule.runOnUiThread {
            rule.activity.setContent {
                key(mode.value) {
                    TeakUITheme(mode.value) {
                        val base = LocalThemeAdapter.current
                        val replacement = remember(base) { SettingsTestAdapter(base) }
                        CompositionLocalProvider(LocalThemeAdapter provides replacement) {
                            SettingsPage { events += it }
                        }
                    }
                }
            }
        }
        val appearanceInGroup = hasText("外观与显示") and hasAnyAncestor(hasTestTag("groupSurface")) and
            hasAnyAncestor(hasTestTag("groupRows:2"))
        for (theme in listOf(ThemeMode.Hyper, ThemeMode.Color)) {
            rule.runOnIdle {
                events.clear()
                mode.value = theme
            }
            rule.onNodeWithTag("capture").assertExists()
            rule.onNodeWithTag("groupSurface").assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "page/record"))
            rule.onNodeWithTag("searchDock").assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "page/overlay"))
            rule.onNodeWithTag("progressiveBackground").assertExists()
            rule.onNode(hasText("返回设置") and hasAnyAncestor(hasTestTag("progressiveForeground"))).performClick()
            rule.onNode(appearanceInGroup).performClick()
            rule.onNodeWithTag("searchDock").assertTextEquals("搜索设置").performClick()
            rule.onNodeWithTag("searchHint").assertTextEquals("搜索全部设置")
            rule.onNodeWithTag("searchInput").performClick()
            rule.onNodeWithTag("searchInput").performTextReplacement("夜间")
            rule.onNodeWithTag("searchInput").assertTextContains("夜间").performImeAction()
            rule.runOnIdle { assertEquals(listOf("返回", "外观", "激活", "搜索夜间"), events) }
        }
    }
}

@Composable
private fun SettingsPage(onEvent: (String) -> Unit) {
    var active by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    TeakRootPage(
        bar = TeakRootBar("设置", onBack = { onEvent("返回") }),
        transition = TeakRootTransition(),
        pageState = rememberTeakPageScrollState(),
        overlays = TeakRootOverlays(content = {
            TeakPageMaterialFrom(LocalTeakBackdrop.current) {
                TeakSearchDock(query, active, "搜索设置", onActivate = { active = true; onEvent("激活") },
                    onQueryChange = { query = it }, modifier = Modifier.align(Alignment.BottomCenter),
                    activePlaceholder = "搜索全部设置", onSearch = { onEvent("搜索" + it) })
            }
        }),
    ) {
        TeakSettingsGroupCard(modifier = Modifier.padding(top = 80.dp)) {
            item("appearance") { TeakForm.Link("外观与显示") { onEvent("外观") } }
            item("player") { TeakForm.Link("播放器") { onEvent("播放器") } }
        }
    }
}

private val LocalMaterialStage = staticCompositionLocalOf { "" }

private object ProbeTopBarLayers : ProgressiveTopBarLayers {
    override fun targetProgress(scrollProgress: Float?) = 1f
    @Composable override fun Background(progress: State<Float>, modifier: Modifier) =
        Box(modifier.testTag("progressiveBackground"))
    @Composable override fun Foreground(content: @Composable () -> Unit) {
        Box(Modifier.testTag("progressiveForeground")) { content() }
    }
}

private class SettingsTestAdapter(private val base: ThemeAdapter) : ThemeAdapter by base {
    @Composable override fun progressiveTopBarLayers() = ProbeTopBarLayers

    @Composable override fun ProvidePageMaterial(source: TeakPageMaterialSource?, blurEnabled: Boolean, content: @Composable () -> Unit) {
        base.ProvidePageMaterial(source, blurEnabled) { CompositionLocalProvider(LocalMaterialStage provides "page", content = content) }
    }

    @Composable override fun RecordPageMaterial(content: @Composable () -> Unit) {
        base.RecordPageMaterial {
            CompositionLocalProvider(LocalMaterialStage provides LocalMaterialStage.current + "/record", content = content)
        }
    }

    @Composable override fun capturePageMaterial(modifier: Modifier): Modifier = base.capturePageMaterial(modifier).testTag("capture")

    @Composable override fun ProvideMaterialSource(source: TeakPageMaterialSource?, content: @Composable () -> Unit) {
        base.ProvideMaterialSource(source) {
            CompositionLocalProvider(LocalMaterialStage provides LocalMaterialStage.current + "/overlay", content = content)
        }
    }

    @Composable
    override fun TopBar(bar: TeakRootBar, pageState: TeakPageScrollState, transition: TeakRootTransition, modifier: Modifier) {
        ProgressiveTopBarMaterial(modifier = modifier) {
            BasicText("返回" + bar.title, Modifier.clickable(onClick = bar.onBack))
        }
    }

    @Composable
    override fun PreferenceSurface(modifier: Modifier, containerAlpha: Float, content: @Composable ColumnScope.() -> Unit) {
        val stage = LocalMaterialStage.current
        Column(modifier.testTag("groupSurface").semantics { stateDescription = stage }, content = content)
    }

    @Composable
    override fun PreferenceRows(rows: List<Pair<Any, @Composable () -> Unit>>) {
        Column(Modifier.testTag("groupRows:" + rows.size)) {
            rows.forEach { (id, row) -> key(id) { row() } }
        }
    }

    @Composable
    override fun SearchDock(query: String, active: Boolean, hint: String, onActivate: () -> Unit,
        onQueryChange: (String) -> Unit, onSearch: (String) -> Unit, compact: Boolean, modifier: Modifier) {
        if (active) {
            Column(modifier) {
                BasicText(hint, Modifier.testTag("searchHint"))
                BasicTextField(query, onQueryChange, Modifier.testTag("searchInput"), singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onSearch(query) }))
            }
        } else {
            val stage = LocalMaterialStage.current
            BasicText(hint, modifier.testTag("searchDock").semantics { stateDescription = stage }.clickable(onClick = onActivate))
        }
    }
}
