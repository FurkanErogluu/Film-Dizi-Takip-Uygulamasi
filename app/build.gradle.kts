plugins {     //Bu iki yapının birbirnden farklı olma nedeni kütüphane-versiyon isimleri vb yazıların isimleri gradle da kayıtlıdır.Alias ta oradan secim yapar
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)    //bu farklılığın nedenini rehberden aramak ile telefon numarasını girip aramakla aynı şey
    id("kotlin-kapt")   //room dosyaları için sonradan ekledik
}

android {
    namespace = "com.furkaneroglu.filmdizitakipcisi"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.furkaneroglu.filmdizitakipcisi"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // İnternetten Veri Çekme (Retrofit & GSON)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Resim Yükleme (Coil)
    implementation("io.coil-kt:coil-compose:2.4.0")

    // Gelişmiş Navigasyon (Sayfa Geçişleri)
    implementation("androidx.navigation:navigation-compose:2.7.5")

    // ViewModel (Verileri ekran dönünce kaybetmemek için)
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")


    // ROOM VERİTABANI KÜTÜPHANELERİ data kısmındakiler için
    val room_version = "2.6.1"

    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version") // Coroutines desteği için
    kapt("androidx.room:room-compiler:$room_version")      // Kod üretici (Annotation Processor)

    //BookmarkBorder dahil binlerce yeni ikona sahip olursun.
    implementation("androidx.compose.material:material-icons-extended:1.5.4")
// Eğer sürüm hatası alırsan 1.5.4 yerine 1.6.0 deneyebilirsin
}