// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.MutatorMutex
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.job
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.time.Clock
import kotlinx.coroutines.android.awaitFrame

internal class DampedDragAnimation(
    private val animationScope: CoroutineScope,
    val initialValue: Float,
    val valueRange: ClosedRange<Float>,
    val visibilityThreshold: Float,
    val initialScale: Float,
    val pressedScale: Float,
    val onTap: (position: Offset, lensPosition: Float) -> Unit,
    val onDragStopped: DampedDragAnimation.(cancelled: Boolean) -> Unit,
    val onDrag: DampedDragAnimation.(size: IntSize, dragAmount: Offset) -> Unit,
) {

    private val valueAnimationSpec =
        spring(1f, 1000f, visibilityThreshold)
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

    private val tapCompression = Animatable(0f, 0.001f)
    private val tapTravelSpec = spring(dampingRatio = .76f, stiffness = 420f, visibilityThreshold = visibilityThreshold)
    private var activeTap: Job? = null
    private var dragDestination: Float? = null

    private val mutatorMutex = MutatorMutex()

    private val velocityTracker = VelocityTracker()

    val value: Float get() = valueAnimation.value
    val progress: Float get() = (value - valueRange.start) / (valueRange.endInclusive - valueRange.start).coerceAtLeast(1f)
    val targetValue: Float get() = valueAnimation.targetValue
    val pressProgress: Float get() = pressProgressAnimation.value
    val scaleX: Float get() = scaleXAnimation.value
    val scaleY: Float get() = scaleYAnimation.value
    val velocity: Float get() = velocityAnimation.value
    val tapRefraction: Float get() = .32f * tapCompression.value.coerceIn(0f, 1f)
    val tapShrink: Float get() = tapCompression.value
    val tapVelocity: Float get() = if (tapCompression.value > 0f) valueAnimation.velocity else 0f

    val modifier: Modifier = Modifier.pointerInput(this) {
        var downPosition = Offset.Zero
        var downLensPosition = initialValue
        var movement = Offset.Zero
        var dragging = false
        inspectDragGestures(
            onDragStart = { down ->
                downPosition = down.position
                downLensPosition = value
                movement = Offset.Zero
                dragging = false
                press()
            },
            onDragEnd = {
                if (dragging) onDragStopped(false) else onTap(downPosition, downLensPosition)
                release()
            },
            onDragCancel = {
                if (dragging) onDragStopped(true)
                release()
            }
        ) { _, dragAmount ->
            if (dragging) {
                onDrag(size, dragAmount)
            } else {
                movement += dragAmount
                if (movement.getDistance() >= viewConfiguration.touchSlop) {
                    dragging = true
                    activeTap?.cancel()
                    dragDestination = null
                    animationScope.launch { tapCompression.snapTo(0f) }
                    onDrag(size, movement)
                }
            }
        }
    }

    fun press() {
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
                val threshold = (valueRange.endInclusive - valueRange.start) * 0.025f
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

    fun settleDragAt(value: Float) {
        val targetValue = value.coerceIn(valueRange)
        dragDestination = targetValue
        animationScope.launch {
            mutatorMutex.mutate {
                press()
                launch { valueAnimation.animateTo(targetValue, valueAnimationSpec) }
                if (velocity != 0f) {
                    launch { velocityAnimation.animateTo(0f, velocityAnimationSpec) }
                }
                release()
            }
        }
    }

    suspend fun selectTab(value: Float) {
        val target = value.coerceIn(valueRange)
        if (dragDestination == target) return
        if (this.value == target && !valueAnimation.isRunning) {
            if (tapCompression.value != 0f) tapCompression.animateTo(0f, spring(.82f, 240f))
            return
        }

        // 轻触时先收紧透镜，再让位移弹簧带动横向拉伸。长按跟手的比例由 ALG 自己控制。
        val tap = currentCoroutineContext().job
        activeTap = tap
        dragDestination = null
        try {
            tapCompression.animateTo(1f, tween(durationMillis = 65, easing = FastOutSlowInEasing))
            coroutineScope {
                launch { tapCompression.animateTo(0f, spring(.82f, 240f)) }
                valueAnimation.animateTo(target, tapTravelSpec)
            }
        } finally {
            if (activeTap == tap) activeTap = null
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
