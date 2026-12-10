package com.aritxonly.teakui.icons

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.aritxonly.teakui.components.R

/** 预设选定的 Lucide 图标。由 generate_lucide.py 从同一份轮廓生成两种线宽。 */
@Immutable
class TeakDrawableIcons internal constructor(private val bold: Boolean) {
    @get:DrawableRes val ArchiveArrowDown: Int get() = if (bold) R.drawable.origin_hybrid_archive_arrow_down else R.drawable.hybrid_archive_arrow_down
    @get:DrawableRes val ArchiveArrowUp: Int get() = if (bold) R.drawable.origin_hybrid_archive_arrow_up else R.drawable.hybrid_archive_arrow_up
    @get:DrawableRes val Filter: Int get() = if (bold) R.drawable.origin_hybrid_filter else R.drawable.hybrid_filter
    @get:DrawableRes val CirclePlay: Int get() = if (bold) R.drawable.origin_hybrid_circle_play else R.drawable.hybrid_circle_play
    @get:DrawableRes val SquareText: Int get() = if (bold) R.drawable.origin_hybrid_square_text else R.drawable.hybrid_square_text
    @get:DrawableRes val SquarePlay: Int get() = if (bold) R.drawable.origin_hybrid_square_play else R.drawable.hybrid_square_play
    @get:DrawableRes val AtSign: Int get() = if (bold) R.drawable.origin_hybrid_at_sign else R.drawable.hybrid_at_sign
    @get:DrawableRes val ThumbsUp: Int get() = if (bold) R.drawable.origin_hybrid_thumbs_up else R.drawable.hybrid_thumbs_up
    @get:DrawableRes val ThumbsUpFilled: Int get() = if (bold) R.drawable.origin_hybrid_thumbs_up_filled else R.drawable.hybrid_thumbs_up_filled
    @get:DrawableRes val ThumbsDown: Int get() = if (bold) R.drawable.origin_hybrid_thumbs_down else R.drawable.hybrid_thumbs_down
    @get:DrawableRes val ThumbsDownFilled: Int get() = if (bold) R.drawable.origin_hybrid_thumbs_down_filled else R.drawable.hybrid_thumbs_down_filled
    @get:DrawableRes val BookHeadphonesFilled: Int get() = if (bold) R.drawable.origin_hybrid_book_headphones_filled else R.drawable.hybrid_book_headphones_filled
    @get:DrawableRes val CoinsFilled: Int get() = if (bold) R.drawable.origin_hybrid_coins_filled else R.drawable.hybrid_coins_filled
    @get:DrawableRes val SendHorizontalFilled: Int get() = if (bold) R.drawable.origin_hybrid_send_horizontal_filled else R.drawable.hybrid_send_horizontal_filled
    @get:DrawableRes val ZapFilled: Int get() = if (bold) R.drawable.origin_hybrid_zap_filled else R.drawable.hybrid_zap_filled
    @get:DrawableRes val ArrowLeftRight: Int get() = if (bold) R.drawable.origin_hybrid_arrow_left_right else R.drawable.hybrid_arrow_left_right
    @get:DrawableRes val ArrowUp: Int get() = if (bold) R.drawable.origin_hybrid_arrow_up else R.drawable.hybrid_arrow_up
    @get:DrawableRes val Captions: Int get() = if (bold) R.drawable.origin_hybrid_captions else R.drawable.hybrid_captions
    @get:DrawableRes val Cast: Int get() = if (bold) R.drawable.origin_hybrid_cast else R.drawable.hybrid_cast
    @get:DrawableRes val CircleFadingPlay: Int get() = if (bold) R.drawable.origin_hybrid_circle_fading_play else R.drawable.hybrid_circle_fading_play
    @get:DrawableRes val CirclePile: Int get() = if (bold) R.drawable.origin_hybrid_circle_pile else R.drawable.hybrid_circle_pile
    @get:DrawableRes val Clock: Int get() = if (bold) R.drawable.origin_hybrid_clock else R.drawable.hybrid_clock
    @get:DrawableRes val ClockFading: Int get() = if (bold) R.drawable.origin_hybrid_clock_fading else R.drawable.hybrid_clock_fading
    @get:DrawableRes val FaceGrinning: Int get() = if (bold) R.drawable.origin_hybrid_face_grinning else R.drawable.hybrid_face_grinning
    @get:DrawableRes val FaceSlightlyFrowning: Int get() = if (bold) R.drawable.origin_hybrid_face_slightly_frowning else R.drawable.hybrid_face_slightly_frowning
    @get:DrawableRes val Gauge: Int get() = if (bold) R.drawable.origin_hybrid_gauge else R.drawable.hybrid_gauge
    @get:DrawableRes val GraphStar: Int get() = if (bold) R.drawable.origin_hybrid_graph_star else R.drawable.hybrid_graph_star
    @get:DrawableRes val Headphones: Int get() = if (bold) R.drawable.origin_hybrid_headphones else R.drawable.hybrid_headphones
    @get:DrawableRes val LampCeiling: Int get() = if (bold) R.drawable.origin_hybrid_lamp_ceiling else R.drawable.hybrid_lamp_ceiling
    @get:DrawableRes val MirrorRectangular: Int get() = if (bold) R.drawable.origin_hybrid_mirror_rectangular else R.drawable.hybrid_mirror_rectangular
    @get:DrawableRes val Palette: Int get() = if (bold) R.drawable.origin_hybrid_palette else R.drawable.hybrid_palette
    @get:DrawableRes val PictureInPicture2: Int get() = if (bold) R.drawable.origin_hybrid_picture_in_picture_2 else R.drawable.hybrid_picture_in_picture_2
    @get:DrawableRes val Repeat2: Int get() = if (bold) R.drawable.origin_hybrid_repeat_2 else R.drawable.hybrid_repeat_2
    @get:DrawableRes val Send: Int get() = if (bold) R.drawable.origin_hybrid_send else R.drawable.hybrid_send
    @get:DrawableRes val Star: Int get() = if (bold) R.drawable.origin_hybrid_star else R.drawable.hybrid_star
    @get:DrawableRes val StarFilled: Int get() = if (bold) R.drawable.origin_hybrid_star_filled else R.drawable.hybrid_star_filled
    @get:DrawableRes val Sun: Int get() = if (bold) R.drawable.origin_hybrid_sun else R.drawable.hybrid_sun
    @get:DrawableRes val Timer: Int get() = if (bold) R.drawable.origin_hybrid_timer else R.drawable.hybrid_timer
    @get:DrawableRes val Users: Int get() = if (bold) R.drawable.origin_hybrid_users else R.drawable.hybrid_users
    @get:DrawableRes val Volume1: Int get() = if (bold) R.drawable.origin_hybrid_volume_1 else R.drawable.hybrid_volume_1
    @get:DrawableRes val ArrowUpToLine: Int get() = if (bold) R.drawable.origin_hybrid_arrow_up_to_line else R.drawable.hybrid_arrow_up_to_line
    @get:DrawableRes val ArrowDownToLine: Int get() = if (bold) R.drawable.origin_hybrid_arrow_down_to_line else R.drawable.hybrid_arrow_down_to_line
    @get:DrawableRes val LocateFixedFilled: Int get() = if (bold) R.drawable.origin_hybrid_locate_fixed_filled else R.drawable.hybrid_locate_fixed_filled
    @get:DrawableRes val ChevronDown: Int get() = if (bold) R.drawable.origin_hybrid_chevron_down else R.drawable.hybrid_chevron_down

    @DrawableRes fun like(selected: Boolean): Int = if (selected) ThumbsUpFilled else ThumbsUp
    @DrawableRes fun dislike(selected: Boolean): Int = if (selected) ThumbsDownFilled else ThumbsDown
}
