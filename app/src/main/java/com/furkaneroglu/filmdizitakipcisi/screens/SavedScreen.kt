package com.furkaneroglu.filmdizitakipcisi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.furkaneroglu.filmdizitakipcisi.model.Movie
import com.furkaneroglu.filmdizitakipcisi.screens.MovieItem // HomeScreen'deki kartı kullanıyoruz
import com.furkaneroglu.filmdizitakipcisi.ui.theme.*
import com.furkaneroglu.filmdizitakipcisi.viewmodel.MovieViewModel

@Composable
fun SavedScreen(
    navController: NavController,
    viewModel: MovieViewModel
) {
    // Adım 2'de eklediğimiz değişkeni burada çağırıyoruz
    val favoriteMovies by viewModel.favoriteMovies.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(16.dp)
    ) {
        Text(
            text = "İzleme Listem",
            style = MaterialTheme.typography.headlineMedium,
            color = TextWhite,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (favoriteMovies.isEmpty()) {
            // Liste Boşsa
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.Inbox, contentDescription = null, tint = TextGray, modifier = Modifier.size(80.dp))
                Text("Henüz Bir Film Yok!", color = TextGray)
            }
        } else {
            // Liste Doluysa
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(favoriteMovies) { entity ->
                    // Veritabanı verisini (Entity) -> Ekran verisine (Movie) çevir
                    val movie = Movie(
                        id = entity.id,
                        title = entity.title,
                        posterPath = entity.posterPath,
                        backdropPath = entity.backdropPath,
                        rating = entity.rating,
                        description = entity.description,
                        releaseDate = entity.releaseDate
                    )
                    MovieItem(movie = movie, onMovieClick = {
                        viewModel.selectMovie(movie)
                        navController.navigate("detail")
                    })
                }
            }
        }
    }
}