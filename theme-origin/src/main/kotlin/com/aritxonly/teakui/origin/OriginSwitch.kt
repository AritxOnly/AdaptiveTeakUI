package com.aritxonly.teakui.origin

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun OriginSwitch(checked: Boolean, change: ((Boolean) -> Unit)?, modifier: Modifier = Modifier) {
    val transition = updateTransition(checked, label = "Origin switch")
    val travel by transition.animateFloat(
        transitionSpec = { spring(dampingRatio = .79f, stiffness = 530f) }, label = "Thumb position",
    ) { if (it) 1f else 0f }
    val shape by transition.animateFloat(
        transitionSpec = { tween(180, easing = FastOutSlowInEasing) }, label = "Track and thumb",
    ) { if (it) 1f else 0f }
    val tint by transition.animateFloat(transitionSpec = { tween(245) }, label = "Ring color") { if (it) 1f else 0f }

    val colors = MiuixTheme.colorScheme
    val dark = colors.background.luminance() < .4f
    val ring = lerp(if (dark) Color(0xFF77777B) else Color(0xFFCCCCCC), colors.primary, tint)
    val trackEdge = if (dark) Color(0xFF525256) else Color(0xFFECECEC)
    val thumb = (22 + 4 * shape).dp
    val gesture = if (change == null) Modifier else Modifier.toggleable(checked, role = Role.Switch, onValueChange = change)
    Box(modifier.then(gesture).sizeIn(minWidth = 48.dp, minHeight = if (change == null) 28.dp else 48.dp),
        contentAlignment = Alignment.Center) {
        Box(Modifier.size(46.dp, 28.dp), contentAlignment = Alignment.CenterStart) {
            Spacer(Modifier.padding(start = 2.dp * shape, end = 3.dp * shape)
                .fillMaxWidth().height((22 - 8 * shape).dp)
                .background(colors.primary.copy(alpha = .21f * tint), OriginCapsule)
                .border(2.4.dp, trackEdge.copy(alpha = 1f - tint), OriginCapsule))
            Spacer(Modifier.offset(x = (46.dp - thumb) * travel).size(thumb)
                .dropShadow(CircleShape, Shadow(3.dp, colors.primary.copy(alpha = .22f * tint),
                    offset = DpOffset(1.dp, 1.5.dp)))
                .background(if (dark) colors.surfaceContainer else Color.White, CircleShape)
                .border((3 + .55f * shape).dp, ring, CircleShape))
        }
    }
}
