package com.furkaneroglu.filmdizitakipcisi.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

// Mühürlü Sınıf (Sealed Class): Sadece buradaki tanımlı sayfalar olabilir, başkası olamaz deriz. Güvenlidir.

// Alt menüdeki yolları burada sabitliyoruz
sealed class BottomNavItem(val route: String, val title: String) {
    object Home : BottomNavItem("home", "Giriş")
    object Search : BottomNavItem("search", "Ara")
    object Saved : BottomNavItem("saved", "Liste")
}