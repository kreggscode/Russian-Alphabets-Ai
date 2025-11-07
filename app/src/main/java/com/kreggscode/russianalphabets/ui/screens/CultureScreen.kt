package com.kreggscode.russianalphabets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kreggscode.russianalphabets.ui.components.GlassmorphicCard
import com.kreggscode.russianalphabets.ui.theme.Indigo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CultureScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Russian Culture") },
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
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(vertical = 20.dp)
        ) {
            item {
                CultureSection(
                    title = "History",
                    icon = Icons.Default.HistoryEdu,
                    content = """
                        Russia has a rich and complex history spanning over 1,000 years. From the medieval Kievan Rus' to the Russian Empire, 
                        Soviet Union, and modern Russian Federation, the country has played a pivotal role in world history.
                        
                        Key Historical Periods:
                        • Kievan Rus' (882-1240)
                        • Mongol Rule (1240-1480)
                        • Russian Empire (1721-1917)
                        • Soviet Union (1922-1991)
                        • Modern Russia (1991-present)
                    """.trimIndent()
                )
            }
            
            item {
                CultureSection(
                    title = "Cuisine",
                    icon = Icons.Default.Restaurant,
                    content = """
                        Russian cuisine is hearty and diverse, reflecting the country's vast geography and cultural influences.
                        
                        Famous Dishes:
                        • Борщ (Borscht) - Beet soup
                        • Пельмени (Pelmeni) - Dumplings
                        • Блины (Blini) - Pancakes
                        • Щи (Shchi) - Cabbage soup
                        • Пирожки (Pirozhki) - Stuffed buns
                        • Оливье (Olivier) - Russian salad
                        
                        Traditional drinks include чай (tea), квас (kvass), and компот (kompot).
                    """.trimIndent()
                )
            }
            
            item {
                CultureSection(
                    title = "Literature",
                    icon = Icons.Default.MenuBook,
                    content = """
                        Russian literature is renowned worldwide for its depth and philosophical insights.
                        
                        Famous Authors:
                        • Лев Толстой (Leo Tolstoy) - War and Peace, Anna Karenina
                        • Фёдор Достоевский (Fyodor Dostoevsky) - Crime and Punishment
                        • Антон Чехов (Anton Chekhov) - The Cherry Orchard
                        • Александр Пушкин (Alexander Pushkin) - Eugene Onegin
                        • Николай Гоголь (Nikolai Gogol) - Dead Souls
                    """.trimIndent()
                )
            }
            
            item {
                CultureSection(
                    title = "Arts & Music",
                    icon = Icons.Default.MusicNote,
                    content = """
                        Russia has made significant contributions to classical music, ballet, and visual arts.
                        
                        Famous Composers:
                        • Пётр Чайковский (Tchaikovsky) - Swan Lake, The Nutcracker
                        • Сергей Рахманинов (Rachmaninoff)
                        • Игорь Стравинский (Stravinsky) - The Rite of Spring
                        
                        Ballet Companies:
                        • Большой театр (Bolshoi Theatre)
                        • Мариинский театр (Mariinsky Theatre)
                    """.trimIndent()
                )
            }
            
            item {
                CultureSection(
                    title = "Traditions",
                    icon = Icons.Default.Celebration,
                    content = """
                        Russian traditions blend Orthodox Christian customs with folk practices.
                        
                        Major Celebrations:
                        • Новый год (New Year) - Most important holiday
                        • Рождество (Christmas) - January 7
                        • Масленица (Maslenitsa) - Pancake week before Lent
                        • Пасха (Easter) - Orthodox Easter
                        • День Победы (Victory Day) - May 9
                        
                        Traditional Symbols:
                        • Матрёшка (Matryoshka dolls)
                        • Самовар (Samovar) - Tea urn
                        • Балалайка (Balalaika) - Musical instrument
                    """.trimIndent()
                )
            }
        }
    }
}

@Composable
fun CultureSection(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: String,
    modifier: Modifier = Modifier
) {
    GlassmorphicCard(modifier = modifier) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Indigo,
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Indigo
                )
            }
            
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )
        }
    }
}
