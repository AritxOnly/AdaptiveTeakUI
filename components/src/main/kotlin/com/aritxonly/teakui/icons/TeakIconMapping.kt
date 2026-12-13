package com.aritxonly.teakui.icons

import androidx.compose.ui.graphics.vector.ImageVector
import com.aritxonly.teakui.ThemeMode
import com.aritxonly.teakui.icons.lucide.Fullscreen
import com.aritxonly.teakui.icons.lucide.HouseFilled
import com.aritxonly.teakui.icons.lucide.LucideCatalog
import com.aritxonly.teakui.icons.lucide.SendHorizontal
import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.*
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.ArrowRight
import top.yukonga.miuix.kmp.icon.basic.SearchCleanup
import top.yukonga.miuix.kmp.icon.extended.*

internal enum class TeakIconMapping(
    val weights: MiuixFamily,
    val standard: () -> ImageVector,
    val nativeColor: () -> ImageVector,
    val origin: () -> ImageVector = standard,
    val keepColor: Boolean = false,
) {
    Add(MiuixFamily.Add, { MiuixIcons.Regular.Add }, { COUIIcons.Add }, { MiuixIcons.Demibold.Add }),
    Album(MiuixFamily.Album, { MiuixIcons.Regular.Album }, { COUIIcons.Album }, { MiuixIcons.Demibold.Album }),
    All(MiuixFamily.All, { MiuixIcons.Regular.All }, { COUIIcons.All }, { MiuixIcons.Demibold.All }),
    Background(MiuixFamily.Background, { MiuixIcons.Regular.Background }, { COUIIcons.Background }, { MiuixIcons.Demibold.Background }),
    BankCards(MiuixFamily.BankCards, { MiuixIcons.Regular.BankCards }, { COUIIcons.BankCards }, { MiuixIcons.Demibold.BankCards }),
    Blocklist(MiuixFamily.Blocklist, { MiuixIcons.Regular.Blocklist }, { COUIIcons.Blocklist }, { MiuixIcons.Demibold.Blocklist }),
    Back(MiuixFamily.ChevronBackward, { MiuixIcons.Regular.ChevronBackward }, { COUIIcons.Back }, { MiuixIcons.Demibold.ChevronBackward }),
    ChevronBackward(MiuixFamily.ChevronBackward, { MiuixIcons.Regular.ChevronBackward }, { COUIIcons.ChevronBackward }, { MiuixIcons.Demibold.ChevronBackward }),
    ChevronForward(MiuixFamily.ChevronForward, { MiuixIcons.Regular.ChevronForward }, { COUIIcons.ChevronForward }, { MiuixIcons.Demibold.ChevronForward }),
    Close(MiuixFamily.Close, { MiuixIcons.Regular.Close }, { COUIIcons.Close }, { MiuixIcons.Demibold.Close }),
    Community(MiuixFamily.Community, { MiuixIcons.Regular.Community }, { COUIIcons.Community }, { MiuixIcons.Demibold.Community }),
    ContactsBook(MiuixFamily.ContactsBook, { MiuixIcons.Regular.ContactsBook }, { COUIIcons.Contacts }, { MiuixIcons.Demibold.ContactsBook }),
    ContactsCircle(MiuixFamily.ContactsCircle, { MiuixIcons.Regular.ContactsCircle }, { COUIIcons.ContactsCircle }, { MiuixIcons.Demibold.ContactsCircle }),
    Copy(MiuixFamily.Copy, { MiuixIcons.Regular.Copy }, { COUIIcons.Copy }, { MiuixIcons.Demibold.Copy }),
    Delete(MiuixFamily.Delete, { MiuixIcons.Regular.Delete }, { COUIIcons.Delete }, { MiuixIcons.Demibold.Delete }),
    Download(MiuixFamily.Download, { MiuixIcons.Regular.Download }, { COUIIcons.Download }, { MiuixIcons.Demibold.Download }),
    ExpandMore(MiuixFamily.ExpandMore, { MiuixIcons.Regular.ExpandMore }, { LucideCatalog.Regular.Fullscreen }, { MiuixIcons.Demibold.ExpandMore }),
    Filter(MiuixFamily.Filter, { MiuixIcons.Regular.Filter }, { COUIIcons.Filter }, { MiuixIcons.Demibold.Filter }),
    Folder(MiuixFamily.Folder, { MiuixIcons.Regular.Folder }, { COUIIcons.Folder }, { MiuixIcons.Demibold.Folder }),
    Home(MiuixFamily.Home, { MiuixIcons.Regular.Home }, { LucideCatalog.Regular.HouseFilled }, { MiuixIcons.Demibold.Home }),
    Image(MiuixFamily.Image, { MiuixIcons.Regular.Image }, { COUIIcons.Photos }, { MiuixIcons.Demibold.Image }),
    Info(MiuixFamily.Info, { MiuixIcons.Regular.Info }, { COUIIcons.Info }, { MiuixIcons.Demibold.Info }),
    Link(MiuixFamily.Link, { MiuixIcons.Regular.Link }, { COUIIcons.Link }, { MiuixIcons.Demibold.Link }),
    Lock(MiuixFamily.Lock, { MiuixIcons.Regular.Lock }, { COUIIcons.Lock }, { MiuixIcons.Demibold.Lock }),
    Messages(MiuixFamily.Messages, { MiuixIcons.Regular.Messages }, { COUIIcons.Messages }, { MiuixIcons.Demibold.Messages }),
    More(MiuixFamily.More, { MiuixIcons.Regular.More }, { COUIIcons.More }, { MiuixIcons.Demibold.More }),
    Ok(MiuixFamily.Ok, { MiuixIcons.Regular.Ok }, { COUIIcons.Ok }, { MiuixIcons.Demibold.Ok }),
    Phone(MiuixFamily.Phone, { MiuixIcons.Regular.Phone }, { COUIIcons.Phone }, { MiuixIcons.Demibold.Phone }, keepColor = true),
    Play(MiuixFamily.Play, { MiuixIcons.Regular.Play }, { COUIIcons.Play }, { MiuixIcons.Demibold.Play }, keepColor = true),
    Playlist(MiuixFamily.Playlist, { MiuixIcons.Regular.Playlist }, { COUIIcons.Playlist }, { MiuixIcons.Demibold.Playlist }),
    Promotions(MiuixFamily.Promotions, { MiuixIcons.Regular.Promotions }, { COUIIcons.NotesFill }, { MiuixIcons.Demibold.Promotions }),
    Recent(MiuixFamily.Recent, { MiuixIcons.Regular.Recent }, { COUIIcons.Recent }, { MiuixIcons.Demibold.Recent }, keepColor = true),
    Refresh(MiuixFamily.Refresh, { MiuixIcons.Regular.Refresh }, { COUIIcons.Refresh }, { MiuixIcons.Demibold.Refresh }),
    Reply(MiuixFamily.Reply, { MiuixIcons.Regular.Reply }, { COUIIcons.Reply }, { MiuixIcons.Demibold.Reply }),
    Report(MiuixFamily.Report, { MiuixIcons.Regular.Report }, { COUIIcons.Report }, { MiuixIcons.Demibold.Report }, keepColor = true),
    Reset(MiuixFamily.Reset, { MiuixIcons.Regular.Reset }, { COUIIcons.Reset }, { MiuixIcons.Demibold.Reset }),
    RotateLeft(MiuixFamily.RotateLeft, { MiuixIcons.Regular.RotateLeft }, { COUIIcons.RotateLeft }, { MiuixIcons.Demibold.RotateLeft }),
    ScreenMirroring(MiuixFamily.ScreenMirroring, { MiuixIcons.Regular.ScreenMirroring }, { COUIIcons.ScreenMirroring }, { MiuixIcons.Demibold.ScreenMirroring }),
    Search(MiuixFamily.Search, { MiuixIcons.Regular.Search }, { COUIIcons.Search }, { MiuixIcons.Demibold.Search }),
    SearchDevice(MiuixFamily.SearchDevice, { MiuixIcons.Regular.SearchDevice }, { COUIIcons.SearchDevice }, { MiuixIcons.Demibold.SearchDevice }),
    Send(MiuixFamily.Send, { MiuixIcons.Regular.Send }, { LucideCatalog.Regular.SendHorizontal }, { MiuixIcons.Demibold.Send }),
    Settings(MiuixFamily.Settings, { MiuixIcons.Regular.Settings }, { COUIIcons.Settings }, { MiuixIcons.Demibold.Settings }),
    Tune(MiuixFamily.Tune, { MiuixIcons.Regular.Tune }, { COUIIcons.Tune }, { MiuixIcons.Demibold.Tune }),
    Undo(MiuixFamily.Undo, { MiuixIcons.Regular.Undo }, { COUIIcons.Undo }, { MiuixIcons.Demibold.Undo }),
    Unlock(MiuixFamily.Unlock, { MiuixIcons.Regular.Unlock }, { COUIIcons.Unlock }, { MiuixIcons.Demibold.Unlock }),
    VolumeOff(MiuixFamily.VolumeOff, { MiuixIcons.Regular.VolumeOff }, { COUIIcons.VolumeOff }, { MiuixIcons.Demibold.VolumeOff }),
    VolumeUp(MiuixFamily.VolumeUp, { MiuixIcons.Regular.VolumeUp }, { COUIIcons.VolumeUp }, { MiuixIcons.Demibold.VolumeUp }),
    Share(MiuixFamily.Share, { MiuixIcons.Medium.Share }, { COUIIcons.Share }, { MiuixIcons.Demibold.Share }),
    ArrowRight(MiuixFamily.ChevronForward, { MiuixIcons.Basic.ArrowRight }, { COUIIcons.ChevronForward }, { MiuixIcons.Demibold.ChevronForward }),
    SearchCleanup(MiuixFamily.Clear, { MiuixIcons.Basic.SearchCleanup }, { COUIIcons.Clear });

    fun resolve(mode: ThemeMode): ImageVector = when (mode) {
        ThemeMode.Origin -> origin()
        ThemeMode.Color -> if (keepColor) standard() else nativeColor()
        else -> standard()
    }

    // 返回和上一项共享 MIUIX 字形，但切回 COUI 时必须保留原语义。
    private fun weightedIcon(band: IconWeightBand): ImageVector {
        if (this != Back) return weights.at(band)
        return synchronized(backWeights) {
            backWeights.getOrPut(band) { weights.at(band).withSemanticName("Back." + band.name) }
        }
    }

    companion object {
        private val backWeights = java.util.EnumMap<IconWeightBand, ImageVector>(IconWeightBand::class.java)
        private val byName = entries.associateBy { it.name }

        // 两个 Basic 入口的 COUI 名与语义名不同。
        private fun mappingOf(vector: ImageVector): TeakIconMapping? {
            val name = vector.name.substringBefore('.')
            val key = byName[name] ?: if (name == "Clear") SearchCleanup else return null
            if (vector === key.standard() || vector === key.origin() || vector === key.nativeColor()) return key
            if (key == Back && synchronized(backWeights) { backWeights.values.any { it === vector } }) return Back
            return key.takeIf { it.weights.owns(vector) }
        }

        fun enforce(vector: ImageVector, mode: ThemeMode): ImageVector {
            if (mode != ThemeMode.Color) return vector
            return vector.transformUnscaled { source ->
                mappingOf(source)?.let { key -> if (key.keepColor) source else key.nativeColor() } ?: source
            }
        }

        fun weighted(vector: ImageVector, weight: Int): ImageVector {
            val band = IconWeightBand.nearest(weight)
            return vector.transformUnscaled { source ->
                mappingOf(source)?.weightedIcon(band)
                    ?: com.aritxonly.teakui.icons.lucide.LucideCatalog.withWeight(source, weight)
            }
        }
    }
}
