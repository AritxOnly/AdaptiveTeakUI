package com.aritxonly.teakui.catalog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.aritxonly.teakui.*
import kotlin.math.sin

@Composable
internal fun MaterialExhibit(title: String, back: () -> Unit) {
    var warm by rememberSaveable { mutableStateOf(false) }
    var interactive by rememberSaveable { mutableStateOf(false) }
    TeakListPage(title, back, bottomBar = {
        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            for ((label, fill) in listOf("平面" to Modifier.background(TeakUI.colors.surface, CircleShape),
                "系统材质" to Modifier.systemMaterial(interactive = interactive))) {
                Box(Modifier.weight(1f).height(46.dp).then(fill), contentAlignment = Alignment.Center) {
                    GalleryText(label)
                }
            }
        }
    }) {
        section("表面对照") {
            Toggle("暖色背景", warm, { warm = it }, "滚动色带，观察底部两个等大 Box 的透色与阴影。")
            Toggle("交互材质", interactive, { interactive = it }, "在 ColorOS 下按住并拖动右侧胶囊可观察形变。")
            ValueRow("左侧", "Box.background()")
            ValueRow("右侧", "Box.systemMaterial()")
        }
        item {
            val palette = if (warm) listOf(0xffffeddb, 0xffffce91, 0xfff29e77, 0xffec7769, 0xffaf5c83)
                else listOf(0xffdef2ff, 0xffb3dfff, 0xff83baff, 0xff6794ef, 0xff6269bd)
            Canvas(Modifier.fillMaxWidth().height(1000.dp).clipToBounds()) {
                val band = 32.dp.toPx()
                val period = 200.dp.toPx()
                drawRect(Color(palette[0]))
                for (i in -4..(size.height / band).toInt() + 4) {
                    val path = Path()
                    fun heightAt(x: Float) = i * band + .34f * x + band * .8f *
                        sin((x / period + i * .045f) * 4f)
                    path.moveTo(0f, heightAt(0f))
                    for (step in 1..64) {
                        val x = size.width * step / 64f
                        path.lineTo(x, heightAt(x))
                    }
                    path.lineTo(size.width, size.height)
                    path.lineTo(0f, size.height)
                    path.close()
                    drawPath(path, Color(palette[Math.floorMod(i, palette.size)]))
                }
            }
        }
    }
}

@Composable
internal fun ScrollExhibit(title: String, back: () -> Unit) {
    val labels = listOf("纵向", "列表", "网格")
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val column = rememberScrollState()
    val list = rememberLazyListState()
    val grid = rememberLazyGridState()
    val scroll = when (selected) {
        0 -> teakScroll(column)
        1 -> teakScroll(list)
        else -> teakScroll(grid)
    }
    TeakPage(title, scroll, back) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            TeakSegmentedBar(labels, selected, { selected = it }, Modifier.fillMaxWidth())
            GalleryText(listOf("teakScroll(ScrollState)", "teakScroll(LazyListState)",
                "teakScroll(LazyGridState)")[selected], code = true)
            when (selected) {
                0 -> Column(Modifier.verticalScroll(column), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(24) { ScrollCard(it) }
                }
                1 -> LazyColumn(state = list, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(24) { ScrollCard(it) }
                }
                else -> LazyVerticalGrid(GridCells.Adaptive(132.dp), state = grid,
                    horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(24) { ScrollCard(it) }
                }
            }
        }
    }
}

@Composable
private fun ScrollCard(index: Int) {
    val palette = listOf("雨后蓝", "天青", "暮紫", "海松")
    val colors = listOf(Color(0xff689ced), Color(0xff55b8cd), Color(0xff9c87d1), Color(0xff65a99b))
    Row(Modifier.fillMaxWidth().background(TeakUI.colors.surface, androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
        .padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Spacer(Modifier.size(22.dp).background(colors[index % colors.size], CircleShape))
        GalleryText(palette[index % palette.size] + " · " + (index + 1))
    }
}
