@file:Suppress("INVISIBLE_MEMBER", "INVISIBLE_REFERENCE")

package com.aritxonly.teakui.catalog

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PathMeasure
import android.graphics.RuntimeShader
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import com.aritxonly.teakui.material.HyperSegmentCapsule
import com.aritxonly.teakui.material.HyperSegmentContourMask
import com.aritxonly.teakui.material.HyperSegmentOfficialEdge
import com.aritxonly.teakui.material.HyperSegmentRefractionShader
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs
import kotlin.math.hypot

class HyperSegmentOpticsTest {
    @Test fun bothOpticalProgramsAcceptTheActualCapsuleDistanceMask() {
        val cache = HyperSegmentContourMask()
        for (width in listOf(600, 150)) {
            val height = 120
            val size = Size(width.toFloat(), height.toFloat())
            val density = Density(1f)
            val mask = cache.at(size, density, LayoutDirection.Ltr)
            assertSame(mask, cache.at(size, density, LayoutDirection.Rtl))
            RuntimeShader(HyperSegmentRefractionShader).setInputShader("contourDepth", mask)
            RuntimeShader(HyperSegmentOfficialEdge).setInputShader("contourDepth", mask)

            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            val paint = Paint().apply { color = Color.WHITE; shader = mask }
            Canvas(bitmap).drawRect(0f, 0f, size.width, size.height, paint)
            val outline = HyperSegmentCapsule.createOutline(size, LayoutDirection.Ltr, density)
            val path = Path().apply { addOutline(outline) }
            val measure = PathMeasure(path.asAndroidPath(), true)
            val contour = List((measure.length * 4).toInt()) { index ->
                FloatArray(2).also { measure.getPosTan(index / 4f, it, null) }
            }

            var samples = 0
            var totalError = 0.0
            val reach = height / 2f
            // 只检查曲线内侧的一圈像素，中心和平直边缘无法区分两种胶囊。
            for (x in 1 until minOf(width / 2, height) step 2) for (y in 1 until height / 2 step 2) {
                val px = x + .5f
                val py = y + .5f
                val circleDepth = reach - hypot((reach - px).coerceAtLeast(0f), reach - py)
                if (circleDepth < 1f) continue
                val distance = contour.minOf { hypot(px - it[0], py - it[1]) }
                if (distance !in 1f..12f) continue
                // 短胶囊随宽高比趋近 1 而接近圆；只有长轨道才要求两种轮廓明显分开。
                if (width >= 2 * height && abs(circleDepth - distance) < .5f) continue
                val fraction = 1f - Color.alpha(bitmap.getPixel(x, y)) / 255f
                totalError += abs(fraction * fraction * reach - distance)
                samples++
            }
            assertTrue("曲线检测点不足 width=$width samples=$samples", samples >= 8)
            assertTrue("材质距离偏离真实轮廓 width=$width error=" + totalError / samples,
                totalError / samples < .75)
        }
    }
}
