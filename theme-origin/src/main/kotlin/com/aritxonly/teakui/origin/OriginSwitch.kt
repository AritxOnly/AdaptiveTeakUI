package com.aritxonly.teakui.origin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

private val TrackWidth = 46.dp
private val TravelDistance = 22.dp

@Composable
internal fun OriginSwitch(
    checked: Boolean,
    change: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    handleClick: Boolean = true,
) {
    val motion = remember { OriginSwitchMotion(checked) }
    val currentChecked by rememberUpdatedState(checked)
    val currentChange by rememberUpdatedState(change)
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f
    LaunchedEffect(checked, motion.isDragging, motion.settleRevision) {
        if (!motion.isDragging) motion.settle(checked)
    }

    // 设置行接管点击和无障碍语义，滑动仍由开关本身处理。
    val click = if (handleClick) {
        Modifier.toggleable(checked, enabled = enabled, role = Role.Switch, onValueChange = change)
    } else Modifier
    val drag = if (enabled) Modifier.pointerInput(direction) {
        val distance = TravelDistance.toPx()
        try {
            detectHorizontalDragGestures(
                onDragStart = { motion.beginDrag() },
                onDragEnd = {
                    val target = motion.endDrag()
                    if (target != currentChecked) currentChange(target)
                },
                onDragCancel = { motion.cancelDrag() },
            ) { _, delta ->
                motion.dragBy(direction * delta / distance)
            }
        } finally {
            motion.cancelDrag()
        }
    } else Modifier
    val travel = motion.travel
    val shape = motion.shape
    val tint = motion.tint

    val colors = MiuixTheme.colorScheme
    val dark = colors.background.luminance() < .4f
    val ring = lerp(if (dark) Color(0xFF77777B) else Color(0xFFCCCCCC), colors.primary, tint)
    val trackEdge = if (dark) Color(0xFF525256) else Color(0xFFECECEC)
    val thumb = (22 + 4 * shape).dp
    Box(modifier.then(click).then(drag).sizeIn(minWidth = 48.dp, minHeight = if (handleClick) 48.dp else 28.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.size(TrackWidth, 28.dp), contentAlignment = Alignment.CenterStart) {
            Spacer(Modifier.padding(start = 2.dp * shape, end = 3.dp * shape)
                .fillMaxWidth().height((22 - 8 * shape).dp)
                .background(colors.primary.copy(alpha = .21f * tint), OriginCapsule)
                .border(2.4.dp, trackEdge.copy(alpha = 1f - tint), OriginCapsule))
            Spacer(Modifier.offset(x = (TrackWidth - thumb) * travel).size(thumb)
                .dropShadow(CircleShape, Shadow(3.dp, colors.primary.copy(alpha = .22f * tint),
                    offset = DpOffset(1.dp, 1.5.dp)))
                .background(if (dark) colors.surfaceContainer else Color.White, CircleShape)
                .border((3 + .55f * shape).dp, ring, CircleShape))
        }
    }
}
