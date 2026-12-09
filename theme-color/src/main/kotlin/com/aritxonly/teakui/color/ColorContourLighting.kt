@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Shader
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asAndroidPath
import io.github.suqi8.coui.kmp.shader.RuntimeShader
import io.github.suqi8.coui.kmp.shader.asBrush
import io.github.suqi8.coui.kmp.shader.asComposeShader
import kotlin.math.sqrt

// 原生 COUI 根据离边距离衰减。同一段切角或连续圆角仍保留光照方向，并按实际路径的深度取样。
private const val contourLight = """
    uniform shader nativePass;
    uniform shader depthMask;
    uniform float2 origin;
    uniform float2 halfSize;
    uniform float reach;
    half4 main(float2 point) {
        float fraction = 1.0 - depthMask.eval(point).a;
        float depth = fraction * fraction * reach;
        float2 local = point - origin;
        float2 delta = local - halfSize;
        float2 toEdge = halfSize - abs(delta);
        float boxDepth = min(toEdge.x, toEdge.y);
        float error = abs(depth - boxDepth);
        float tolerance = max(1.5, 0.15 * boxDepth);
        if (error <= tolerance) return nativePass.eval(local);
        float correction = (boxDepth - depth) * smoothstep(tolerance, tolerance + 1.0, error);
        float2 normal = toEdge.x < toEdge.y
            ? float2(delta.x < 0.0 ? -1.0 : 1.0, 0.0)
            : float2(0.0, delta.y < 0.0 ? -1.0 : 1.0);
        return nativePass.eval(local + normal * correction);
    }
"""

// 每个轮廓只缓存一张单通道遮罩，两道光共用。4096×100 的横屏输入框可按原分辨率保留。
private const val maxMaskPixels = 512 * 1024
private const val maxMaskSide = 4096
private const val rampSteps = 48

internal fun contourDepthMask(path: Path, bounds: Rect, reach: Float): BitmapShader {
    val scale = minOf(1f, maxMaskSide / maxOf(bounds.width, bounds.height),
        sqrt(maxMaskPixels / (bounds.width.toDouble() * bounds.height)).toFloat())
    val width = (bounds.width * scale).toInt().coerceIn(1, maxMaskSide)
    val height = (bounds.height * scale).toInt().coerceIn(1, maxMaskSide)
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8)
    val canvas = Canvas(bitmap)
    canvas.scale(width / bounds.width, height / bounds.height)
    canvas.translate(-bounds.left, -bounds.top)
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        blendMode = android.graphics.BlendMode.PLUS
    }
    // 平方间距给窄高光更高的采样精度，同时保留延伸到表面内部的内阴影。
    val outline = path.asAndroidPath()
    for (i in 0 until rampSteps) {
        paint.alpha = (i + 1) * 255 / rampSteps - i * 255 / rampSteps
        val fraction = (i + 0.5f) / rampSteps
        paint.strokeWidth = 2f * reach * fraction * fraction
        canvas.drawPath(outline, paint)
    }
    return BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP).apply {
        filterMode = BitmapShader.FILTER_MODE_LINEAR
        setLocalMatrix(Matrix().apply {
            setScale(bounds.width / width, bounds.height / height)
            postTranslate(bounds.left, bounds.top)
        })
    }
}

internal fun RuntimeShader.contourBrush(bounds: Rect, depthMask: BitmapShader, reach: Float): Brush =
    RuntimeShader(contourLight).apply {
        setInputShader("nativePass", this@contourBrush.asComposeShader())
        setInputShader("depthMask", depthMask)
        setFloatUniform("reach", reach)
        setFloatUniform("origin", bounds.left, bounds.top)
        setFloatUniform("halfSize", bounds.width / 2f, bounds.height / 2f)
    }.asBrush()
