package com.furkaneroglu.filmdizitakipcisi.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.furkaneroglu.filmdizitakipcisi.model.MovieEntity

@Database(entities = [MovieEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao

    // SINGLETON (Tekillik) PRENSİBİ
    // Uygulama boyunca sadece 1 tane veritabanı bağlantısı olsun istiyoruz.
    // Her seferinde yeni bağlantı açmak telefonu yorar.
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "movie_database" // Veritabanı dosyasının adı
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}