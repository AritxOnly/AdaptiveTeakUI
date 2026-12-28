package com.aritxonly.teakui.motion

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.sin
import kotlin.math.sqrt

/** Milliseconds on the animator timeline. Geometry is evaluated from time, never frame count. */
internal object OneTakeMotion {
    const val OPEN = 360L
    const val CLOSE = 560L
    private const val LAND = 360f
    private const val DECAY = 4.6051702f // ln(100)

    private fun remaining(t: Float): Float {
        val w = sqrt(.19f)
        return exp(-.9f * t) * (cos(w * t) + .9f / w * sin(w * t))
    }

    private val openRate = sqrt(247f) * .0011f
    private val distance = 1 - remaining(OPEN * openRate)

    fun expand(ms: Float) = ((1 - remaining(ms.coerceIn(0f, OPEN.toFloat()) * openRate)) / distance)
        .coerceIn(0f, 1f)

    private fun phase(ms: Float): Float {
        val x = ms.coerceAtLeast(0f) / LAND
        return if (x < 1f) x * x * (2 - x) else x
    }

    fun extent(ms: Float) = if (ms >= LAND) 0f else
        remaining(phase(ms) * LAND * .001f * sqrt(305f)).coerceIn(0f, 1f)

    fun center(ms: Float): Float {
        if (ms >= CLOSE) return 0f
        val x = phase(ms)
        val a = x * PI.toFloat()
        val tail = ((CLOSE - ms) / 120f).coerceIn(0f, 1f)
        return (cos(a) + DECAY / PI.toFloat() * sin(a)) * exp(-DECAY * x) * tail * tail * (3 - 2 * tail)
    }

    fun reveal(ms: Float, opening: Boolean): Float {
        val t = (if (opening) ms else phase(ms) * LAND - 100f).coerceAtLeast(0f) * .0664f
        val fade = (1 + t) * exp(-t)
        return if (opening) fade else if (ms >= LAND) 1f else 1 - fade
    }

    fun horizontal(p: Float) = p + .52f * p * p * (1 - p)
    fun width(p: Float) = p * (1 + .14f * (1 - p))
    fun height(p: Float) = p * (1 - .08f * (1 - p))
    fun sampleScale(pixels: Long, lowRam: Boolean): Double {
        require(pixels > 0)
        return sqrt((if (lowRam) 1_500_000.0 else 4_500_000.0) / pixels).coerceAtMost(1.0)
    }
}
