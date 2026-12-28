package com.aritxonly.teakui.motion

import android.app.Activity
import android.content.Intent
import android.graphics.Rect
import android.view.SurfaceView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onPlaced
import kotlin.math.roundToInt

/** Remember one per clickable item. Apply [modifier] inside outer spacing, outside the card clip. */
class TeakOneTakeAnchor internal constructor() {
    private var coordinates: LayoutCoordinates? = null

    /** No snapshot state writes while the list scrolls. Read the current position only on tap. */
    val modifier: Modifier = Modifier.onPlaced { coordinates = it }

    fun launch(
        source: Activity, intent: Intent, style: TeakOneTakeStyle,
        surface: SurfaceView? = null, enabled: Boolean = true,
    ) {
        val bounds = coordinates?.takeIf { it.isAttached }?.boundsInWindow()
        val rect = bounds?.let { Rect(it.left.roundToInt(), it.top.roundToInt(),
            it.right.roundToInt(), it.bottom.roundToInt()) } ?: Rect()
        TeakOneTake.launch(source, intent, rect, style, surface, enabled)
    }
}

@Composable
fun rememberTeakOneTakeAnchor(): TeakOneTakeAnchor = remember { TeakOneTakeAnchor() }
