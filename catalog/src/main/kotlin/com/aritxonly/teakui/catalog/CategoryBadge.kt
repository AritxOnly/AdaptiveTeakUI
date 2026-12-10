package com.aritxonly.teakui.catalog

import com.aritxonly.teakui.icons.AdaptiveTeakUIIcons.Companion.current as teakIcons
import androidx.compose.runtime.Composable
import com.aritxonly.teakui.settings.TeakSettingsCategoryGlyph
import androidx.compose.ui.graphics.Color

internal data class CategoryBadge(val icon: String, val color: String)

@Composable
internal fun CategoryIcon(badge: CategoryBadge) {
    val glyph = when (badge.icon) {
        "Background" -> teakIcons.Background
        "Play" -> teakIcons.Play
        "Messages" -> teakIcons.Messages
        "Home" -> teakIcons.Home
        "ContactsCircle" -> teakIcons.ContactsBook
        "Info" -> teakIcons.Info
        else -> teakIcons.Settings
    }
    TeakSettingsCategoryGlyph(glyph, Color(android.graphics.Color.parseColor(badge.color)))
}
