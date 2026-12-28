package com.aritxonly.teakui.motion

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import androidx.activity.BackEventCompat
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.view.doOnPreDraw
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

/** A single destination window. Call on main; the owning Activity releases the capture on destroy. */
class TeakOneTakeTransition internal constructor(
    private val activity: ComponentActivity,
    private val host: FrameLayout,
    image: WindowImage,
) {
    private val page = host.getChildAt(0)
    private var capture: WindowImage? = image
    private var layers: OneTakeLayers? = null
    private var animator: ValueAnimator? = null
    private var size = 0f
    private var thumb = 1f
    private var opened = false
    private var closing = false
    private var dragging = false
    private val waiting = ArrayDeque<() -> Unit>()
    private val location = IntArray(2)
    private val resize = View.OnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
        if (capture != null && !fits()) abandon()
    }
    private val timeout = Runnable { if (!opened && !closing) abandon() }

    val isRunning: Boolean get() = capture != null && (!opened || animator != null || dragging || closing)

    init {
        activity.lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onDestroy(owner: LifecycleOwner) {
                waiting.clear()
                release()
                owner.lifecycle.removeObserver(this)
            }
        })
        host.postDelayed(timeout, 1500)
        host.doOnPreDraw {
            if (capture == null || closing) return@doOnPreDraw
            if (fits() && page.alpha == 1f && page.scaleX == 1f && page.scaleY == 1f &&
                page.translationX == 0f && page.translationY == 0f && page.rotation == 0f) {
                host.addOnLayoutChangeListener(resize)
                runMotion(true)
            } else abandon()
        }
    }

    /** Defer offscreen work only. Dropped if the destination is closed before opening completes. */
    fun afterOpen(action: () -> Unit) {
        if (closing || activity.isDestroyed || activity.isFinishing) return
        if (opened) action() else waiting.addLast(action)
    }

    private fun ready() {
        host.removeCallbacks(timeout)
        opened = true
        while (waiting.isNotEmpty() && !closing) waiting.removeFirst().invoke()
    }

    /** Optional. Register once; later dispatcher callbacks (e.g. dialogs) still take priority. */
    fun bindBack(): OnBackPressedCallback = object : OnBackPressedCallback(true) {
        override fun handleOnBackStarted(backEvent: BackEventCompat) = preview(0f)
        override fun handleOnBackProgressed(backEvent: BackEventCompat) = preview(backEvent.progress)
        override fun handleOnBackCancelled() = cancelPreview()
        override fun handleOnBackPressed() = finish()
    }.also { activity.onBackPressedDispatcher.addCallback(activity, it) }

    /** Drive a custom back gesture with progress from zero to one. */
    fun preview(progress: Float) {
        if (!opened || closing || !progress.isFinite() || !fits()) return
        if (!dragging) stop()
        dragging = true
        size = 1f - .8f * progress.coerceIn(0f, 1f)
        thumb = 0f
        scene().draw(size, size, thumb)
    }

    fun cancelPreview() {
        if (!dragging || closing) return
        dragging = false
        if (fits()) runMotion(true) else abandon()
    }

    /** Commits a return, including a return partway through opening. Idempotent. */
    fun finish() {
        if (closing || activity.isFinishing || activity.isDestroyed) return
        closing = true
        waiting.clear()
        if (!fits() || !activity.hasWindowFocus() || (!opened && animator == null)) {
            abandon()
        } else runMotion(false)
    }

    private fun fits(): Boolean {
        val snapshot = capture ?: return false
        host.getLocationInWindow(location)
        return activity.mayCapture() && host.isAttachedToWindow && page.parent === host &&
            location[0] == 0 && location[1] == 0 && host.width == snapshot.width &&
            host.height == snapshot.height && page.width == host.width && page.height == host.height
    }

    private fun scene() = layers ?: OneTakeLayers(host, page, checkNotNull(capture)).also { layers = it }

    private fun stop() {
        animator?.apply { removeAllListeners(); removeAllUpdateListeners(); cancel() }
        animator = null
    }

    private fun runMotion(opening: Boolean) {
        stop()
        val draw = scene()
        val initial = size
        val thumbnail = thumb
        val motion = ValueAnimator.ofFloat(0f, 1f)
        animator = motion
        motion.duration = if (opening) OneTakeMotion.OPEN else OneTakeMotion.CLOSE
        motion.interpolator = LinearInterpolator()
        motion.addUpdateListener {
            val ms = it.animatedFraction * it.duration
            val mix = OneTakeMotion.reveal(ms, opening)
            size = if (opening) initial + (1 - initial) * OneTakeMotion.expand(ms)
                else initial * OneTakeMotion.extent(ms)
            thumb = if (opening) thumbnail * mix else thumbnail + (1 - thumbnail) * mix
            draw.draw(size, if (opening) size else initial * OneTakeMotion.center(ms), thumb)
        }
        motion.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                animator = null
                if (opening) {
                    layers?.remove()
                    layers = null
                    size = 1f
                    thumb = 0f
                    ready()
                } else {
                    // Leave the final list pixels in place until the window is actually removed.
                    activity.finish()
                    @Suppress("DEPRECATION")
                    activity.overridePendingTransition(0, 0)
                }
            }
        })
        motion.start()
        if (opening && !opened && motion.isRunning) motion.currentPlayTime = 10L
    }

    private fun abandon() {
        release()
        if (closing) activity.finish() else ready()
    }

    private fun release() {
        host.removeCallbacks(timeout)
        host.removeOnLayoutChangeListener(resize)
        stop()
        layers?.remove()
        layers = null
        capture = null
        dragging = false
    }
}
