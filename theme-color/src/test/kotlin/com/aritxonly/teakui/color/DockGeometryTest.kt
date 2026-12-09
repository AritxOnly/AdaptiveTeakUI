package com.aritxonly.teakui.color

import io.github.suqi8.coui.kmp.basic.FloatingNavigationBarDefaults
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlin.math.roundToInt

class DockGeometryTest {
    @Test fun officialCapsuleAndPaddingMatchGeometryAssumptions() {
        val defaults = FloatingNavigationBarDefaults
        assertEquals(56f, defaults.Height.value, 0f)
        assertEquals(16f, defaults.VerticalOutSidePadding.value, 0f)
        assertEquals(48f, defaults.ItemHeight.value, 0f)
    }

    @Test fun capsuleAndAccessoryCentersMatchAtBothScrollExtremes() {
        for (height in listOf(52, 40)) {
            val nativeHeight = 56f
            val scale = dockCapsuleScale(height.toFloat(), nativeHeight)
            val measuredHeight = (88 * scale).roundToInt()
            val offset = dockChildOffset(height, measuredHeight)
            assertEquals(height.toFloat(), nativeHeight * scale, 0.0001f)
            // LocalDensity 同时作用于宽高，原生 24dp 圆形图标不被压扁。
            assertEquals(if (height == 52) 22.2857f else 17.1429f, 24f * scale, 0.001f)
            assertEquals(height / 2f, offset + measuredHeight / 2f, 0.5f)
        }
    }
}
