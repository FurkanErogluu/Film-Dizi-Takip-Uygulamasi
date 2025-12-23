package com.furkaneroglu.filmdizitakipcisi.network

// TÜM SİSTEMİ CALISTIRAN ANA NESNE

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
/*


object: Singleton (Tekillik) demektir. Uygulama çalıştığı sürece bu sınıftan sadece bir tane oluşturulur.
Her defasında yeni bağlantı kurmak telefonun şarjını ve internetini yer. Tek bir bağlantı noktası oluşturup hep onu kullanırız.

 */
object RetrofitInstance {

    private const val BASE_URL = "https://api.themoviedb.org/3/"  // Değişmeyen base adres


    /*
    assağıda şunu diyoruz: "Bu oluşturacağım api değişkeni, sıradan bir nesne değil. Bu, TmdbApi arayüzünün kurallarına uyan,
    onun özelliklerini taşıyan bir nesnedir."

    Eğer val api kısmın  yazmazsak, diğer dosyalarda RetrofitInstance.api yazdığımızda nokta koyunca getPopularMovies ,
    fonksiyonunu göremeyiz. Çünkü IDE onun ne tür bir nesne olduğunu bilemez.
     */


    // API servisini oluşturuyoruz
    val api: TmdbApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) //JSON'ı Kotlin nesnesine çeviren fabrika(gelen yazı json, bizim kodumuz nesne(movie.kt)
            .build()  //santral inşası
            .create(TmdbApi::class.java) // diyerek Retrofit'e dedik ki: "Bak, bu TmdbApi dosyasındaki bütün fonksiyonları incele. Onlar benim emirlerimdir."
            // interface'i canlandırma kodu .create ...
    }

    /*
    "Uygulama açılır açılmaz bunu oluşturma. Ne zaman ki birisi RetrofitInstance.api diye çağırırsa,
    İLK O ZAMAN oluştur ve hafızada tut." Bu, uygulamanın hızlı açılmasını sağlar.
     */
}