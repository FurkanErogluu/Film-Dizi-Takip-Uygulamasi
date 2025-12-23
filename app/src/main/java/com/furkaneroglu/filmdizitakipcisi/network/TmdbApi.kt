package com.furkaneroglu.filmdizitakipcisi.network

// network: dış dünyadan (internetten) veriyi getirip götüren iletişim kodlarıdır.



import com.furkaneroglu.filmdizitakipcisi.model.MovieResponse   //movieresponse tanıması için  (farklı klasordeler ondan)
import retrofit2.http.GET
import retrofit2.http.Query



/*
INTERFACE:
Bir "Sözleşme" veya "Menü"dür. İçinde kodun kendisi (nasıl yapılacağı) yoktur, sadece "Ne yapılacağı" yazar.
"Popüler filmleri getir" deriz, Retrofit bunu nasıl yapacağını kendisi bilir.
 */
interface TmdbApi {

    //suspend fun: :Bu fonksiyon zaman alabilir (internet yavaş olabilir).
    // Uygulamayı dondurma, beni bekleme (suspend - askıya al), işim bitince sonucu getiririm" demektir. Bunu yazmazsan uygulama donar.

    // Popüler filmleri getir
    @GET("movie/popular")  //HTTP GET(OKU) isteği atılacak ,ve endpoint movie/popular olacak”  ,  alttaki getpopularmovies fonksiyonun alnına not olarak yapıstırıyorsun


    //kodun herhangi bir yerinde bu fonksiyonu çağırdığımda .create(TmdbApi::class.java) sayesinde retrofit base url yi alıyor ve birleştirmeyi yapıyor
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String, // adres çubuguna eklenen parametre. Şuna dönüşür: .../movie/popular?api_key=SENIN_ANAHTARIN
        @Query("language") language: String = "tr-TR", // Türkçe veri istiyoruz.
        @Query("page") page: Int = 1  // @Query("page"): URL'nin sonuna ?page= ekle demektir(bunu yazma amacımız API dokümantasyonunda "Sayfa sayfa veri çekmek için 'page' parametresini kullanın" yazması)
        //SAYFA SAYISI VARSAYILAN OLARAK 1 ====>  .../movie/popular?api_key=...&page=1 ŞEKLİNDE

    ): MovieResponse
//bu işlem bittiğinde bana bu class yapısında dosya ile gel(kargo kutusu orneği)  (apiden gelen format object iken burada direkt olarak list<movie> şeklinde bir format isteyemiyorruz

    // Film Arama Yap
    @GET("search/movie")
    suspend fun searchMovies(
        @Query("api_key") apiKey: String,
        @Query("query") query: String, // Kullanıcının yazdığı kelime
        @Query("language") language: String = "tr-TR"
    ): MovieResponse

    /*
            QUERY:
    Bu, bizim API'ye gönderdiğimiz adresi oluşturmak içindir.
    API diyor ki: "Bana arama yapacaksan adresin sonuna ?q=aranan_kelime ekle."

    !!yukarda da language kısmı mesela &language =tr-Tr ekliyor bağlantıya onu gösteriyor.
    */
}