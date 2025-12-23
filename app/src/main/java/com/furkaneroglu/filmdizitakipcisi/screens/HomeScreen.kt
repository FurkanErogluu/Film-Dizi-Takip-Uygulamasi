package com.furkaneroglu.filmdizitakipcisi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.furkaneroglu.filmdizitakipcisi.model.Movie
import com.furkaneroglu.filmdizitakipcisi.ui.theme.*
import com.furkaneroglu.filmdizitakipcisi.viewmodel.MovieViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: MovieViewModel
) {
    val movies by viewModel.movies.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(start = 16.dp, end = 16.dp, top = 16.dp)
    ) {
        // --- 1. BAŞLIK ---
        Text(
            text = "Ne izlemek istersin",
            style = MaterialTheme.typography.headlineMedium,
            color = TextWhite,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp, top = 8.dp)
        )

        // --- 2. ARAMA ÇUBUĞU ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(ItemBackground)
                .clickable { navController.navigate("search") }
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Ara", color = TextGray)
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Ara",
                    tint = TextGray
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- 3. LİSTELEME ALANI ---
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = NeonBlue)
            }
        } else if (errorMessage != null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = errorMessage ?: "Hata", color = TextGray)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(movies) { movie ->
                    // --- DÜZELTME BURADA YAPILDI ---
                    // Artık 'onMovieClick' parametresini de gönderiyoruz.
                    MovieItem(
                        movie = movie,
                        onMovieClick = {
                            viewModel.selectMovie(movie)
                            navController.navigate("detail")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MovieItem(movie: Movie, onMovieClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(160.dp)
            .wrapContentHeight()
            // --- DÜZELTME: Tıklama özelliği buraya eklendi ---
            .clickable { onMovieClick() }
    ) {
        // 1. Resim ve İkon
        Box(
            modifier = Modifier
                .height(220.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Gray)
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Icon(
                imageVector = Icons.Outlined.BookmarkBorder,
                contentDescription = "Kaydet",
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(28.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 2. Başlık
        Text(
            text = movie.title,
            color = TextWhite,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        // 3. Puan
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Puan",
                tint = StarYellow,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${movie.rating}",
                color = StarYellow,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}