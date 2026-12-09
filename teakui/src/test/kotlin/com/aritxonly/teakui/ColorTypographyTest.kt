package com.aritxonly.teakui

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import io.github.suqi8.coui.kmp.theme.TextStyles
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import top.yukonga.miuix.kmp.theme.defaultTextStyles

class ColorTypographyTest {
    @Test fun standardBodyButtonAndPreferenceTitleMatchHyper() {
        val hyper = defaultTextStyles()
        val color = TextStyles().withBodySize(hyper.main.fontSize)
        assertEquals(hyper.main.fontSize, color.bodyXL.fontSize)
        assertEquals(hyper.button.fontSize, color.buttonL.fontSize)
        assertEquals(hyper.headline1.fontSize, color.headlineXS.fontSize)
        assertEquals(13.8125.sp, color.bodyS.fontSize)
        assertEquals(12.75.sp, color.bodyXS.fontSize)
    }

    @Test fun nativeHierarchyAndStyleSurviveAnAnchorChange() {
        val native = TextStyles()
        val scaled = native.withBodySize(18.sp)
        for ((before, after) in listOf(
            native.displayL to scaled.displayL, native.headlineM to scaled.headlineM,
            native.bodyXL to scaled.bodyXL, native.buttonL to scaled.buttonL,
            native.description to scaled.description, native.caption to scaled.caption,
        )) {
            assertEquals(before.fontSize.value / native.bodyXL.fontSize.value,
                after.fontSize.value / scaled.bodyXL.fontSize.value, 0.00001f)
            assertEquals(before, after.copy(fontSize = before.fontSize))
        }
        assertSame(scaled, scaled.withBodySize(18.sp))
    }

    @Test fun relativeAndUnspecifiedOverridesStayRelative() {
        val native = TextStyles(
            bodyXL = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
            caption = TextStyle(fontSize = 0.8.em, fontWeight = FontWeight.Bold),
            tag = TextStyle(fontSize = TextUnit.Unspecified),
        )
        val scaled = native.withBodySize(17.sp)
        assertEquals(25.5.sp, scaled.bodyXL.lineHeight)
        assertEquals(native.caption, scaled.caption)
        assertEquals(native.tag, scaled.tag)
        assertSame(native, native.withBodySize(TextUnit.Unspecified))
    }
}
