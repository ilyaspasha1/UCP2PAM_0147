package com.ilyas.ternakku.ui.screen.hewan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ilyas.ternakku.data.model.response.Hewan
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel
import com.ilyas.ternakku.utils.UIState
import java.text.NumberFormat
import java.util.Locale

import com.ilyas.ternakku.utils.LocalAppStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HewanViewModel,
    currentLanguage: String,
    onToggleLanguage: () -> Unit,
    onNavigateToDetail: (Int) -> Unit,
    onNavigateToForm: () -> Unit,
    onLogout: () -> Unit
) {
    val hewanListState by viewModel.hewanListState.collectAsState()
    val strings = LocalAppStrings.current

    // Refresh automatically when screen is visible
    LaunchedEffect(Unit) {
        viewModel.getHewanList(strings)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.livestockList, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
                actions = {
                    TextButton(onClick = onToggleLanguage) {
                        Text(if (currentLanguage == "id") "EN" else "ID", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                    IconButton(onClick = { viewModel.getHewanList(strings) }) {
                        Icon(imageVector = Icons.Filled.Refresh, contentDescription = strings.refresh)
                    }
                    TextButton(onClick = onLogout) {
                        Text(strings.logout, color = MaterialTheme.colorScheme.error)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToForm,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = strings.addLivestock)
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = hewanListState) {
                is UIState.Idle, is UIState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is UIState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(16.dp)
                        )
                        Button(onClick = { viewModel.getHewanList(strings) }) {
                            Text(strings.retry)
                        }
                    }
                }
                is UIState.Success -> {
                    if (state.data.isEmpty()) {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh, // Placeholder for actual graphic
                                contentDescription = null,
                                modifier = Modifier.size(64.dp).padding(bottom = 16.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            )
                            Text(
                                text = strings.noData,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(state.data) { hewan ->
                                HewanCard(hewan = hewan, onNavigateToDetail = onNavigateToDetail)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HewanCard(hewan: Hewan, onNavigateToDetail: (Int) -> Unit) {
    val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    val strings = LocalAppStrings.current
    
    Card(
        onClick = { onNavigateToDetail(hewan.id) },
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = hewan.nama,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = if (hewan.status == "tersedia") MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = strings.translateStatus(hewan.status),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (hewan.status == "tersedia") MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "${strings.typeLabel}${hewan.jenis}", style = MaterialTheme.typography.bodyMedium)
            Text(
                text = "${strings.priceLabel}${formatRupiah.format(hewan.harga)}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            hewan.tanggalLahir?.let {
                Text(text = "${strings.birthDateLabel}$it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
