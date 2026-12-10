// Adapted from Kyant0/AndroidLiquidGlass, Apache-2.0. See theme-origin/NOTICE.md.
package com.aritxonly.teakui.origin.liquid

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs

/** 按下、跟手和归位共用一个位置；再次按下直接接住正在移动的透镜。 */
internal class DampedDragAnimation(private val scope: CoroutineScope, initial: Float) {
    private val position = Animatable(initial)
    private val lift = Animatable(0f)
    private var movement: Job? = null
    private var lifting: Job? = null
    var targetValue = initial
        private set
    val value get() = position.value
    val pressProgress get() = lift.value

    // 位移速度只拉伸水平方向。横向跨多个标签时，透镜会短暂覆盖相邻两个图标。
    val scaleX get() = 1f + .17f * lift.value + (abs(position.velocity) * .026f).coerceAtMost(.30f)
    val scaleY get() = 1f + .13f * lift.value

    fun press() {
        movement?.cancel()
        targetValue = value
        setLift(1f)
    }

    fun follow(target: Float) {
        movement?.cancel()
        targetValue = target
        movement = scope.launch(start = CoroutineStart.UNDISPATCHED) {
            position.animateTo(target, spring(dampingRatio = 1f, stiffness = 1900f, visibilityThreshold = .001f))
        }
    }

    fun settle(target: Float) {
        movement?.cancel()
        targetValue = target
        setLift(1f)
        movement = scope.launch {
            position.animateTo(target, spring(dampingRatio = .88f, stiffness = 450f, visibilityThreshold = .005f))
            setLift(0f)
        }
    }

    private fun setLift(target: Float) {
        lifting?.cancel()
        lifting = scope.launch {
            lift.animateTo(target, spring(dampingRatio = .9f, stiffness = if (target == 1f) 1000f else 550f))
        }
    }
}
