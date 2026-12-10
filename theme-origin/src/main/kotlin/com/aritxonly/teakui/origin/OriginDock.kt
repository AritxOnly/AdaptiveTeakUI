package com.aritxonly.teakui.origin

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.aritxonly.teakui.AdaptiveDockItem
import com.aritxonly.teakui.LocalAdaptiveDockHeight
import com.aritxonly.teakui.material.*
import kotlin.math.roundToInt
import top.yukonga.miuix.kmp.blur.*
import top.yukonga.miuix.kmp.theme.MiuixTheme

internal fun originTabPosition(x: Float, width: Int, count: Int, rtl: Boolean): Float {
    if (count <= 1 || width <= 0) return 0f
    val physical = (x * count / width - .5f).coerceIn(0f, count - 1f)
    return if (rtl) count - 1f - physical else physical
}

@Composable
internal fun OriginDock(items: List<AdaptiveDockItem>, selected: String, select: (String) -> Unit,
    modifier: Modifier, selectedColor: Color, action: (@Composable () -> Unit)?) {
    if (items.isEmpty()) return
    val index = items.indexOfFirst { it.key == selected }.coerceAtLeast(0)
    val accent = if (selectedColor == Color.Unspecified) MiuixTheme.colorScheme.primary else selectedColor
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        BoxWithConstraints(Modifier.weight(1f, fill = false).widthIn(max = 74.dp * items.size)
            .fillMaxWidth().heightIn(min = LocalAdaptiveDockHeight.current).then(originInteraction())) {
            val plate = rememberLayerBackdrop()
            Box(Modifier.matchParentSize().layerBackdrop(plate).then(originGlass()))
            val slot = (maxWidth - 6.dp).coerceAtLeast(0.dp) / items.size
            val height = (LocalAdaptiveDockHeight.current - 6.dp).coerceAtLeast(44.dp)
            Box(Modifier.padding(3.dp)) { OriginTrack(items, index, select, accent, slot, height, plate) }
        }
        action?.invoke()
    }
}

@Composable
private fun OriginTrack(items: List<AdaptiveDockItem>, index: Int, select: (String) -> Unit,
    accent: Color, slot: Dp, height: Dp, plate: Backdrop) {
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    var drag by remember(items.size) { mutableStateOf<Float?>(null) }
    val currentSelect by rememberUpdatedState(select)
    val position by animateFloatAsState(drag ?: index.toFloat(), spring(dampingRatio = .78f, stiffness = 480f), label = "Origin lens position")
    val active = drag != null || kotlin.math.abs(position - index) > .025f
    val pressure by animateFloatAsState(if (active) 1f else 0f, spring(dampingRatio = .69f), label = "Origin lens pressure")
    val colors = MiuixTheme.colorScheme
    val glyphs = rememberLayerBackdrop()
    val sample = remember(plate, glyphs) { OriginLensBackdrop(plate, glyphs) }
    val recording = rememberGraphicsLayer()
    val gesture = Modifier.pointerInput(items, rtl) {
        try {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                drag = originTabPosition(down.position.x, size.width, items.size, rtl)
                var horizontal = false
                do {
                    val event = awaitPointerEvent()
                    val point = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (point.isConsumed) break
                    val distance = point.position - down.position
                    if (!horizontal && kotlin.math.abs(distance.y) > viewConfiguration.touchSlop &&
                        kotlin.math.abs(distance.y) > kotlin.math.abs(distance.x)) break
                    horizontal = horizontal || kotlin.math.abs(distance.x) > viewConfiguration.touchSlop
                    drag = originTabPosition(point.position.x, size.width, items.size, rtl)
                    if (horizontal) point.consume()
                    if (!point.pressed) {
                        if (horizontal) items[drag!!.roundToInt()].takeIf { it.enabled }?.let { currentSelect(it.key) }
                        break
                    }
                } while (true)
                drag = null
            }
        } finally { drag = null }
    }
    Box(Modifier.fillMaxWidth().height(height).then(gesture).selectableGroup()) {
        Spacer(Modifier.offset { IntOffset((slot.toPx() * position).roundToInt(), 0) }
            .width(slot).fillMaxHeight().background(colors.onBackground.copy(alpha = .085f * (1f - pressure)), OriginCapsule))
        Row(Modifier.fillMaxSize()) {
            items.forEachIndexed { i, item ->
                Box(Modifier.weight(1f).fillMaxHeight().selectable(i == index, enabled = item.enabled, role = Role.Tab,
                    onClick = { select(item.key) }), contentAlignment = Alignment.Center) {
                    DockGlyph(item, if (i == index && !active) accent else colors.onBackground, i == index && !active)
                }
            }
        }
        if (pressure > .005f) {
            // 独立录制着色图标层。折射只读取这一层，不能读回正在移动的透镜。
            Row(Modifier.matchParentSize().clearAndSetSemantics {}.drawWithContent {
                recording.record { this@drawWithContent.drawContent() }
            }.layerBackdrop(glyphs)) {
                items.forEach { item ->
                    Box(Modifier.weight(1f).fillMaxHeight().graphicsLayer { scaleX = 1.14f; scaleY = scaleX },
                        contentAlignment = Alignment.Center) { DockGlyph(item, accent, true) }
                }
            }
            MovingLens(sample, Modifier.offset { IntOffset((slot.toPx() * position).roundToInt(), 0) }
                .width(slot).fillMaxHeight().graphicsLayer { alpha = pressure; scaleX = 1f + .07f * pressure
                    scaleY = 1f + .055f * pressure })
        }
    }
}

private val TabLens = GlassMaterialRecipe(
    refraction = GlassRefractionSpec(height = 9.dp, amount = 11.dp, depthEffect = .7f, chromaticAberration = .18.dp),
    edgeOptics = GlassEdgeOpticsSpec(rimWidth = 1.2.dp, highlightAlpha = 1f, darkHighlightMultiplier = .7f),
    layering = GlassLayeringSpec(postRefractionBlurRadius = .18.dp),
)

@Composable
private fun MovingLens(sample: Backdrop, modifier: Modifier) {
    val spec = LocalTeakMaterialSpec.current
    val dark = MiuixTheme.colorScheme.background.luminance() < .4f
    val optics = remember(spec) { spec.copy(useOfficialMiuixGlass = false, blurRadius = .3f, blurRadiusX = null,
        blurRadiusY = null, noiseCoefficient = 0f, blurBrightness = 0f, blurContrast = 1f, blurSaturation = 1f) }
    val recipe = remember(spec.fineTuning.refractionEnabled) {
        TabLens.copy(refraction = TabLens.refraction.copy(enabled = spec.fineTuning.refractionEnabled))
    }
    if (spec.textureBlurEnabled) {
        Spacer(modifier.clip(OriginCapsule).teakGlassMaterial(optics, sample, OriginCapsule, Color.Transparent,
            isDark = dark, recipe = recipe).then(originRim(dark)))
    } else Spacer(modifier.background(MiuixTheme.colorScheme.primary.copy(alpha = .15f), OriginCapsule))
}

@Composable
private fun DockGlyph(item: AdaptiveDockItem, color: Color, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Box {
            Icon(if (selected) item.selectedIcon else item.icon, null, Modifier.size(22.dp * item.iconScale),
                tint = color.copy(alpha = if (item.enabled) 1f else .38f))
            item.badge?.let { label -> Badge(Modifier.align(Alignment.TopEnd)) { if (label.isNotEmpty()) Text(label) } }
        }
        Text(item.label, color = color, fontSize = 10.sp, lineHeight = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1)
    }
}
