package com.example.marketcoinslist.settings.presentation.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.marketcoinslist.core.notification.NotificationInfo
import com.example.marketcoinslist.settings.presentation.SettingsAction
import com.example.marketcoinslist.settings.presentation.SettingsEvent
import com.example.marketcoinslist.settings.presentation.SettingsViewModel
import com.example.marketcoinslist.theme.LossRed
import com.example.marketcoinslist.theme.PrimaryNeon
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import marketcoinslist.shared.generated.resources.Res
import marketcoinslist.shared.generated.resources.ic_close
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = koinViewModel(),
    hazeState: HazeState,
    onShowNotification: (NotificationInfo) -> Unit = {}
) {
    val state by viewModel.observeUiState().collectAsState()

    LaunchedEffect(Unit) {
        viewModel.observeEvent().collect { event ->
            when (event) {
                is SettingsEvent.ShowNotification -> onShowNotification(event.notificationInfo)
            }
        }
    }

    Scaffold(
        containerColor = colorScheme.primary,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primary
                ),
                title = {
                    Text(
                        text = "Settings",
                        color = colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .hazeSource(hazeState)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                colorScheme.primary,
                                colorScheme.surfaceVariant
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                // Section 1: Base Currency
                Text(
                    text = "Base Currency",
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.surface.copy(alpha = 0.8f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        val currencies = listOf("usd", "eur", "rub", "gbp")
                        currencies.forEach { currency ->
                            val isSelected = state.currency.lowercase() == currency
                            FilterChip(
                                selected = isSelected,
                                onClick = { viewModel.handle(SettingsAction.ChangeCurrency(currency)) },
                                label = { Text(currency.uppercase()) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryNeon,
                                    selectedLabelColor = colorScheme.onPrimary
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Section 2: Preferences (DataStore Flow)
                Text(
                    text = "Preferences",
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.surface.copy(alpha = 0.8f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Auto Refresh Market Data",
                                    style = typography.bodyLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = colorScheme.onPrimary
                                )
                                Text(
                                    text = "Fetch updates automatically in background",
                                    style = typography.bodySmall,
                                    color = colorScheme.onSurfaceVariant
                                )
                            }

                            Switch(
                                checked = state.isAutoRefreshEnabled,
                                onCheckedChange = { isChecked ->
                                    viewModel.handle(SettingsAction.ToggleAutoRefresh(isChecked))
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = PrimaryNeon
                                )
                            )
                        }

                        // Animated Visibility for Interval Field when Auto Refresh is Enabled
                        AnimatedVisibility(
                            visible = state.isAutoRefreshEnabled,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf(10, 30, 60, 120).forEach { presetSec ->
                                        val isSelected = state.autoRefreshIntervalSec == presetSec
                                        FilterChip(
                                            selected = isSelected,
                                            onClick = { viewModel.handle(SettingsAction.ChangeAutoRefreshInterval(presetSec)) },
                                            label = { Text("${presetSec}s") },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = PrimaryNeon,
                                                selectedLabelColor = colorScheme.onPrimary
                                            )
                                        )
                                    }
                                }

                                var customSecText by remember(state.autoRefreshIntervalSec) {
                                    mutableStateOf(state.autoRefreshIntervalSec.toString())
                                }

                                OutlinedTextField(
                                    value = customSecText,
                                    onValueChange = { newValue ->
                                        val filtered = newValue.filter { it.isDigit() }
                                        customSecText = filtered
                                        val sec = filtered.toIntOrNull()
                                        if (sec != null && sec in 5..3600) {
                                            viewModel.handle(SettingsAction.ChangeAutoRefreshInterval(sec))
                                        }
                                    },
                                    label = { Text("Interval in seconds (5 - 3600)") },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = PrimaryNeon,
                                        unfocusedBorderColor = colorScheme.outline,
                                        focusedLabelColor = PrimaryNeon,
                                        unfocusedLabelColor = colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Navigation Bar Transparency Slider
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Navigation Glass Opacity",
                                style = typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = colorScheme.onPrimary
                            )
                            Text(
                                text = "${(state.navBarAlpha * 100).toInt()}%",
                                style = typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryNeon
                            )
                        }

                        Slider(
                            value = state.navBarAlpha,
                            onValueChange = { newAlpha ->
                                viewModel.handle(SettingsAction.ChangeNavBarAlpha(newAlpha))
                            },
                            valueRange = 0.05f..1f,
                            colors = SliderDefaults.colors(
                                thumbColor = PrimaryNeon,
                                activeTrackColor = PrimaryNeon,
                                inactiveTrackColor = colorScheme.outline
                            ),
                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Section 3: Data & Cache Management
                Text(
                    text = "Cache Management",
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.surface.copy(alpha = 0.8f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Clear Local Data & Cache",
                            style = typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = colorScheme.onPrimary
                        )
                        Text(
                            text = "Purges asynchronous DataStore preferences & cached market coins.",
                            style = typography.bodySmall,
                            color = colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                        )

                        Button(
                            onClick = { viewModel.handle(SettingsAction.ClearCache) },
                            enabled = !state.isLoading,
                            colors = ButtonDefaults.buttonColors(containerColor = LossRed),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (state.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Clear Cache", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Section 4: App Info
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.surface.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Market Coins KMP v1.0.0",
                            style = typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Powered by Jetpack DataStore Preferences + Kotlin Flow + MVI",
                            style = typography.bodySmall,
                            color = colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(96.dp))
            }
        }
    }
}