package com.usmantv.domain.model

/** Licensing/attribution stored with every playable source. */
data class LicenseInfo(
    val licenseName: String,        // e.g. "Public Domain", "CC BY 4.0", "Provider terms"
    val attribution: String,        // text that must be displayed
    val sourceUrl: String,          // where the permission/licence can be verified
    val permitsStreaming: Boolean
)

enum class StreamFormat { HLS, DASH, MP4 }

/**
 * A stream we are authorized to play. `verifiedHeight` is the height measured from the
 * actual manifest/track, or null if unknown. Quality labels are derived only from it.
 */
data class PlayableSource(
    val url: String,
    val format: StreamFormat,
    val license: LicenseInfo,
    val verifiedHeight: Int? = null
)

/** UI label for resolution. Never claims more than what was verified. */
fun qualityLabel(verifiedHeight: Int?): String? = when {
    verifiedHeight == null -> null
    verifiedHeight >= 2160 -> "4K"
    verifiedHeight >= 1080 -> "1080p"
    verifiedHeight >= 720 -> "720p"
    verifiedHeight >= 480 -> "480p"
    else -> "${verifiedHeight}p"
}
