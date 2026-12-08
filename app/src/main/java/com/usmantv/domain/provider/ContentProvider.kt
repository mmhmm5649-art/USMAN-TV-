package com.usmantv.domain.provider

import com.usmantv.domain.model.CatalogTitle
import com.usmantv.domain.model.PlayableSource

enum class ProviderKind {
    PUBLIC_DOMAIN, CREATIVE_COMMONS, INTERNET_ARCHIVE, OFFICIAL_FREE_OTT, LICENSED, USER_LIBRARY, METADATA_ONLY
}

/**
 * A source of titles and, where legally allowed, playable streams.
 * Implementations must use official APIs / licensed feeds / legally free sources only.
 * No scraping, no paywall or DRM circumvention.
 */
interface ContentProvider {
    val id: String
    val displayName: String
    val kind: ProviderKind

    suspend fun browse(): List<CatalogTitle>

    /** Returns null when no authorized stream exists (the UI must then not offer Play). */
    suspend fun resolvePlayable(titleId: String): PlayableSource?
}
