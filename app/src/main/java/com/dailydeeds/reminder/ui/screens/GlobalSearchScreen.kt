package com.dailydeeds.reminder.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dailydeeds.reminder.model.SearchResultItem
import com.dailydeeds.reminder.model.SearchResultType
import com.dailydeeds.reminder.viewmodel.SearchViewModel
import androidx.compose.ui.res.stringResource
import com.dailydeeds.reminder.R
import com.dailydeeds.reminder.ui.labelRes
import com.dailydeeds.reminder.data.QuranRepository
import com.dailydeeds.reminder.ui.localNumber
import com.dailydeeds.reminder.ui.surahDisplayName
import com.dailydeeds.reminder.ui.surahTitle

@Composable
fun GlobalSearchScreen(
    viewModel: SearchViewModel,
    onNavigateToQuran: (surahNumber: Int, ayahNumber: Int?) -> Unit,
    onNavigateToMafatih: (itemId: String) -> Unit,
    onNavigateToWeekday: (com.dailydeeds.reminder.model.DayContentKind, java.time.DayOfWeek?) -> Unit,
    onNavigateToDeed: (Int) -> Unit,
    onSearchMizan: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    val query by viewModel.query.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val results by viewModel.results.collectAsState()

    ToolScaffold(stringResource(R.string.search_title), onNavigateBack) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { viewModel.onQueryChanged(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.search_hint), textAlign = TextAlign.Start) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = stringResource(R.string.action_search)) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { viewModel.onQueryChanged("") }) {
                        Icon(Icons.Default.Clear, contentDescription = stringResource(R.string.action_clear))
                    }
                }
            },
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(SearchResultType.values()) { filter ->
                FilterChip(
                    selected = filter == selectedFilter,
                    onClick = { viewModel.setFilter(filter) },
                    label = {
                        Text(
                            text = stringResource(filter.labelRes),
                            fontWeight = if (filter == selectedFilter) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (query.isNotBlank() && results.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.search_no_results, query),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(results, key = { it.id }) { item ->
                    SearchResultCard(
                        item = item,
                        onClick = {
                            when (item.type) {
                                SearchResultType.QURAN -> {
                                    if (item.surahNumber != null) {
                                        onNavigateToQuran(item.surahNumber, item.ayahNumber)
                                    }
                                }
                                SearchResultType.MAFATIH, SearchResultType.SAHIFA -> {
                                    if (item.mafatihItemId != null) {
                                        onNavigateToMafatih(item.mafatihItemId)
                                    }
                                }
                                SearchResultType.DEEDS -> item.deedId?.let(onNavigateToDeed)
                                SearchResultType.WEEKDAY -> item.weekdayKind?.let { onNavigateToWeekday(it, item.weekdayDay) }
                                SearchResultType.ALL -> {}
                            }
                        }
                    )
                }

                if (query.isNotBlank()) {
                    item {
                        OutlinedButton(onClick = { onSearchMizan(query) }, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.search_in_mizan, query))
                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
    }
}

@Composable
private fun SearchResultCard(
    item: SearchResultItem,
    onClick: () -> Unit
) {
    val wording = resultWording(item)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = when (item.type) {
                                SearchResultType.QURAN -> MaterialTheme.colorScheme.primaryContainer
                                SearchResultType.MAFATIH, SearchResultType.SAHIFA, SearchResultType.WEEKDAY, SearchResultType.DEEDS -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = stringResource(item.type.labelRes),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = wording.first,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Right
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = wording.second,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp, lineHeight = 22.sp),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Right,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * A result's title and snippet. The repository words Quran results in Arabic, so a surah's name and place are worded
 * here in the app language; an ayah's own text stays as it is, and other results show the book's own titles.
 */
@Composable
private fun resultWording(item: SearchResultItem): Pair<String, String> {
    val number = item.surahNumber
    val surah = remember(number) { number?.let { QuranRepository().getSurahByNumber(it) } }
    if (item.type != SearchResultType.QURAN || surah == null) return item.title to item.snippet
    return if (item.isSurah) {
        surahTitle(surah) to stringResource(
            R.string.quran_surah_meta, stringResource(surah.revelationType.labelRes),
            surah.ayahCount.toString(), surah.juzStart.toString()
        )
    } else {
        stringResource(R.string.favorites_ayah_title, surahDisplayName(surah), localNumber(item.ayahNumber ?: 1)) to item.snippet
    }
}
