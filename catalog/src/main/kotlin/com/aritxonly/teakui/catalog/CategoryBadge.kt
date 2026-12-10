package com.aritxonly.teakui.catalog

import com.aritxonly.teakui.icons.AdaptiveTeakUIIcons.Companion.current as teakIcons
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp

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
    Box(Modifier.padding(end = 16.dp).size(32.dp)
        .background(Color(android.graphics.Color.parseColor(badge.color)), RoundedCornerShape(9.dp)),
        contentAlignment = Alignment.Center) {
        Image(glyph, null, Modifier.size(23.dp), colorFilter = ColorFilter.tint(Color.White))
    }
}
