package com.aritxonly.teakui.origin

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

private val ThumbSpring = spring(stiffness = 530f, dampingRatio = .79f, visibilityThreshold = .001f)
private val TrackTween = tween<Float>(180, easing = FastOutSlowInEasing)
private val RingTween = tween<Float>(245)

internal class OriginSwitchMotion(checked: Boolean) {
    private val thumb = Animatable(checked.fraction)
    private val track = Animatable(checked.fraction)
    private val ring = Animatable(checked.fraction)
    private var dragProgress by mutableStateOf<Float?>(null)
    var isDragging by mutableStateOf(false)
        private set
    var settleRevision by mutableIntStateOf(0)
        private set

    val travel: Float get() = dragProgress ?: thumb.value
    val shape: Float get() = dragProgress ?: track.value
    val tint: Float get() = dragProgress ?: ring.value

    fun beginDrag() {
        dragProgress = travel.coerceIn(0f, 1f)
        isDragging = true
    }

    fun dragBy(delta: Float) {
        dragProgress = (travel + delta).coerceIn(0f, 1f)
    }

    fun endDrag(): Boolean {
        val target = travel >= .5f
        cancelDrag()
        return target
    }

    fun cancelDrag() {
        if (!isDragging) return
        isDragging = false
        settleRevision++
    }

    suspend fun settle(checked: Boolean) {
        coroutineScope {
            // 松手后先接续拖动的最后一帧，动画目标始终由外部 checked 决定。
            dragProgress?.let { progress ->
                thumb.snapTo(progress)
                track.snapTo(progress)
                ring.snapTo(progress)
                if (isDragging) return@coroutineScope
                dragProgress = null
            }
            launch { thumb.animateTo(checked.fraction, ThumbSpring) }
            launch { track.animateTo(checked.fraction, TrackTween) }
            launch { ring.animateTo(checked.fraction, RingTween) }
        }
    }
}

private val Boolean.fraction: Float get() = if (this) 1f else 0f
