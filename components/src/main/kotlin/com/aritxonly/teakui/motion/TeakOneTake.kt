package com.aritxonly.teakui.motion

import android.animation.ValueAnimator
import android.app.Activity
import android.app.ActivityManager
import android.app.ActivityOptions
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BlendMode
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.view.PixelCopy
import android.view.SurfaceView
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import java.util.UUID

/** All lengths in window pixels. Use the opaque color of the source list behind the card. */
data class TeakOneTakeStyle(
    val backgroundColor: Int,
    val cornerRadiusPx: Float,
    val blurRadiusPx: Float = 40f,
    val dim: Float = .5f,
    val cachePage: Boolean = true,
) {
    init {
        require((backgroundColor ushr 24) == 255)
        require(cornerRadiusPx.isFinite() && cornerRadiusPx >= 0f)
        require(blurRadiusPx.isFinite() && blurRadiusPx >= 0f)
        require(dim in 0f..1f)
    }
}

internal class WindowImage(
    val bitmap: Bitmap, val width: Int, val height: Int, val anchor: Rect, val style: TeakOneTakeStyle,
    val lowRam: Boolean,
)

internal fun Activity.mayCapture() =
    !isDestroyed && !isFinishing && !isInPictureInPictureMode &&
        window.attributes.flags and WindowManager.LayoutParams.FLAG_SECURE == 0 &&
        ValueAnimator.areAnimatorsEnabled()

/** Main thread only. For explicit, same-process, standard-launch activities with edge-to-edge content. */
object TeakOneTake {
    private const val EXTRA = "com.aritxonly.teakui.motion.WINDOW"
    private val main = Handler(Looper.getMainLooper())
    private val pending = linkedMapOf<String, WindowImage>()

    /**
     * Launch once, using normal navigation if the source cannot be captured. [anchorInWindow]
     * is a copy of the visible card bounds, not screen coordinates. An optional [surface] must
     * be an unprotected, axis-aligned SurfaceView behind the same window.
     */
    fun launch(
        source: Activity, intent: Intent, anchorInWindow: Rect, style: TeakOneTakeStyle,
        surface: SurfaceView? = null, enabled: Boolean = true,
    ) {
        check(Looper.myLooper() == Looper.getMainLooper())
        val target = Intent(intent).apply { removeExtra(EXTRA) }
        val decor = source.window.decorView
        val w = decor.width
        val h = decor.height
        val anchor = Rect(anchorInWindow)
        fun navigate(frame: WindowImage?) {
            if (source.isFinishing || source.isDestroyed) return
            if (frame == null || !source.mayCapture() || w != decor.width || h != decor.height) {
                source.startActivity(target)
                return
            }
            val key = UUID.randomUUID().toString()
            if (pending.size >= 2) pending.remove(pending.keys.first())
            pending[key] = frame
            main.postDelayed({ pending.remove(key) }, 4000)
            try {
                source.startActivity(target.putExtra(EXTRA, key),
                    ActivityOptions.makeCustomAnimation(source, 0, 0).toBundle())
            } catch (error: RuntimeException) {
                pending.remove(key)
                throw error
            }
        }
        if (!enabled || !source.mayCapture() || target.component?.packageName != source.packageName ||
            !decor.isAttachedToWindow || !anchor.intersect(0, 0, w, h)) return navigate(null)

        val low = source.getSystemService(ActivityManager::class.java).isLowRamDevice
        val scale = OneTakeMotion.sampleScale(w.toLong() * h, low)
        val image = allocate(w, h, scale) ?: return navigate(null)
        val video = surface?.takeIf { it.rootView === decor && it.isShown && it.holder.surface.isValid }
        val layer = video?.let { allocate(it.width, it.height, .5) }
        val bounds = Rect()
        var count = if (layer == null) 1 else 2
        var success = false
        var includeVideo = false
        fun ready() {
            if (--count != 0) return
            if (!success) return navigate(null)
            if (layer != null) {
                val canvas = Canvas(image)
                canvas.scale(image.width.toFloat() / w, image.height.toFloat() / h)
                val paint = Paint(Paint.FILTER_BITMAP_FLAG).apply { blendMode = BlendMode.DST_OVER }
                if (includeVideo) canvas.drawBitmap(layer, null, bounds, paint)
                canvas.drawRect(bounds, paint)
                layer.recycle()
            }
            image.prepareToDraw()
            navigate(WindowImage(image, w, h, anchor, style, low))
        }
        if (video != null && layer != null) {
            val xy = IntArray(2)
            video.getLocationInWindow(xy)
            bounds.set(xy[0], xy[1], xy[0] + video.width, xy[1] + video.height)
            try {
                PixelCopy.request(video, layer, { includeVideo = it == PixelCopy.SUCCESS; ready() }, main)
            } catch (_: IllegalArgumentException) { ready() }
        }
        try {
            PixelCopy.request(source.window, image, { success = it == PixelCopy.SUCCESS; ready() }, main)
        } catch (_: IllegalArgumentException) { ready() }
    }

    private fun allocate(w: Int, h: Int, scale: Double): Bitmap? = try {
        if (w <= 0 || h <= 0) null else Bitmap.createBitmap(
            (w * scale).toInt().coerceAtLeast(1), (h * scale).toInt().coerceAtLeast(1), Bitmap.Config.ARGB_8888,
        )
    } catch (_: OutOfMemoryError) { null }

    /** Call once after setContent/View. No token, expired capture or unsupported layout returns null. */
    fun attach(activity: ComponentActivity): TeakOneTakeTransition? {
        check(Looper.myLooper() == Looper.getMainLooper())
        val key = activity.intent.getStringExtra(EXTRA) ?: return null
        activity.intent.removeExtra(EXTRA)
        val image = pending.remove(key) ?: return null
        val host = activity.findViewById<View>(android.R.id.content) as? FrameLayout ?: return null
        if (host.childCount != 1 || !activity.mayCapture()) return null
        return TeakOneTakeTransition(activity, host, image)
    }
}
