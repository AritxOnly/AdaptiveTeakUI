package com.aritxonly.teakui.icons

import com.aritxonly.teakui.ThemeMode
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.Back
import io.github.suqi8.coui.kmp.icon.extended.ChevronBackward
import io.github.suqi8.coui.kmp.icon.extended.Search
import org.junit.Assert.assertSame
import org.junit.Test
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.ChevronBackward

class AdaptiveTeakUIIconsTest {
    @Test fun backUsesTheNavigationSymbolOfEachTheme() {
        assertSame(MiuixIcons.Regular.ChevronBackward, AdaptiveTeakUIIcons.forTheme(ThemeMode.Hyper).Back)
        assertSame(COUIIcons.Back, AdaptiveTeakUIIcons.forTheme(ThemeMode.Color).Back)
        assertSame(MiuixIcons.Demibold.ChevronBackward, AdaptiveTeakUIIcons.forTheme(ThemeMode.Origin).Back)
    }

    @Test fun colorPagingAndSearchUseNativeSymbols() {
        assertSame(COUIIcons.ChevronBackward, AdaptiveTeakUIIcons.Color.ChevronBackward)
        assertSame(COUIIcons.Search, AdaptiveTeakUIIcons.Color.Search)
    }
}
