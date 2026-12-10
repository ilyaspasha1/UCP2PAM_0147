package com.ilyas.ternakku.ui.screen.hewan

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ilyas.ternakku.data.model.request.HewanRequest
import com.ilyas.ternakku.ui.viewmodel.HewanViewModel
import com.ilyas.ternakku.utils.LocalAppStrings
import com.ilyas.ternakku.utils.UIState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormHewanScreen(
    viewModel: HewanViewModel,
    hewanId: Int,
    onNavigateBack: () -> Unit
) {
    val strings = LocalAppStrings.current
    val isEditMode = hewanId != -1
    
    val detailState by viewModel.hewanDetailState.collectAsState()
    val actionState by viewModel.actionState.collectAsState()

    var nama by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("tersedia") }

    val namaError = remember(nama) {
        if (nama.isNotEmpty() && !nama.matches(Regex("^[a-zA-Z\\s]+$"))) "Hanya huruf dan spasi yang diizinkan" else null
    }
    val jenisError = remember(jenis) {
        if (jenis.isNotEmpty() && !jenis.matches(Regex("^[a-zA-Z\\s]+$"))) "Hanya huruf dan spasi yang diizinkan" else null
    }
    val hargaError = remember(harga) {
        if (harga.isNotEmpty() && !harga.matches(Regex("^[1-9][0-9]*$"))) "Hanya angka positif tanpa desimal yang diizinkan" else null
    }

    val context = LocalContext.current
    var expandedStatus by remember { mutableStateOf(false) }
    val statusOptions = listOf("tersedia", "terjual")

    LaunchedEffect(hewanId) {
        if (isEditMode) {
            viewModel.getHewanById(hewanId, strings)
        } else {
            viewModel.resetDetailState()
        }
    }

    LaunchedEffect(detailState) {
        if (isEditMode && detailState is UIState.Success) {
            val hewan = (detailState as UIState.Success).data
            nama = hewan.nama
            jenis = hewan.jenis
            harga = hewan.harga.toString()
            tanggalLahir = hewan.tanggalLahir ?: ""
            status = hewan.status
        }
    }

    LaunchedEffect(actionState) {
        when (actionState) {
            is UIState.Success -> {
                Toast.makeText(context, (actionState as UIState.Success).data, Toast.LENGTH_SHORT).show()
                viewModel.resetActionState()
                onNavigateBack()
            }
            is UIState.Error -> {
                Toast.makeText(context, (actionState as UIState.Error).message, Toast.LENGTH_SHORT).show()
                viewModel.resetActionState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) strings.editLivestock else strings.addLivestockTitle) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = strings.back)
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
            if (isEditMode && detailState is UIState.Loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = { Text(strings.nameLabel) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        singleLine = true,
                        isError = namaError != null,
                        supportingText = { if (namaError != null) Text(namaError) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = jenis,
                        onValueChange = { jenis = it },
                        label = { Text(strings.typeHint) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        singleLine = true,
                        isError = jenisError != null,
                        supportingText = { if (jenisError != null) Text(jenisError) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = harga,
                        onValueChange = { harga = it },
                        label = { Text(strings.priceLabel.replace(": ","")) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = hargaError != null,
                        supportingText = { if (hargaError != null) Text(hargaError) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = tanggalLahir,
                        onValueChange = { tanggalLahir = it },
                        label = { Text(strings.birthDateHint) },
                        placeholder = { Text(strings.optional) },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    ExposedDropdownMenuBox(
                        expanded = expandedStatus,
                        onExpandedChange = { expandedStatus = !expandedStatus }
                    ) {
                        OutlinedTextField(
                            value = strings.translateStatus(status),
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(strings.statusLabel) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedStatus) },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expandedStatus,
                            onDismissRequest = { expandedStatus = false }
                        ) {
                            statusOptions.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(strings.translateStatus(selectionOption)) },
                                    onClick = {
                                        status = selectionOption
                                        expandedStatus = false
                                    }
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            val isFormatValid = namaError == null && jenisError == null && hargaError == null
                            if (nama.isNotBlank() && jenis.isNotBlank() && harga.isNotBlank() && isFormatValid) {
                                val priceInt = harga.toIntOrNull()
                                if (priceInt != null && priceInt > 0) {
                                    val request = HewanRequest(
                                        nama = nama,
                                        jenis = jenis,
                                        tanggalLahir = tanggalLahir.ifBlank { null },
                                        harga = priceInt,
                                        status = status
                                    )
                                    if (isEditMode) {
                                        viewModel.updateHewan(hewanId, request, strings)
                                    } else {
                                        viewModel.createHewan(request, strings)
                                    }
                                } else {
                                    Toast.makeText(context, strings.priceInvalid, Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                Toast.makeText(context, strings.requiredFields, Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        enabled = actionState !is UIState.Loading
                    ) {
                        if (actionState is UIState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text(strings.save, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
