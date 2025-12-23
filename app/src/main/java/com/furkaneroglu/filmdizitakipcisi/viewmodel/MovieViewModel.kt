package com.furkaneroglu.filmdizitakipcisi.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.furkaneroglu.filmdizitakipcisi.data.AppDatabase
import com.furkaneroglu.filmdizitakipcisi.model.Movie
import com.furkaneroglu.filmdizitakipcisi.model.MovieEntity
import com.furkaneroglu.filmdizitakipcisi.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    // --- 1. VERİTABANI BAĞLANTILARI ---
    private val db = AppDatabase.getDatabase(application)
    private val movieDao = db.movieDao()

    // LİSTE EKRANI İÇİN: Veritabanındaki filmleri sürekli dinle
    val favoriteMovies = movieDao.getAllFavorites()

    // --- 2. DURUM KUTULARI ---
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _selectedMovie = MutableStateFlow<Movie?>(null)
    val selectedMovie: StateFlow<Movie?> = _selectedMovie

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    private val _searchResults = MutableStateFlow<List<Movie>>(emptyList())
    val searchResults: StateFlow<List<Movie>> = _searchResults

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init {
        getMovies()
    }

    // --- 3. FONKSİYONLAR ---
    fun getMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val apiKey = "8902c664b6acebb3fd6dd11c3b49e171"
                val response = RetrofitInstance.api.getPopularMovies(apiKey)
                _movies.value = response.results.filter { it.description.isNotBlank() }
            } catch (e: Exception) {
                _errorMessage.value = "Hata: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun selectMovie(movie: Movie) {
        _selectedMovie.value = movie
        checkIfFavorite(movie.id)
    }

    private fun checkIfFavorite(movieId: Int) {
        viewModelScope.launch {
            movieDao.isFavorite(movieId).collect { exists ->
                _isFavorite.value = exists
            }
        }
    }

    // KAYDETME İŞLEMİ
    fun toggleFavorite() {
        val movie = _selectedMovie.value ?: return

        viewModelScope.launch {
            val entity = MovieEntity(
                id = movie.id,
                title = movie.title,
                posterPath = movie.posterPath,
                backdropPath = movie.backdropPath,
                rating = movie.rating,
                description = movie.description,
                releaseDate = movie.releaseDate
            )

            if (_isFavorite.value) {
                movieDao.deleteMovie(entity)
            } else {
                movieDao.insertMovie(entity)
            }
        }
    }

    fun searchMovies(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            _searchResults.value = emptyList()
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val apiKey = "8902c664b6acebb3fd6dd11c3b49e171"
                val response = RetrofitInstance.api.searchMovies(apiKey, query)
                _searchResults.value = response.results.filter { it.description.isNotBlank() }
            } catch (e: Exception) {
                _searchResults.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}