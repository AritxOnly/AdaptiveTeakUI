@file:Suppress("INVISIBLE_REFERENCE", "INVISIBLE_MEMBER")

package com.aritxonly.teakui.color

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.suqi8.coui.kmp.effect.couiTouchMotion

/** COUI 2.1.0 的独立导航按钮使用这个内部修饰符。只取运动，保留表面既有的采样源和阴影。 */
@Composable
internal fun colorMaterialInteraction(): Modifier =
    Modifier.couiTouchMotion(interactionSource = null)
