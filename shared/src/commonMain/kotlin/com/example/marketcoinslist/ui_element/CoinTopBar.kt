package com.example.marketcoinslist.ui_element

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.marketcoinslist.coins.presentation.FilterType
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import marketcoinslist.shared.generated.resources.Res
import marketcoinslist.shared.generated.resources.all
import marketcoinslist.shared.generated.resources.gainers
import marketcoinslist.shared.generated.resources.losers
import marketcoinslist.shared.generated.resources.market_coins_title
import marketcoinslist.shared.generated.resources.top_fifty
import org.jetbrains.compose.resources.stringResource

import androidx.compose.material3.IconButton

@Composable
fun CoinTopBar(
    title: String,
    hazeState: HazeState,
    filterType: FilterType,
    onClickFilterChip: (FilterType) -> Unit
) {
    Column {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorScheme.primary
            ),
            title = {
                Text(
                    text = title,
                    color = colorScheme.onPrimary
                )
            }
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .hazeSource(hazeState),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                val isSelectedAll = filterType == FilterType.ALL
                FilterChip(
                    selected = isSelectedAll,
                    onClick = { onClickFilterChip(FilterType.ALL) },
                    shape = RoundedCornerShape(percent = 50),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelectedAll,
                        borderColor = colorScheme.outline,
                        selectedBorderColor = colorScheme.onSurfaceVariant,
                        selectedBorderWidth = 2.dp,
                        borderWidth = 1.dp
                    ),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = colorScheme.surface,
                        selectedContainerColor = colorScheme.surfaceVariant,
                        labelColor = colorScheme.onSurface,
                        selectedLabelColor = colorScheme.onSurfaceVariant
                    ),
                    label = {
                        Text(
                            text = stringResource(Res.string.all),
                            style = typography.labelMedium
                        )
                    }
                )
            }
            item {
                val isSelectedTop50 = filterType == FilterType.TOP_50
                FilterChip(
                    selected = isSelectedTop50,
                    onClick = { onClickFilterChip(FilterType.TOP_50) },
                    shape = RoundedCornerShape(percent = 50),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelectedTop50,
                        borderColor = colorScheme.outline,
                        selectedBorderColor = colorScheme.onSurfaceVariant,
                        selectedBorderWidth = 2.dp,
                        borderWidth = 1.dp
                    ),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = colorScheme.surface,
                        selectedContainerColor = colorScheme.surfaceVariant,
                        labelColor = colorScheme.onSurface,
                        selectedLabelColor = colorScheme.onSurfaceVariant
                    ),
                    label = {
                        Text(
                            text = stringResource(Res.string.top_fifty),
                            style = typography.labelMedium
                        )
                    }
                )
            }
            item {
                val isSelectedGainers = filterType == FilterType.GAINERS
                FilterChip(
                    selected = isSelectedGainers,
                    onClick = { onClickFilterChip(FilterType.GAINERS) },
                    shape = RoundedCornerShape(percent = 50),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelectedGainers,
                        borderColor = colorScheme.outline,
                        selectedBorderColor = colorScheme.onSurfaceVariant,
                        selectedBorderWidth = 2.dp,
                        borderWidth = 1.dp
                    ),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = colorScheme.surface,
                        selectedContainerColor = colorScheme.surfaceVariant,
                        labelColor = colorScheme.onSurface,
                        selectedLabelColor = colorScheme.onSurfaceVariant
                    ),
                    label = {
                        Text(
                            text = stringResource(Res.string.gainers),
                            style = typography.labelMedium
                        )
                    }
                )
            }
            item {
                val isSelectedLosers = filterType == FilterType.LOSERS
                FilterChip(
                    selected = isSelectedLosers,
                    onClick = { onClickFilterChip(FilterType.LOSERS) },
                    shape = RoundedCornerShape(percent = 50),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelectedLosers,
                        borderColor = colorScheme.outline,
                        selectedBorderColor = colorScheme.onSurfaceVariant,
                        selectedBorderWidth = 2.dp,
                        borderWidth = 1.dp
                    ),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = colorScheme.surface,
                        selectedContainerColor = colorScheme.surfaceVariant,
                        labelColor = colorScheme.onSurface,
                        selectedLabelColor = colorScheme.onSurfaceVariant
                    ),
                    label = {
                        Text(
                            text = stringResource(Res.string.losers),
                            style = typography.labelMedium
                        )
                    }
                )
            }
        }
    }
}
