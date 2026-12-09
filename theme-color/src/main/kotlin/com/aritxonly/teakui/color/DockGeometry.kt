package com.aritxonly.teakui.color

/** 中心对齐原厂胶囊，保留子组件完整测量以免压缩标签和徽标。 */
internal fun dockCapsuleScale(targetHeight: Float, nativeHeight: Float): Float = targetHeight / nativeHeight
internal fun dockChildOffset(targetHeightPx: Int, measuredHeightPx: Int): Int = (targetHeightPx - measuredHeightPx) / 2
