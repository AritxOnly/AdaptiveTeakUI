package com.aritxonly.teakui.origin

import org.junit.Assert.assertEquals
import org.junit.Test

class OriginTabPositionTest {
    @Test fun followsFingerBetweenCentersAndClampsAtBothEnds() {
        assertEquals(0f, originTabPosition(-30f, 300f, 3, false), 0f)
        assertEquals(.5f, originTabPosition(100f, 300f, 3, false), 0f)
        assertEquals(2f, originTabPosition(500f, 300f, 3, false), 0f)
        assertEquals(1.5f, originTabPosition(100f, 300f, 3, true), 0f)
        assertEquals(0f, originTabPosition(100f, 0f, 3, false), 0f)
    }
}
