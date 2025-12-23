package com.furkaneroglu.filmdizitakipcisi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.furkaneroglu.filmdizitakipcisi.screens.MainScreen // Yeni yapımızdaki Ana Ekran
import com.furkaneroglu.filmdizitakipcisi.ui.theme.FilmDiziTakipcisiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Uygulamanın Başlangıç Noktası
        setContent {
            // 1. Temayı Uygula (Renkler, Fontlar)
            FilmDiziTakipcisiTheme {
                // 2. Ana Ekranı Çağır (Alt Menü, Navigasyon her şey bunun içinde)
                MainScreen()
            }
        }
    }
}