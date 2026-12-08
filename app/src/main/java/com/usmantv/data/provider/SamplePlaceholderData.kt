package com.usmantv.data.provider

import com.usmantv.domain.model.CatalogTitle
import com.usmantv.domain.model.Language
import com.usmantv.domain.model.MediaKind
import com.usmantv.domain.model.TitleRow

/**
 * Layout-preview entries for Phase 1 only (clearly invented names, no real films or logos).
 * Replaced by TMDB data in Phase 2.
 */
object SamplePlaceholderData {
    fun featured() = CatalogTitle(
        "hero", "Featured Title Slot", 2026, Language.ENGLISH, MediaKind.MOVIE,
        "This banner will show real trending titles with TMDB backdrops in Phase 2."
    )

    private fun fill(prefix: String, lang: Language, n: Int = 12) =
        (1..n).map { CatalogTitle("$prefix-$it", "$prefix Title $it", 2020 + it % 7, lang, MediaKind.MOVIE) }

    fun rows() = listOf(
        TitleRow("Trending", fill("Trending", Language.ENGLISH)),
        TitleRow("Popular", fill("Popular", Language.ENGLISH)),
        TitleRow("New Releases", fill("New", Language.ENGLISH)),
        TitleRow("Telugu", fill("Telugu", Language.TELUGU)),
        TitleRow("Hindi", fill("Hindi", Language.HINDI)),
        TitleRow("Tamil", fill("Tamil", Language.TAMIL)),
        TitleRow("Malayalam", fill("Malayalam", Language.MALAYALAM)),
        TitleRow("English", fill("English", Language.ENGLISH))
    )
}
