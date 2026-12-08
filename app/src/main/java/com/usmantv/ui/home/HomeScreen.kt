package com.usmantv.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import com.usmantv.data.provider.SamplePlaceholderData
import com.usmantv.domain.model.CatalogTitle
import com.usmantv.ui.components.FocusCard
import com.usmantv.ui.components.PosterCard
import com.usmantv.ui.theme.UsmanColors

@Composable
fun HomeScreen() {
    val rows = remember { SamplePlaceholderData.rows() }
    val heroFocus = remember { FocusRequester() }
    LaunchedEffect(Unit) { heroFocus.requestFocus() }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(UsmanColors.Amoled),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 48.dp)
    ) {
        item { Hero(SamplePlaceholderData.featured(), heroFocus) }
        items(rows, key = { it.title }) { row ->
            Column {
                Text(row.title, fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    color = UsmanColors.TextPrimary, modifier = Modifier.padding(start = 48.dp, bottom = 12.dp))
                LazyRow(
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 48.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(row.items, key = { it.id }) { PosterCard(it) }
                }
            }
        }
        item {
            Text("USMAN TV • Created by Usman • Layout preview with sample entries, not real catalog data.",
                fontSize = 12.sp, color = UsmanColors.TextSecondary,
                modifier = Modifier.padding(start = 48.dp))
        }
    }
}

@Composable
private fun Hero(title: CatalogTitle, focus: FocusRequester) {
    Box(
        Modifier.fillMaxWidth().height(340.dp).background(
            Brush.horizontalGradient(listOf(UsmanColors.VioletDeep, UsmanColors.Amoled))
        )
    ) {
        Column(Modifier.align(Alignment.BottomStart).padding(start = 48.dp, bottom = 32.dp).width(520.dp)) {
            Text("USMAN TV", fontSize = 14.sp, color = UsmanColors.VioletGlow, fontWeight = FontWeight.Bold)
            Text(title.name, fontSize = 40.sp, fontWeight = FontWeight.Black, color = UsmanColors.TextPrimary)
            Text(title.overview, fontSize = 15.sp, color = UsmanColors.TextSecondary,
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp))
            FocusCard(modifier = Modifier.focusRequester(focus).width(160.dp).height(48.dp)) {
                Box(Modifier.fillMaxSize().background(UsmanColors.Violet), contentAlignment = Alignment.Center) {
                    Text("Details", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = androidx.compose.ui.graphics.Color.White)
                }
            }
        }
    }
}
