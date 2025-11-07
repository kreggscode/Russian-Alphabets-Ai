package com.kreggscode.russianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kreggscode.russianalphabets.ui.components.*
import com.kreggscode.russianalphabets.ui.theme.Indigo

@Composable
fun HomeScreen(
    onNavigateToAlphabets: () -> Unit,
    onNavigateToScanner: () -> Unit,
    onNavigateToChat: () -> Unit,
    onNavigateToCulture: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(vertical = 20.dp)
    ) {
        item {
            Text(
                text = "Добро пожаловать!",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Welcome to Russian Alphabets AI",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }
        
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Letters",
                    value = "33",
                    icon = Icons.Default.TextFields,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Learned",
                    value = "0",
                    icon = Icons.Default.School,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        
        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedGradientButton(
                    text = "Start Learning Alphabets",
                    onClick = onNavigateToAlphabets,
                    icon = Icons.Default.Abc,
                    modifier = Modifier.fillMaxWidth()
                )
                AnimatedGradientButton(
                    text = "Scan & Translate",
                    onClick = onNavigateToScanner,
                    icon = Icons.Default.CameraAlt,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        
        item {
            Text(
                text = "Explore Russian",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        
        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(400.dp)
            ) {
                items(
                    listOf(
                        CategoryCard("Alphabets", Icons.Default.Abc, onNavigateToAlphabets),
                        CategoryCard("Words", Icons.Default.Book) {},
                        CategoryCard("Phrases", Icons.Default.Chat) {},
                        CategoryCard("History", Icons.Default.HistoryEdu, onNavigateToCulture),
                        CategoryCard("Cuisine", Icons.Default.Restaurant, onNavigateToCulture),
                        CategoryCard("AI Chat", Icons.Default.Psychology, onNavigateToChat)
                    )
                ) { card ->
                    PremiumCard(
                        onClick = card.onClick,
                        modifier = Modifier.height(120.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = card.icon,
                                contentDescription = null,
                                tint = Indigo,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = card.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

private data class CategoryCard(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val onClick: () -> Unit
)
