package com.usmantv.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import com.usmantv.domain.model.CatalogTitle
import com.usmantv.ui.theme.UsmanColors

/** Poster placeholder (gradient). Real TMDB artwork replaces this in Phase 2. */
@Composable
fun PosterCard(title: CatalogTitle, onClick: () -> Unit = {}) {
    FocusCard(modifier = Modifier.size(width = 150.dp, height = 225.dp), onClick = onClick) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(UsmanColors.VioletDeep, UsmanColors.Surface))
            )
        )
        Column(Modifier.align(Alignment.BottomStart).padding(10.dp)) {
            Text(title.name, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                color = UsmanColors.TextPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text("${title.year} • ${title.language.label}", fontSize = 11.sp, color = UsmanColors.TextSecondary)
        }
    }
}
