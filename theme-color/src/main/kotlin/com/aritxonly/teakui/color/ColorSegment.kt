package com.aritxonly.teakui.color

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.ThemeImplementation
import com.aritxonly.teakui.adapter.segment.ChannelSegmentContent
import com.aritxonly.teakui.adapter.segment.ChannelSegmentStyle
import com.aritxonly.teakui.adapter.segment.LocalSegmentPalette
import io.github.suqi8.coui.kmp.basic.FloatingToolbarDefaults
import io.github.suqi8.coui.kmp.basic.SegmentButton
import io.github.suqi8.coui.kmp.basic.SegmentButtonDefaults
import io.github.suqi8.coui.kmp.effect.LocalCOUIMaterialEffectEnabled
import io.github.suqi8.coui.kmp.effect.LocalMaterialBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.squircle.SquircleShape
import io.github.suqi8.coui.kmp.squircle.isSquircleEnabled
import io.github.suqi8.coui.kmp.theme.COUIRoundCorner
import io.github.suqi8.coui.kmp.theme.COUITheme

// 与 COUI SegmentButton 的原生轨道和滑块共用软胶囊轮廓，裁切和投影随实际尺寸生成。
private val ColorSegmentCapsule = SquircleShape(COUIRoundCorner.Full, COUIRoundCorner.CapsuleWeight)

@OptIn(ThemeImplementation::class)
@Composable
internal fun ColorSegment(labels: List<String>, selected: Int, select: (Int) -> Unit,
    modifier: Modifier, material: Boolean, position: State<Float>?, overflowSlots: Int?) {
    val capsule = if (isSquircleEnabled()) ColorSegmentCapsule else CircleShape
    val selection = LocalSegmentPalette.current?.selection(position != null, overflowSlots != null)
    val colors = if (selection == null) SegmentButtonDefaults.segmentButtonColors()
        else SegmentButtonDefaults.segmentButtonColors(
            indicatorColor = selection.indicator,
            selectedTextColor = selection.label,
        )
    if (overflowSlots == null) {
        val provider = LocalMaterialBackdrop.current
        val spec = FloatingToolbarDefaults.backdropSpec(COUITheme.colorScheme.isDark)
        // 轨道与两侧工具取同一份底色；高光、滑块和触点光由原生 Segment 自行绘制一次。
        val trackProvider = remember(provider, spec, capsule) {
            provider?.let { source -> MaterialBackdropProvider { _, _ -> source.materialBackdrop(spec, capsule) } }
        }
        val layout = if (material) modifier.then(ColorMaterial.systemMaterialShadow(capsule)) else modifier
        CompositionLocalProvider(LocalMaterialBackdrop provides trackProvider) {
            SegmentButton(labels, selected, select, layout, responsiveWidthEnabled = false,
                materialEffect = material && LocalCOUIMaterialEffectEnabled.current,
                colors = if (material) colors.copy(backgroundColor = FloatingToolbarDefaults.defaultColor()) else colors)
        }
        return
    }
    val track = if (material) colorSystemMaterial(capsule).colorSegmentTouchLight(capsule)
        else Modifier.background(colors.backgroundColor, capsule)
    val style = ChannelSegmentStyle(colors.selectedTextColor, colors.unselectedTextColor,
        Modifier.colorSegmentIndicatorShadow(capsule, colors.indicatorShadowColor,
            colors.indicatorShadowEndColor, schemeIsDark = COUITheme.colorScheme.isDark)
            .background(colors.indicatorColor, capsule)
            .then(if (material) Modifier.colorSegmentIndicatorEdge(capsule) else Modifier))
    BoxWithConstraints(modifier, contentAlignment = Alignment.Center) {
        val slotWidth = minOf(64.dp, ((maxWidth - 8.dp) / overflowSlots).coerceAtLeast(1.dp))
        Box(Modifier.height(40.dp).then(track).clip(capsule).padding(4.dp)) {
            ChannelSegmentContent(labels, selected, select, slotWidth, position, overflowSlots, style)
        }
    }
}
