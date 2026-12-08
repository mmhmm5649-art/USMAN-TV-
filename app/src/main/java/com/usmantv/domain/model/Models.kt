package com.usmantv.domain.model

enum class Language(val label: String) {
    TELUGU("Telugu"), HINDI("Hindi"), TAMIL("Tamil"), MALAYALAM("Malayalam"), ENGLISH("English"), OTHER("Other")
}

enum class MediaKind { MOVIE, SERIES }

/** Metadata only. Having a CatalogTitle does NOT mean it is playable. */
data class CatalogTitle(
    val id: String,
    val name: String,
    val year: Int,
    val language: Language,
    val kind: MediaKind,
    val overview: String = ""
)

data class TitleRow(val title: String, val items: List<CatalogTitle>)
