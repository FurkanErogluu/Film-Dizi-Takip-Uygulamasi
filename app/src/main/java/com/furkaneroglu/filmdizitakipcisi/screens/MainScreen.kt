package com.furkaneroglu.filmdizitakipcisi.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.furkaneroglu.filmdizitakipcisi.navigation.BottomNavItem
import com.furkaneroglu.filmdizitakipcisi.navigation.SetupNavGraph
import com.furkaneroglu.filmdizitakipcisi.ui.theme.DarkBackground
import com.furkaneroglu.filmdizitakipcisi.ui.theme.NeonBlue
import com.furkaneroglu.filmdizitakipcisi.ui.theme.TextGray
import com.furkaneroglu.filmdizitakipcisi.viewmodel.MovieViewModel

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val movieViewModel: MovieViewModel = viewModel()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController = navController) },
        containerColor = DarkBackground
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            SetupNavGraph(
                navController = navController,
                viewModel = movieViewModel
            )
        }
    }
}

@Composable
fun BottomNavigationBar(navController: androidx.navigation.NavController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Search,
        BottomNavItem.Saved
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = DarkBackground,
        contentColor = NeonBlue
    ) {
        items.forEach { item ->
            val icon = when (item) {
                BottomNavItem.Home -> Icons.Default.Home
                BottomNavItem.Search -> Icons.Default.Search
                BottomNavItem.Saved -> Icons.Default.Bookmark // İstediğin Liste İkonu
                else -> Icons.Default.Home
            }

            NavigationBarItem(
                icon = { Icon(imageVector = icon, contentDescription = item.title) },
                label = { Text(text = item.title) },
                selected = currentRoute == item.route,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NeonBlue,
                    selectedTextColor = NeonBlue,
                    unselectedIconColor = TextGray,
                    unselectedTextColor = TextGray,
                    indicatorColor = Color.Transparent
                ),
                onClick = {
                    // DÜZELTİLEN KISIM: Navigasyon Mantığı
                    if (item.route == BottomNavItem.Home.route) {
                        // Eğer Giriş tuşuna basılırsa, tüm geçmişi temizle ve Ana Sayfaya git
                        navController.navigate(BottomNavItem.Home.route) {
                            popUpTo(0) { inclusive = true } // Her şeyi sil
                        }
                    } else {
                        // Diğer sayfalara normal git
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }
}