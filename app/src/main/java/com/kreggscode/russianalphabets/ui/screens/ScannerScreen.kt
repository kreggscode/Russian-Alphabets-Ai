package com.kreggscode.russianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kreggscode.russianalphabets.ui.components.AnimatedGradientButton
import com.kreggscode.russianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.russianalphabets.ui.theme.Indigo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    onBack: () -> Unit,
    viewModel: ScannerViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val scannedText by viewModel.scannedText.collectAsState()
    val translation by viewModel.translation.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan & Translate") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Camera preview placeholder
            GlassmorphicCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CameraAlt,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = Indigo
                        )
                        Text(
                            text = "Camera Preview",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Point camera at Russian text",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }
            }
            
            // Scan button
            AnimatedGradientButton(
                text = "Scan Object",
                onClick = { viewModel.simulateScan() },
                icon = Icons.Default.CameraAlt,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Results
            if (scannedText.isNotEmpty() || isLoading) {
                GlassmorphicCard {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Detected Object",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.CenterHorizontally),
                                color = Indigo
                            )
                        } else {
                            Text(
                                text = scannedText,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            
                            Divider(modifier = Modifier.padding(vertical = 8.dp))
                            
                            Text(
                                text = "Russian Translation",
                                style = MaterialTheme.typography.titleMedium,
                                color = Indigo
                            )
                            
                            Text(
                                text = translation,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Indigo
                            )
                        }
                    }
                }
            }
        }
    }
}
