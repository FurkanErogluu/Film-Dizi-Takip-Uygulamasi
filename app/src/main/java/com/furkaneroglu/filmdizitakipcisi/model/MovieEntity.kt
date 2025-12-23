package com.furkaneroglu.filmdizitakipcisi.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// DİKKAT: Tablo ismi "favorites" olarak sabitlendi.
@Entity(tableName = "favorites")
data class MovieEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val posterPath: String?,
    val backdropPath: String?,
    val rating: Double,
    val description: String,
    val releaseDate: String?
)