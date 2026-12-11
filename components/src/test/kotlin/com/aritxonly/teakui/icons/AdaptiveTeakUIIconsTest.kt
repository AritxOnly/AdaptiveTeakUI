package com.aritxonly.teakui.icons

import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.icons.lucide.CameraDuotone
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.*
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.*

class AdaptiveTeakUIIconsTest {
    @Test fun onlyBackAndSettingsDefaultToNativeColor() {
        for (key in TeakIconMapping.entries) {
            val color = key.resolve(ThemeMode.Color)
            val expected = if (key in setOf(TeakIconMapping.Back, TeakIconMapping.Settings)) key.nativeColor() else key.standard()
            assertSame(key.name, expected, color)
            assertSame(key.name, key.nativeColor(), TeakIconMapping.enforce(color, ThemeMode.Color))
            for (mode in listOf(ThemeMode.Hyper, ThemeMode.Origin, ThemeMode.Material3)) {
                val vector = key.resolve(mode)
                assertSame(key.name, vector, TeakIconMapping.enforce(vector, mode))
            }
        }
        assertSame(COUIIcons.Back, TeakIcons.Color.Back)
        assertSame(COUIIcons.Settings, TeakIcons.Color.Settings)
        assertSame(MiuixIcons.Regular.ChevronBackward, TeakIcons.Color.ChevronBackward)
    }

    @Test fun explicitWeightAndScalingComposeWithoutChangingIntrinsicSize() {
        assertSame(MiuixIcons.Regular.Search, TeakIcons.Origin.Search.enforceWeight(w = 400))
        assertSame(MiuixIcons.Medium.Settings, TeakIcons.Color.Settings.enforceWeight(w = 510))
        assertSame(TeakIcons.Hyper.CameraDuotone, TeakIcons.Origin.CameraDuotone.enforceWeight(w = 400))
        val back = TeakIcons.Color.Back.enforceWeight(400).scale(.5f)
        assertSame(COUIIcons.Back, TeakIconMapping.enforce(back, ThemeMode.Color).scale(2f))
        assertSame(MiuixIcons.Medium.Search, TeakIcons.Origin.Search.scale(.5f).enforceWeight(500).scale(2f))
        val source = TeakIcons.Hyper.Search
        assertSame(source, source.scale(1f))
        assertEquals(source.defaultWidth, source.scale(0f).defaultWidth)
        assertThrows(IllegalArgumentException::class.java) { source.scale(Float.NaN) }
        assertThrows(IllegalArgumentException::class.java) { source.enforceWeight(0) }
    }

    @Test fun fixedDirectoriesAndUpstreamAliasesCanBeReadOutsideComposition() {
        assertSame(MiuixIcons, TeakIcons.miuix)
        assertSame(COUIIcons, TeakIcons.coui)
        assertSame(MiuixIcons.Regular.Search, TeakIcons.miuix.Regular.Search)
        assertSame(COUIIcons.Search, TeakIcons.coui.Search)
        assertSame(MiuixIcons.Medium.Share, TeakIcons.Color.Share)
        assertSame(MiuixIcons.Demibold.Share, TeakIcons.Origin.Share)
        assertSame(TeakIcons.Hyper.lucide.CameraDuotone, TeakIcons.Color.CameraDuotone)
        assertNotSame(TeakIcons.Color.CameraDuotone, TeakIcons.Origin.CameraDuotone)
    }
}
