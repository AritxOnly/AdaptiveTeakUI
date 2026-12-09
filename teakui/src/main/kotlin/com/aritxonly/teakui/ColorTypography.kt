package com.aritxonly.teakui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.TextUnit
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.TextStyles
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun adaptiveColorTextStyles(): TextStyles {
    val source = COUITheme.textStyles
    val bodySize = MiuixTheme.textStyles.main.fontSize
    // 厂商主题会原地更新同一个 TextStyles 实例；读到的角色发生变化时也要重新计算。
    return remember(source, bodySize) { derivedStateOf { source.withBodySize(bodySize) } }.value
}

internal fun TextStyles.withBodySize(bodySize: TextUnit): TextStyles {
    val nativeBody = bodyXL.fontSize
    if (nativeBody == bodySize || !nativeBody.isSp || !bodySize.isSp ||
        nativeBody.value <= 0f || bodySize.value <= 0f) return this
    val scale = bodySize.value / nativeBody.value

    // 只校准以 sp 定义的字号；保留字体、字重、相对行高和每一级的原有比例。
    fun TextStyle.scaled(): TextStyle {
        if (!fontSize.isSp) return this
        return copy(
            fontSize = if (fontSize == nativeBody) bodySize else fontSize * scale,
            lineHeight = if (lineHeight.isSp) lineHeight * scale else lineHeight,
        )
    }

    return copy(
        displayL = displayL.scaled(), display = display.scaled(), displayM = displayM.scaled(),
        displayS = displayS.scaled(), displayXS = displayXS.scaled(),
        headlineL = headlineL.scaled(), headlineM = headlineM.scaled(),
        headlineS = headlineS.scaled(), headlineXS = headlineXS.scaled(),
        bodyXL = bodyXL.scaled(), bodyL = bodyL.scaled(), bodyM = bodyM.scaled(),
        bodyS = bodyS.scaled(), bodyXS = bodyXS.scaled(),
        buttonL = buttonL.scaled(), buttonM = buttonM.scaled(), buttonS = buttonS.scaled(),
        description = description.scaled(), caption = caption.scaled(), tag = tag.scaled(),
    )
}
