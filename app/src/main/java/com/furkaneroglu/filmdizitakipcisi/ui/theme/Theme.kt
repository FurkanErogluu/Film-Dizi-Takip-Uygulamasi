package com.furkaneroglu.filmdizitakipcisi.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat


// --- RENK EŞLEŞTİRMELERİ ---

// Koyu Tema Renkleri (Bizim asıl kullanacağımız)
private val DarkColorScheme = darkColorScheme(
    primary = NeonBlue,          // Butonlar, aktif simgeler
    secondary = NeonBlue,
    tertiary = StarYellow,       // Üçüncü vurgu rengi
    background = DarkBackground, // Tüm ekranın arkası (#1F2123)
    surface = ItemBackground,    // Kartların arkası
    onPrimary = Color.Black,     // Mavi butonun üzerindeki yazı rengi
    onBackground = TextWhite,    // Arka plan üzerindeki yazı rengi
    onSurface = TextWhite        // Kart üzerindeki yazı rengi
)

// Açık Tema Renkleri (Tasarımımız Dark olduğu için burayı da koyu yaptık)
// Böylece kullanıcının telefonu açık modda olsa bile uygulama gece modunda açılır.
private val LightColorScheme = darkColorScheme(
    primary = NeonBlue,
    secondary = NeonBlue,
    tertiary = StarYellow,
    background = DarkBackground,
    surface = ItemBackground,
    onPrimary = Color.Black,
    onBackground = TextWhite,
    onSurface = TextWhite
)

@Composable
fun FilmDiziTakipcisiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dinamik rengi FALSE yaptık. Çünkü bizim özel tasarımımız var, duvar kağıdına göre değişmesin.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Dinamik renk açıksa ve destekleniyorsa (Biz false yaptığımız için burası çalışmayacak)
        // dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        //     val context = LocalContext.current
        //     if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        // }

        // Her durumda bizim belirlediğimiz renkleri kullan
        darkTheme -> DarkColorScheme
        else -> LightColorScheme // Açık modda da koyu tema göster (Netflix tarzı)
    }

    // --- STATUS BAR (PİL/SAAT) RENGİNİ AYARLAMA ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Status barı arka plan rengimizle aynı yapıyoruz
            window.statusBarColor = DarkBackground.toArgb()
            // İkonları (saat, pil) beyaz yap (çünkü arka plan koyu)
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}