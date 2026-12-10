package com.ilyas.ternakku.ui.screen.hewan

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel
import com.ilyas.ternakku.utils.LocalAppStrings
import com.ilyas.ternakku.utils.UIState
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: HewanViewModel,
    hewanId: Int,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Int) -> Unit
) {
    val detailState by viewModel.hewanDetailState.collectAsState()
    val actionState by viewModel.actionState.collectAsState()
    val strings = LocalAppStrings.current
    
    var showDeleteDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(hewanId) {
        viewModel.getHewanById(hewanId, strings)
    }

    LaunchedEffect(actionState) {
        when (actionState) {
            is UIState.Success -> {
                Toast.makeText(context, (actionState as UIState.Success).data, Toast.LENGTH_SHORT).show()
                viewModel.resetActionState()
                onNavigateBack() // Go back to Home after deleting
            }
            is UIState.Error -> {
                Toast.makeText(context, (actionState as UIState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetActionState()
            }
            else -> {}
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(strings.deleteTitle) },
            text = { Text(strings.deleteConfirm) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        viewModel.deleteHewan(hewanId, strings)
                    }
                ) {
                    Text(strings.delete, color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.detailTitle) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
                    }
                },
                actions = {
                    if (detailState is UIState.Success) {
                        IconButton(onClick = { onNavigateToEdit(hewanId) }) {
                            Icon(imageVector = Icons.Filled.Edit, contentDescription = strings.editLivestock)
                        }
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(imageVector = Icons.Filled.Delete, contentDescription = strings.deleteTitle, tint = MaterialTheme.colorScheme.error)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (val state = detailState) {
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
                        Button(onClick = { viewModel.getHewanById(hewanId, strings) }) {
                            Text(strings.retry)
                        }
                    }
                }
                is UIState.Success -> {
                    val hewan = state.data
                    val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = hewan.nama,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                DetailRow(label = strings.typeLabel.replace(": ",""), value = hewan.jenis)
                                DetailRow(label = strings.priceLabel.replace(": ",""), value = formatRupiah.format(hewan.harga))
                                DetailRow(label = strings.statusLabel, value = strings.translateStatus(hewan.status))
                                hewan.tanggalLahir?.let {
                                    DetailRow(label = strings.birthDateLabel.replace(": ",""), value = it)
                                }
                            }
                        }
                    }
                }
            }

            if (actionState is UIState.Loading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge)
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}
