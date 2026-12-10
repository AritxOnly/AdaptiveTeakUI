package com.aritxonly.teakui.material

import androidx.compose.ui.graphics.Shape
import com.kyant.shapes.Capsule
import com.kyant.shapes.RoundedCornerStyle

/** 轨道、滑块和柔光着色器使用同一条连续曲率轮廓。 */
internal object HyperSegmentCapsule : Shape by Capsule(RoundedCornerStyle.Continuous)
