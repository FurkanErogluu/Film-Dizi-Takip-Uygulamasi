package com.furkaneroglu.filmdizitakipcisi.navigation

import DetailScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.furkaneroglu.filmdizitakipcisi.screens.HomeScreen
import com.furkaneroglu.filmdizitakipcisi.screens.SavedScreen // Yeni oluşturduğumuz dosya
import com.furkaneroglu.filmdizitakipcisi.screens.SearchScreen
import com.furkaneroglu.filmdizitakipcisi.viewmodel.MovieViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    viewModel: MovieViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen(navController, viewModel)
        }
        composable(BottomNavItem.Search.route) {
            SearchScreen(navController, viewModel)
        }
        composable(BottomNavItem.Saved.route) {
            SavedScreen(navController, viewModel)
        }
        composable("detail") {
            DetailScreen(navController, viewModel)
        }
    }
}