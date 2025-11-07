package com.kreggscode.russianalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kreggscode.russianalphabets.ui.components.FloatingNavigationBar
import com.kreggscode.russianalphabets.ui.components.NavigationItem
import com.kreggscode.russianalphabets.ui.screens.*
import com.kreggscode.russianalphabets.ui.theme.RussianAlphabetsAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            var isDarkTheme by remember { mutableStateOf(isSystemInDarkTheme()) }
            
            RussianAlphabetsAITheme(darkTheme = isDarkTheme) {
                RussianAlphabetsApp(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { isDarkTheme = !isDarkTheme }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RussianAlphabetsApp(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: "home"
    
    val navigationItems = listOf(
        NavigationItem(Icons.Default.Home, "Home", "home"),
        NavigationItem(Icons.Default.Abc, "Alphabets", "alphabets"),
        NavigationItem(Icons.Default.CameraAlt, "Scanner", "scanner"),
        NavigationItem(Icons.Default.Chat, "Chat", "chat"),
        NavigationItem(Icons.Default.Public, "Culture", "culture")
    )
    
    // Handle back button to navigate to home
    BackHandler(enabled = currentRoute != "home") {
        if (currentRoute != "home") {
            navController.navigate("home") {
                popUpTo("home") { inclusive = false }
            }
        }
    }
    
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Scaffold(
            topBar = {
                if (currentRoute == "home") {
                    TopAppBar(
                        title = { Text("Russian Alphabets AI") },
                        actions = {
                            IconButton(onClick = onToggleTheme) {
                                Icon(
                                    imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                    contentDescription = "Toggle theme"
                                )
                            }
                            IconButton(onClick = { /* Share app */ }) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share app"
                                )
                            }
                            IconButton(onClick = { /* Rate app */ }) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Rate app"
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                        )
                    )
                }
            },
            bottomBar = {
                // Hide navigation bar on Chat screen
                if (currentRoute != "chat") {
                    FloatingNavigationBar(
                        selectedIndex = navigationItems.indexOfFirst { it.route == currentRoute }.coerceAtLeast(0),
                        onItemSelected = { index ->
                            val route = navigationItems[index].route
                            navController.navigate(route) {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        items = navigationItems
                    )
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(
                    top = if (currentRoute == "home") paddingValues.calculateTopPadding() else paddingValues.calculateTopPadding(),
                    bottom = if (currentRoute != "chat") paddingValues.calculateBottomPadding() else paddingValues.calculateBottomPadding()
                )
            ) {
                composable("home") {
                    HomeScreen(
                        onNavigateToAlphabets = { navController.navigate("alphabets") },
                        onNavigateToScanner = { navController.navigate("scanner") },
                        onNavigateToChat = { navController.navigate("chat") },
                        onNavigateToCulture = { navController.navigate("culture") }
                    )
                }
                
                composable("alphabets") {
                    AlphabetsScreen(
                        onBack = { navController.navigateUp() }
                    )
                }
                
                composable("scanner") {
                    ScannerScreen(
                        onBack = { navController.navigateUp() }
                    )
                }
                
                composable("chat") {
                    ChatScreen(
                        onBack = { navController.navigateUp() }
                    )
                }
                
                composable("culture") {
                    CultureScreen(
                        onBack = { navController.navigateUp() }
                    )
                }
            }
        }
    }
}
