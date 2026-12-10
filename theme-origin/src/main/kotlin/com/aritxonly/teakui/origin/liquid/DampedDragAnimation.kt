// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.MutatorMutex
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.sin
import kotlin.time.Clock
import kotlinx.coroutines.android.awaitFrame

internal class DampedDragAnimation(
    private val animationScope: CoroutineScope,
    val initialValue: Float,
    val valueRange: ClosedRange<Float>,
    val visibilityThreshold: Float,
    val initialScale: Float,
    val pressedScale: Float,
    val onDragStarted: DampedDragAnimation.(position: Offset) -> Unit,
    val onDragStopped: DampedDragAnimation.(cancelled: Boolean) -> Unit,
    val onDrag: DampedDragAnimation.(size: IntSize, dragAmount: Offset) -> Unit,
) {

    private val valueAnimationSpec =
        spring(1f, 1000f, visibilityThreshold)
    private val tapAnimationSpec = spring(0.78f, 340f, visibilityThreshold)
    private val velocityAnimationSpec =
        spring(0.5f, 300f, visibilityThreshold * 10f)
    private val pressProgressAnimationSpec =
        spring(1f, 1000f, 0.001f)
    private val scaleXAnimationSpec =
        spring(0.6f, 250f, 0.001f)
    private val scaleYAnimationSpec =
        spring(0.7f, 250f, 0.001f)

    private val valueAnimation =
        Animatable(initialValue, visibilityThreshold)
    private val velocityAnimation =
        Animatable(0f, 5f)
    private val pressProgressAnimation =
        Animatable(0f, 0.001f)
    private val scaleXAnimation =
        Animatable(initialScale, 0.001f)
    private val scaleYAnimation =
        Animatable(initialScale, 0.001f)

    private val mutatorMutex = MutatorMutex()

    private val velocityTracker = VelocityTracker()

    val value: Float get() = valueAnimation.value
    val progress: Float get() = (value - valueRange.start) / (valueRange.endInclusive - valueRange.start).coerceAtLeast(1f)
    val targetValue: Float get() = valueAnimation.targetValue
    val pressProgress: Float get() = pressProgressAnimation.value
    val scaleX: Float get() = scaleXAnimation.value
    val scaleY: Float get() = scaleYAnimation.value
    val velocity: Float get() = velocityAnimation.value

    private var tapTravel by mutableStateOf<Pair<Float, Float>?>(null)
    val tapDeformation: Float
        get() {
            val travel = tapTravel ?: return 0f
            val fraction = ((value - travel.first) / (travel.second - travel.first)).coerceIn(0f, 1f)
            return sin(Math.PI * fraction).toFloat()
        }

    val modifier: Modifier = Modifier.pointerInput(this) {
        var hold: Job? = null
        var horizontalDrag = 0f
        var dragging = false
        val longPressTime = viewConfiguration.longPressTimeoutMillis
        val dragThreshold = viewConfiguration.touchSlop
        fun endDrag(cancelled: Boolean) {
            hold?.cancel()
            onDragStopped(cancelled)
        }
        try {
            inspectDragGestures(
                onDragStart = { down ->
                    horizontalDrag = 0f
                    dragging = false
                    onDragStarted(down.position)
                    hold = animationScope.launch {
                        delay(longPressTime)
                        press()
                    }
                },
                onDragEnd = { endDrag(false) },
                onDragCancel = { endDrag(true) },
            ) { _, dragAmount ->
                if (dragging) {
                    onDrag(size, dragAmount)
                } else {
                    horizontalDrag += dragAmount.x
                    if (abs(horizontalDrag) > dragThreshold) {
                        hold?.cancel()
                        if (pressProgress == 0f) press()
                        dragging = true
                        onDrag(size, Offset(horizontalDrag, dragAmount.y))
                    }
                }
            }
        } finally {
            hold?.cancel()
        }
    }

    fun press() {
        tapTravel = null
        velocityTracker.resetTracking()
        animationScope.launch {
            launch { pressProgressAnimation.animateTo(1f, pressProgressAnimationSpec) }
            launch { scaleXAnimation.animateTo(pressedScale, scaleXAnimationSpec) }
            launch { scaleYAnimation.animateTo(pressedScale, scaleYAnimationSpec) }
        }
    }

    fun release() {
        animationScope.launch {
            awaitFrame()
            if (value != targetValue) {
                val threshold = ((valueRange.endInclusive - valueRange.start) * 0.025f)
                    .coerceAtLeast(visibilityThreshold)
                snapshotFlow { valueAnimation.value }
                    .filter { abs(it - valueAnimation.targetValue) < threshold }
                    .first()
            }
            launch { pressProgressAnimation.animateTo(0f, pressProgressAnimationSpec) }
            launch { scaleXAnimation.animateTo(initialScale, scaleXAnimationSpec) }
            launch { scaleYAnimation.animateTo(initialScale, scaleYAnimationSpec) }
        }
    }

    fun updateValue(value: Float) {
        val targetValue = value.coerceIn(valueRange)
        animationScope.launch {
            launch { valueAnimation.animateTo(targetValue, valueAnimationSpec) { updateVelocity() } }
        }
    }

    fun animateToValue(value: Float) {
        animationScope.launch {
            mutatorMutex.mutate {
                val targetValue = value.coerceIn(valueRange)
                launch { valueAnimation.animateTo(targetValue, valueAnimationSpec) }
                if (velocity != 0f) {
                    launch { velocityAnimation.animateTo(0f, velocityAnimationSpec) }
                }
                release()
            }
        }
    }

    /** 点击复用原位置动画，只随行程改变宽高，不触发按压折射。 */
    fun animateTapTo(value: Float) {
        val destination = value.coerceIn(valueRange)
        animationScope.launch {
            mutatorMutex.mutate {
                val start = valueAnimation.value
                if (abs(destination - start) <= visibilityThreshold) return@mutate
                tapTravel = start to destination
                try {
                    valueAnimation.animateTo(destination, tapAnimationSpec)
                } finally {
                    tapTravel = null
                }
            }
        }
    }

    private fun updateVelocity() {
        velocityTracker.addPosition(
            Clock.System.now().toEpochMilliseconds(),
            Offset(value, 0f)
        )
        val targetVelocity = velocityTracker.calculateVelocity().x / (valueRange.endInclusive - valueRange.start).coerceAtLeast(1f)
        animationScope.launch { velocityAnimation.animateTo(targetVelocity, velocityAnimationSpec) }
    }
}
