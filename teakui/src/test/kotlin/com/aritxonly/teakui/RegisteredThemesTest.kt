package com.aritxonly.teakui

import com.aritxonly.teakui.adapter.ThemeImplementation
import com.aritxonly.teakui.color.ColorAdapter
import com.aritxonly.teakui.hyper.HyperAdapter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test

@OptIn(ThemeImplementation::class)
class RegisteredThemesTest {
    @Test fun supportedModesSelectTheirRegisteredAdapter() {
        assertEquals(setOf(ThemeMode.Hyper, ThemeMode.Color, ThemeMode.Origin), supportedModes)
        assertSame(HyperAdapter, registeredTheme(ThemeMode.Hyper).adapter)
        assertSame(ColorAdapter, registeredTheme(ThemeMode.Color).adapter)
    }

    @Test fun followUsesTheRegisteredAdapterForEachDeviceFamily() {
        for (manufacturer in listOf("OPPO", " onePLUS ", "realme")) {
            assertSame(ColorAdapter, registeredTheme(deviceThemeMode(manufacturer)).adapter)
        }
        for (manufacturer in listOf("vivo", " iQOO ")) {
            assertSame(com.aritxonly.teakui.origin.OriginAdapter, registeredTheme(deviceThemeMode(manufacturer)).adapter)
        }
        for (manufacturer in listOf("Xiaomi", "unknown", "")) {
            assertSame(HyperAdapter, registeredTheme(deviceThemeMode(manufacturer)).adapter)
        }
    }

    @Test fun reservedModesRemainUnavailableUntilAnAdapterExists() {
        for (mode in listOf(ThemeMode.Material3)) {
            val error = assertThrows(IllegalStateException::class.java) { registeredTheme(mode) }
            assertEquals("Unsupported theme: $mode", error.message)
        }
    }
}
