package com.aritxonly.teakui.icons

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.vector.ImageVector
import com.aritxonly.teakui.LocalTeakThemeMode
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.icons.lucide.LucideCatalog
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.*
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.ArrowRight
import top.yukonga.miuix.kmp.icon.basic.SearchCleanup
import top.yukonga.miuix.kmp.icon.extended.*

/** 按当前主题选取轮廓。布局、颜色和无障碍说明由图标所在的控件持有。 */
@Immutable
class AdaptiveTeakUIIcons private constructor(private val mode: ThemeMode) {
    val lucide = if (mode == ThemeMode.Origin) LucideCatalog.Bold else LucideCatalog.Regular
    val drawables = TeakDrawableIcons(mode == ThemeMode.Origin)

    val Add: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Add
        ThemeMode.Origin -> MiuixIcons.Demibold.Add
        else -> MiuixIcons.Regular.Add
    }
    val Album: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Album
        ThemeMode.Origin -> MiuixIcons.Demibold.Album
        else -> MiuixIcons.Regular.Album
    }
    val All: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.All
        ThemeMode.Origin -> MiuixIcons.Demibold.All
        else -> MiuixIcons.Regular.All
    }
    val Background: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Background
        ThemeMode.Origin -> MiuixIcons.Demibold.Background
        else -> MiuixIcons.Regular.Background
    }
    val BankCards: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.BankCards
        ThemeMode.Origin -> MiuixIcons.Demibold.BankCards
        else -> MiuixIcons.Regular.BankCards
    }
    val Blocklist: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Blocklist
        ThemeMode.Origin -> MiuixIcons.Demibold.Blocklist
        else -> MiuixIcons.Regular.Blocklist
    }
    val Back: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Back
        ThemeMode.Origin -> MiuixIcons.Demibold.ChevronBackward
        else -> MiuixIcons.Regular.ChevronBackward
    }
    val ChevronBackward: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ChevronBackward
        ThemeMode.Origin -> MiuixIcons.Demibold.ChevronBackward
        else -> MiuixIcons.Regular.ChevronBackward
    }
    val ChevronForward: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ChevronForward
        ThemeMode.Origin -> MiuixIcons.Demibold.ChevronForward
        else -> MiuixIcons.Regular.ChevronForward
    }
    val Close: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Close
        ThemeMode.Origin -> MiuixIcons.Demibold.Close
        else -> MiuixIcons.Regular.Close
    }
    val Community: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Community
        ThemeMode.Origin -> MiuixIcons.Demibold.Community
        else -> MiuixIcons.Regular.Community
    }
    val ContactsBook: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ContactsBook
        ThemeMode.Origin -> MiuixIcons.Demibold.ContactsBook
        else -> MiuixIcons.Regular.ContactsBook
    }
    val ContactsCircle: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ContactsCircle
        ThemeMode.Origin -> MiuixIcons.Demibold.ContactsCircle
        else -> MiuixIcons.Regular.ContactsCircle
    }
    val Copy: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Copy
        ThemeMode.Origin -> MiuixIcons.Demibold.Copy
        else -> MiuixIcons.Regular.Copy
    }
    val Delete: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Delete
        ThemeMode.Origin -> MiuixIcons.Demibold.Delete
        else -> MiuixIcons.Regular.Delete
    }
    val Download: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Download
        ThemeMode.Origin -> MiuixIcons.Demibold.Download
        else -> MiuixIcons.Regular.Download
    }
    val ExpandMore: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ExpandMore
        ThemeMode.Origin -> MiuixIcons.Demibold.ExpandMore
        else -> MiuixIcons.Regular.ExpandMore
    }
    val Filter: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Filter
        ThemeMode.Origin -> MiuixIcons.Demibold.Filter
        else -> MiuixIcons.Regular.Filter
    }
    val Folder: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Folder
        ThemeMode.Origin -> MiuixIcons.Demibold.Folder
        else -> MiuixIcons.Regular.Folder
    }
    val Home: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Home
        ThemeMode.Origin -> MiuixIcons.Demibold.Home
        else -> MiuixIcons.Regular.Home
    }
    val Image: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Image
        ThemeMode.Origin -> MiuixIcons.Demibold.Image
        else -> MiuixIcons.Regular.Image
    }
    val Info: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Info
        ThemeMode.Origin -> MiuixIcons.Demibold.Info
        else -> MiuixIcons.Regular.Info
    }
    val Link: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Link
        ThemeMode.Origin -> MiuixIcons.Demibold.Link
        else -> MiuixIcons.Regular.Link
    }
    val Lock: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Lock
        ThemeMode.Origin -> MiuixIcons.Demibold.Lock
        else -> MiuixIcons.Regular.Lock
    }
    val Messages: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Messages
        ThemeMode.Origin -> MiuixIcons.Demibold.Messages
        else -> MiuixIcons.Regular.Messages
    }
    val More: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.More
        ThemeMode.Origin -> MiuixIcons.Demibold.More
        else -> MiuixIcons.Regular.More
    }
    val Ok: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Ok
        ThemeMode.Origin -> MiuixIcons.Demibold.Ok
        else -> MiuixIcons.Regular.Ok
    }
    val Phone: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Phone
        ThemeMode.Origin -> MiuixIcons.Demibold.Phone
        else -> MiuixIcons.Regular.Phone
    }
    val Play: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Play
        ThemeMode.Origin -> MiuixIcons.Demibold.Play
        else -> MiuixIcons.Regular.Play
    }
    val Playlist: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Playlist
        ThemeMode.Origin -> MiuixIcons.Demibold.Playlist
        else -> MiuixIcons.Regular.Playlist
    }
    val Promotions: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Promotions
        ThemeMode.Origin -> MiuixIcons.Demibold.Promotions
        else -> MiuixIcons.Regular.Promotions
    }
    val Recent: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Recent
        ThemeMode.Origin -> MiuixIcons.Demibold.Recent
        else -> MiuixIcons.Regular.Recent
    }
    val Refresh: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Refresh
        ThemeMode.Origin -> MiuixIcons.Demibold.Refresh
        else -> MiuixIcons.Regular.Refresh
    }
    val Reply: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Reply
        ThemeMode.Origin -> MiuixIcons.Demibold.Reply
        else -> MiuixIcons.Regular.Reply
    }
    val Report: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Report
        ThemeMode.Origin -> MiuixIcons.Demibold.Report
        else -> MiuixIcons.Regular.Report
    }
    val Reset: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Reset
        ThemeMode.Origin -> MiuixIcons.Demibold.Reset
        else -> MiuixIcons.Regular.Reset
    }
    val RotateLeft: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.RotateLeft
        ThemeMode.Origin -> MiuixIcons.Demibold.RotateLeft
        else -> MiuixIcons.Regular.RotateLeft
    }
    val ScreenMirroring: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ScreenMirroring
        ThemeMode.Origin -> MiuixIcons.Demibold.ScreenMirroring
        else -> MiuixIcons.Regular.ScreenMirroring
    }
    val Search: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Search
        ThemeMode.Origin -> MiuixIcons.Demibold.Search
        else -> MiuixIcons.Regular.Search
    }
    val SearchDevice: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.SearchDevice
        ThemeMode.Origin -> MiuixIcons.Demibold.SearchDevice
        else -> MiuixIcons.Regular.SearchDevice
    }
    val Send: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Send
        ThemeMode.Origin -> MiuixIcons.Demibold.Send
        else -> MiuixIcons.Regular.Send
    }
    val Settings: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Settings
        ThemeMode.Origin -> MiuixIcons.Demibold.Settings
        else -> MiuixIcons.Regular.Settings
    }
    val Tune: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Tune
        ThemeMode.Origin -> MiuixIcons.Demibold.Tune
        else -> MiuixIcons.Regular.Tune
    }
    val Undo: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Undo
        ThemeMode.Origin -> MiuixIcons.Demibold.Undo
        else -> MiuixIcons.Regular.Undo
    }
    val Unlock: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Unlock
        ThemeMode.Origin -> MiuixIcons.Demibold.Unlock
        else -> MiuixIcons.Regular.Unlock
    }
    val VolumeOff: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.VolumeOff
        ThemeMode.Origin -> MiuixIcons.Demibold.VolumeOff
        else -> MiuixIcons.Regular.VolumeOff
    }
    val VolumeUp: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.VolumeUp
        ThemeMode.Origin -> MiuixIcons.Demibold.VolumeUp
        else -> MiuixIcons.Regular.VolumeUp
    }
    val Share: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Share
        ThemeMode.Origin -> MiuixIcons.Demibold.Share
        else -> MiuixIcons.Medium.Share
    }
    val ArrowRight: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.ChevronForward
        ThemeMode.Origin -> MiuixIcons.Demibold.ChevronForward
        else -> MiuixIcons.Basic.ArrowRight
    }
    val SearchCleanup: ImageVector get() = when (mode) {
        ThemeMode.Color -> COUIIcons.Clear
        else -> MiuixIcons.Basic.SearchCleanup
    }

    companion object {
        val Hyper = AdaptiveTeakUIIcons(ThemeMode.Hyper)
        val Color = AdaptiveTeakUIIcons(ThemeMode.Color)
        val Origin = AdaptiveTeakUIIcons(ThemeMode.Origin)

        fun forTheme(mode: ThemeMode): AdaptiveTeakUIIcons = when (mode) {
            ThemeMode.Origin -> Origin
            ThemeMode.Color -> Color
            else -> Hyper
        }

        val current: AdaptiveTeakUIIcons
            @Composable get() = forTheme(LocalTeakThemeMode.current)
    }
}
