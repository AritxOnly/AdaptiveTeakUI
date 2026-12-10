package com.aritxonly.teakui.material

import androidx.compose.ui.graphics.Color
import com.aritxonly.teakui.adapter.ThemeImplementation

/** 叠在 Origin 玻璃底片上，位于控件内容与材质高光下方。 */
@ThemeImplementation
val OriginGlassWhiteOverlay = Color.White.copy(alpha = .10f)
