package com.aritxonly.teakui.color

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.adapter.ThemeImplementation
import com.aritxonly.teakui.adapter.segment.ChannelSegmentContent
import com.aritxonly.teakui.adapter.segment.ChannelSegmentStyle
import com.aritxonly.teakui.adapter.segment.LocalSegmentPalette
import io.github.suqi8.coui.kmp.basic.SegmentButton
import io.github.suqi8.coui.kmp.basic.SegmentButtonDefaults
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
    val glassTrack = if (material) colorSystemMaterial(capsule).colorSegmentTouchLight(capsule) else Modifier
    if (overflowSlots == null) {
        // 轨道与搜索胶囊及工具按钮共用系统材质，原生控件负责滑块、标签和交互。
        SegmentButton(labels, selected, select, modifier.then(glassTrack), responsiveWidthEnabled = false,
            colors = if (material) colors.copy(backgroundColor = Color.Transparent) else colors)
        return
    }
    val track = if (material) glassTrack else Modifier.background(colors.backgroundColor, capsule)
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
