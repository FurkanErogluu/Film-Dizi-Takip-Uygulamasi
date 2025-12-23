package com.furkaneroglu.filmdizitakipcisi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning // Bulunamadı ikonu için
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.furkaneroglu.filmdizitakipcisi.ui.theme.*
import com.furkaneroglu.filmdizitakipcisi.viewmodel.MovieViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: MovieViewModel
) {
    // ViewModel'daki Arama Kutularını Dinle
    val searchResults by viewModel.searchResults.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(16.dp)
    ) {
        // --- 1. ARAMA ÇUBUĞU ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Geri Dön Butonu
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Geri",
                tint = TextWhite,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { navController.popBackStack() }
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Yazı Yazma Alanı (TextField)
            TextField(
                value = searchQuery,
                onValueChange = { yeniYazi ->
                    viewModel.searchMovies(yeniYazi) // Her harfte aramayı tetikle
                },
                placeholder = { Text("Film Ara...", color = TextGray) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = ItemBackground,
                    unfocusedContainerColor = ItemBackground,
                    focusedTextColor = TextWhite,
                    unfocusedTextColor = TextWhite,
                    cursorColor = NeonBlue,
                    focusedIndicatorColor = Color.Transparent, // Alt çizgiyi kaldır
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(24.dp), // Yuvarlak köşeler
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = TextGray)
                },
                trailingIcon = {
                    // Eğer yazı varsa "X" (Sil) butonu göster
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.searchMovies("") }) {
                            Icon(Icons.Default.Close, contentDescription = "Sil", tint = TextGray)
                        }
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- 2. DURUMLAR (Yükleniyor / Bulunamadı / Liste) ---

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = NeonBlue)
            }
        }
        // Eğer arama yapılmış ama liste boşsa -> BULUNAMADI EKRANI
        else if (searchQuery.isNotEmpty() && searchResults.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Buraya "Büyüteç" resmini koyabilirsin. Şimdilik ikon koyuyoruz.
                Icon(
                    imageVector = Icons.Default.Warning, // Veya uygun bir ikon
                    contentDescription = null,
                    tint = TextGray,
                    modifier = Modifier.size(80.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Üzgünüz, Filmi\nBulamadık :(",
                    color = TextGray,
                    textAlign = TextAlign.Center,
                    fontSize = 16.sp
                )
            }
        }
        // Normal Liste
        else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(searchResults) { movie ->
                    // HomeScreen'de yazdığımız MovieItem'ı burada tekrar kullanıyoruz!
                    MovieItem(movie = movie, onMovieClick = {
                        viewModel.selectMovie(movie)
                        navController.navigate("detail")
                    })
                }
            }
        }
    }
}