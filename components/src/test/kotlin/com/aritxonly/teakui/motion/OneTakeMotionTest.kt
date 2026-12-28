package com.aritxonly.teakui.motion

import org.junit.Assert.*
import org.junit.Test

class OneTakeMotionTest {
    @Test fun onlyPositionPassesTheAnchor() {
        val epsilon = 1e-5f
        var previous = OneTakeMotion.center(0f)
        var size = OneTakeMotion.extent(0f)
        assertEquals(1f, previous, epsilon)
        assertEquals(1f, size, epsilon)
        for (ms in 1..560) {
            val next = OneTakeMotion.center(ms.toFloat())
            val extent = OneTakeMotion.extent(ms.toFloat())
            assertTrue("extent at $ms", extent in 0f..size + epsilon)
            if (ms <= 360) assertTrue(next <= previous + epsilon)
            else assertTrue(next >= previous - epsilon && next <= 0f)
            if (ms == 360) assertEquals(-.01f, next, epsilon)
            if (ms >= 360) {
                assertEquals(0f, extent, 0f)
                assertEquals(1f, OneTakeMotion.reveal(ms.toFloat(), false), 0f)
            }
            previous = next
            size = extent
        }
        assertEquals(0f, previous, 0f)
    }

    @Test fun openingAndGestureGeometryAreBoundedAndMonotonic() {
        for (fn in listOf(OneTakeMotion::width, OneTakeMotion::height, OneTakeMotion::horizontal,
            { p: Float -> OneTakeMotion.expand(p * 360) })) {
            var previous = fn(0f)
            assertEquals(0f, previous, 0f)
            for (step in 1..1000) {
                val value = fn(step / 1000f)
                assertTrue(value in previous..1f)
                previous = value
            }
            assertEquals(1f, previous, 0f)
        }
    }

    @Test fun keepsNativeTextResolutionWithoutUnboundedAllocation() {
        val phone = 1220L * 2656
        assertEquals(1.0, OneTakeMotion.sampleScale(phone, false), 0.0)
        for (low in listOf(true, false)) {
            val pixels = 3840L * 2160
            val scale = OneTakeMotion.sampleScale(pixels, low)
            assertEquals(if (low) 1500000.0 else 4500000.0, pixels * scale * scale, .001)
        }
    }

    @Test fun styleRejectsInvalidRenderingParameters() {
        assertThrows(IllegalArgumentException::class.java) { TeakOneTakeStyle(0, 16f) }
        assertThrows(IllegalArgumentException::class.java) { TeakOneTakeStyle(-1, Float.NaN) }
        assertThrows(IllegalArgumentException::class.java) { TeakOneTakeStyle(-1, 16f, dim = 2f) }
    }
}
