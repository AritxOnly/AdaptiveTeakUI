package com.aritxonly.teakui.origin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.theme.OriginTextStyles
import top.yukonga.miuix.kmp.theme.MiuixTheme
import kotlin.math.abs

@Composable
internal fun OriginSliderRow(title: String, valueText: String, enabled: Boolean, control: @Composable () -> Unit) {
    val colors = MiuixTheme.colorScheme
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
        Row(Modifier.fillMaxWidth().alpha(if (enabled) 1f else .32f).padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text(title, Modifier.weight(1f), style = OriginTextStyles.body, color = colors.onBackground)
            Text(valueText, style = OriginTextStyles.summary, color = colors.onBackgroundVariant)
        }
        control()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun OriginSlider(value: Float, change: (Float) -> Unit, modifier: Modifier,
    range: ClosedFloatingPointRange<Float>, enabled: Boolean, steps: Int = 0, keyPoints: List<Float> = emptyList(),
    magnetThreshold: Float = 0f, finished: (() -> Unit)? = null) {
    val colors = MiuixTheme.colorScheme
    val accent = colors.primary
    val dark = colors.background.luminance() < .4f
    Slider(value = value, onValueChange = { next ->
        val point = keyPoints.minByOrNull { abs(next - it) }
        val threshold = (range.endInclusive - range.start) * magnetThreshold
        change(if (point != null && abs(point - next) < threshold) point.coerceIn(range) else next)
    }, valueRange = range, steps = steps, onValueChangeFinished = finished, enabled = enabled,
        modifier = modifier.heightIn(min = 48.dp).alpha(if (enabled) 1f else .32f),
        thumb = {
            Spacer(Modifier.size(19.dp)
                .dropShadow(CircleShape, Shadow(2.dp, accent.copy(alpha = .26f), offset = DpOffset(0.dp, 1.dp)))
                .background(if (dark) colors.surfaceContainer else Color.White, CircleShape)
                .border(3.dp, accent, CircleShape))
        }, track = {
            val fraction = ((it.value - range.start) / (range.endInclusive - range.start)).coerceIn(0f, 1f)
            Box(Modifier.fillMaxWidth().height(4.dp).background(colors.onBackground.copy(alpha = if (dark) .15f else .07f), CircleShape)) {
                Spacer(Modifier.fillMaxWidth(fraction).fillMaxHeight().background(accent, CircleShape))
            }
        })
}
