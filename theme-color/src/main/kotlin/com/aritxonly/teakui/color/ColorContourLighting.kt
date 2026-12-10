@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import android.graphics.BitmapShader
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import io.github.suqi8.coui.kmp.shader.RuntimeShader
import io.github.suqi8.coui.kmp.shader.asBrush
import io.github.suqi8.coui.kmp.shader.asComposeShader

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

internal fun RuntimeShader.contourBrush(bounds: Rect, depthMask: BitmapShader, reach: Float): Brush =
    RuntimeShader(contourLight).apply {
        setInputShader("nativePass", this@contourBrush.asComposeShader())
        setInputShader("depthMask", depthMask)
        setFloatUniform("reach", reach)
        setFloatUniform("origin", bounds.left, bounds.top)
        setFloatUniform("halfSize", bounds.width / 2f, bounds.height / 2f)
    }.asBrush()
