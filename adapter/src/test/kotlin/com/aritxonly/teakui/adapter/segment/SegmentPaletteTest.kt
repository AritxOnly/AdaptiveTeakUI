package com.aritxonly.teakui.adapter.segment

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

class SegmentPaletteTest {
    @Test fun channelHeadersKeepTheirExactAccentAtEveryDisplaySize() {
        for (brand in listOf(Color(0xFFFB7299), Color(0xFF3482FF))) {
            val palette = SegmentPalette(SegmentSelection.channel(brand))
            for (hasPosition in listOf(false, true)) {
                for (hasOverflow in listOf(false, true)) {
                    val selection = palette.selection(hasPosition, hasOverflow)
                    assertEquals(brand.copy(alpha = .92f), selection.indicator)
                    assertEquals(Color.White, selection.label)
                }
            }
        }
    }

    @Test fun neutralPagerKeepsItsBrandLabelOverTheSubtlePill() {
        val brand = Color(0xFFFB7299)
        for (ink in listOf(Color(0xFF191919), Color(0xFFF2F2F2))) {
            val palette = SegmentPalette(SegmentSelection.pager(brand, ink))
            val selection = palette.selection(hasPosition = true, hasOverflow = false)
            assertEquals(ink.copy(alpha = .075f), selection.indicator)
            assertEquals(brand, selection.label)
        }
    }

    @Test fun defaultHeaderKeepsTheImmersiveAndTrackingVariants() {
        val accent = SegmentSelection.channel(Color(0xFF3482FF))
        for ((ink, indicator) in listOf(Color.Black to Color.Black.copy(alpha = .075f),
            Color.White to Color.White.copy(alpha = .13f))) {
            val palette = SegmentPalette(SegmentSelection.immersive(ink), accent)
            assertEquals(SegmentSelection(indicator, ink), palette.selection(false, false))
            assertEquals(accent, palette.selection(true, false))
            assertEquals(accent, palette.selection(false, true))
        }
    }
}
