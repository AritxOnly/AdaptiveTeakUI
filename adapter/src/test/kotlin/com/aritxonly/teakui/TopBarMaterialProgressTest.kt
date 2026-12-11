package com.aritxonly.teakui

import org.junit.Assert.assertEquals
import org.junit.Test

class TopBarMaterialProgressTest {
    @Test fun resolvesScrollForEachMaterial() {
        val inputs = listOf(null, -1f, 0f, .5f, 1f, 2f)
        assertEquals(listOf(null, 0f, 0f, .5f, 1f, 1f), inputs.map(ThemeMode.Hyper::topBarMaterialProgress))
        for (theme in listOf(ThemeMode.Color, ThemeMode.Origin)) {
            assertEquals(List(inputs.size) { 1f }, inputs.map(theme::topBarMaterialProgress))
        }
    }
}
