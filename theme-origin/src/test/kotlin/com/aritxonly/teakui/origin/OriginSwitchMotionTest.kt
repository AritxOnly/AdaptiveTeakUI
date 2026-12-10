package com.aritxonly.teakui.origin

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OriginSwitchMotionTest {
    @Test
    fun snapTargetDependsOnMidpointInBothDirections() {
        val off = OriginSwitchMotion(checked = false)
        off.beginDrag()
        off.dragBy(.35f)
        assertFalse(off.endDrag())

        val on = OriginSwitchMotion(checked = true)
        on.beginDrag()
        on.dragBy(-.6f)
        assertFalse(on.endDrag())

        val opening = OriginSwitchMotion(checked = false)
        opening.beginDrag()
        opening.dragBy(.6f)
        assertTrue(opening.endDrag())
    }

    @Test
    fun dragUpdatesAllVisualsAndClampsAtTrackEnds() {
        val motion = OriginSwitchMotion(checked = false)
        motion.beginDrag()
        motion.dragBy(.4f)
        assertEquals(.4f, motion.travel, .0001f)
        assertEquals(.4f, motion.shape, .0001f)
        assertEquals(.4f, motion.tint, .0001f)
        motion.dragBy(1f)
        assertEquals(1f, motion.travel, .0001f)
        motion.dragBy(-2f)
        assertEquals(0f, motion.travel, .0001f)

        motion.cancelDrag()
        assertFalse(motion.isDragging)
        assertEquals(1, motion.settleRevision)
    }
}
