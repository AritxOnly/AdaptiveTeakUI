package com.aritxonly.teakui.catalog

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aritxonly.teakui.TeakUI
import com.aritxonly.teakui.TeakUITheme
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.motion.TeakOneTake
import com.aritxonly.teakui.motion.rememberTeakOneTakeAnchor
import com.aritxonly.teakui.motion.TeakOneTakeStyle
import com.aritxonly.teakui.motion.TeakOneTakeTransition

@Composable
internal fun OneTakeCard(mode: ThemeMode) {
    val activity = LocalActivity.current ?: return
    val anchor = rememberTeakOneTakeAnchor()
    val radius = with(LocalDensity.current) { 20.dp.toPx() }
    val background = TeakUI.colors.surface.copy(alpha = 1f).toArgb()
    Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth()
        .then(anchor.modifier).clip(RoundedCornerShape(20.dp))
        .background(TeakUI.colors.accent.copy(alpha = .12f))
        .clickable {
            anchor.launch(activity, Intent(activity, OneTakeActivity::class.java)
                .putExtra("theme", mode.name), TeakOneTakeStyle(background, radius))
        }.padding(18.dp)) {
        BasicText("一镜到底", style = TextStyle(TeakUI.colors.content, 18.sp, FontWeight.Medium))
        BasicText("打开卡片，试试侧滑返回与取消", style = TextStyle(TeakUI.colors.secondaryContent, 14.sp))
    }
}

class OneTakeActivity : ComponentActivity() {
    internal var transition: TeakOneTakeTransition? = null
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        var ready by mutableStateOf(false)
        val mode = ThemeMode.valueOf(intent.getStringExtra("theme") ?: ThemeMode.Hyper.name)
        setContent {
            TeakUITheme(mode) {
                Column(Modifier.fillMaxSize().background(TeakUI.colors.surface).safeDrawingPadding()
                    .padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    BasicText("卡片详情", style = TextStyle(TeakUI.colors.content, 30.sp, FontWeight.Medium))
                    BasicText("从屏幕边缘向内滑动，再滑回边缘取消。", style = TextStyle(TeakUI.colors.content, 17.sp))
                    if (ready) BasicText("转场完成", style = TextStyle(TeakUI.colors.secondaryContent, 15.sp))
                    BasicText("返回卡片", Modifier.clip(RoundedCornerShape(24.dp))
                        .background(TeakUI.colors.accent).clickable { onBackPressedDispatcher.onBackPressed() }
                        .padding(horizontal = 24.dp, vertical = 12.dp), style = TextStyle(Color.White, 16.sp))
                }
            }
        }
        transition = TeakOneTake.attach(this)
        transition?.bindBack()
        transition?.afterOpen { ready = true } ?: run { ready = true }
    }
}
