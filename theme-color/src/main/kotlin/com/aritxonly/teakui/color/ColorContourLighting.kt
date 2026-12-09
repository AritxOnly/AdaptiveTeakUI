@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import io.github.suqi8.coui.kmp.shader.RuntimeShader
import io.github.suqi8.coui.kmp.shader.asBrush
import io.github.suqi8.coui.kmp.shader.asComposeShader

// COUI 的轮廓着色器可表示圆角矩形，无法表示任意 Path。沿真实 Path 描边，
// 仅按光照方向向 COUI 获取对应位置的颜色，连续圆角、切角和不规则边缘都跟随填充。
private const val contourLight = """
    uniform shader nativePass;
    uniform float2 origin;
    uniform float2 halfSize;
    half4 main(float2 point) {
        float2 delta = (point - origin - halfSize) / max(halfSize, float2(0.001));
        float2 direction = delta / max(max(abs(delta.x), abs(delta.y)), 0.001);
        float2 edge = halfSize + direction * max(halfSize - float2(1.0), float2(0.0));
        return nativePass.eval(edge);
    }
"""

internal fun RuntimeShader.contourBrush(bounds: Rect): Brush =
    RuntimeShader(contourLight).apply {
        setInputShader("nativePass", this@contourBrush.asComposeShader())
        setFloatUniform("origin", bounds.left, bounds.top)
        setFloatUniform("halfSize", bounds.width / 2f, bounds.height / 2f)
    }.asBrush()
