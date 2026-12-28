package com.aritxonly.teakui.motion

import android.graphics.*
import android.view.View
import android.view.ViewOutlineProvider
import android.widget.FrameLayout
import kotlin.math.hypot
import kotlin.math.round
import kotlin.math.roundToInt

/** A display list for the sampled blur. The final frames use the original text pixels. */
private class Underlay(host: FrameLayout, private val frame: WindowImage) : View(host.context) {
    private val target = Rect(0, 0, frame.width, frame.height)
    private val sample = RenderNode("Teak sampled underlay")
    private val paint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val hole = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = frame.style.backgroundColor }
    private val anchor = RectF(frame.anchor)
    private var amount = 0
    private var shade = 0
    private val effects = arrayOfNulls<RenderEffect>(9)

    init {
        sample.setPosition(0, 0, (frame.width / 5).coerceAtLeast(1), (frame.height / 5).coerceAtLeast(1))
    }

    fun progress(p: Float) {
        val step = if (frame.style.blurRadiusPx == 0f || frame.lowRam) 0 else (8 * p).roundToInt()
        val dim = (255 * frame.style.dim * p).roundToInt()
        if (step == amount && shade == dim) return
        if (step != amount && step > 0) {
            val r = frame.style.blurRadiusPx * step / 40f
            sample.setRenderEffect(effects[step] ?: RenderEffect.createBlurEffect(r, r, Shader.TileMode.CLAMP)
                .also { effects[step] = it })
        }
        amount = step
        shade = dim
        invalidate()
    }

    private fun drawSource(canvas: Canvas) {
        canvas.drawBitmap(frame.bitmap, null, target, paint)
        val r = frame.style.cornerRadiusPx
        canvas.drawRoundRect(anchor, r, r, hole)
    }

    override fun onDraw(canvas: Canvas) {
        if (amount == 0 || !canvas.isHardwareAccelerated) drawSource(canvas)
        else {
            if (!sample.hasDisplayList()) {
                val small = sample.beginRecording()
                small.scale(sample.width.toFloat() / width, sample.height.toFloat() / height)
                drawSource(small)
                sample.endRecording()
            }
            val save = canvas.save()
            canvas.scale(width.toFloat() / sample.width, height.toFloat() / sample.height)
            canvas.drawRenderNode(sample)
            canvas.restoreToCount(save)
        }
        if (shade > 0) canvas.drawColor(shade shl 24)
    }
}

/** Shared crop for the live content and the card. No bitmap or path allocation per tick. */
internal class OneTakeLayers(
    private val host: FrameLayout, private val page: View, private val frame: WindowImage,
) : ViewOutlineProvider() {
    private val w = frame.width
    private val h = frame.height
    private val b = frame.anchor
    private val dx = w * .5f - b.exactCenterX()
    private val dy = h * .5f - b.exactCenterY()
    private val damping = (275f * host.resources.displayMetrics.density / hypot(dx, dy).coerceAtLeast(1f))
        .coerceAtMost(1f)
    private val oldBackground = host.background
    private val oldClip = page.clipToOutline
    private val oldProvider = page.outlineProvider
    private val explicitPivot = page.isPivotSet
    private val oldX = page.pivotX
    private val oldY = page.pivotY
    private val layer = frame.style.cachePage && !frame.lowRam && page.isHardwareAccelerated &&
        page.layerType == View.LAYER_TYPE_NONE && w.toLong() * h <= 4_500_000L
    private val underlay = Underlay(host, frame)
    private val card = object : View(host.context) {
        private val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)
        private val dst = RectF(0f, 0f, w.toFloat(), h.toFloat())
        override fun onDraw(canvas: Canvas) {
            canvas.drawColor(frame.style.backgroundColor)
            val zoom = minOf(w.toFloat() / b.width(), h.toFloat() / b.height())
            canvas.scale(zoom, zoom)
            canvas.translate(-b.left.toFloat(), -b.top.toFloat())
            canvas.clipRect(b)
            canvas.drawBitmap(frame.bitmap, null, dst, bitmapPaint)
        }
    }
    private var right = w
    private var bottom = h
    private var radius = 0f
    private val endRadius = (0..3).maxOf { host.rootWindowInsets?.getRoundedCorner(it)?.radius ?: 0 }
    private val targets = arrayOf(page, card)

    init {
        host.setBackgroundColor(frame.style.backgroundColor)
        host.addView(underlay, 0, FrameLayout.LayoutParams(w, h))
        host.overlay.add(card)
        for (v in listOf(card, underlay)) {
            v.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY))
            v.layout(0, 0, w, h)
        }
        for (v in targets) {
            v.pivotX = 0f
            v.pivotY = 0f
            v.outlineProvider = this
            v.clipToOutline = true
        }
        if (layer) page.setLayerType(View.LAYER_TYPE_HARDWARE, null)
    }

    override fun getOutline(view: View, outline: Outline) {
        outline.setRoundRect(0, 0, right, bottom, radius)
    }

    fun draw(size: Float, position: Float, alpha: Float) {
        val p = size.coerceIn(0f, 1f)
        val y = p + (position - p) * damping
        val x = OneTakeMotion.horizontal(y)
        val width = b.width() + (w - b.width()) * OneTakeMotion.width(p)
        val height = b.height() + (h - b.height()) * OneTakeMotion.height(p)
        val scale = maxOf(width / w, height / h)
        val left = b.left + dx * x + (b.width() - width) / 2
        val top = b.top + dy * y + (b.height() - height) / 2
        right = (width / scale).roundToInt()
        bottom = (height / scale).roundToInt()
        val r = frame.style.cornerRadiusPx
        radius = minOf(minOf(width, height) / 2, r + (endRadius - r) * (p * 2).coerceAtMost(1f)) / scale
        underlay.scaleX = 1f - .1f * p
        underlay.scaleY = underlay.scaleX
        underlay.progress(p)
        page.alpha = ((.9f - alpha) * 2).coerceIn(0f, 1f)
        card.alpha = alpha
        for (v in targets) {
            if (v.alpha == 0f) continue
            v.translationX = if (p == 0f) round(left) else left
            v.translationY = if (p == 0f) round(top) else top
            v.scaleX = scale
            v.scaleY = scale
            v.invalidateOutline()
        }
    }

    fun remove() {
        host.overlay.remove(card)
        host.removeView(underlay)
        host.background = oldBackground
        if (layer) page.setLayerType(View.LAYER_TYPE_NONE, null)
        page.outlineProvider = oldProvider
        page.clipToOutline = oldClip
        page.translationX = 0f
        page.translationY = 0f
        page.scaleX = 1f
        page.scaleY = 1f
        page.alpha = 1f
        if (explicitPivot) {
            page.pivotX = oldX
            page.pivotY = oldY
        } else page.resetPivot()
    }
}
