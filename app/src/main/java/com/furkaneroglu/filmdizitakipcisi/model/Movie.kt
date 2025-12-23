package com.furkaneroglu.filmdizitakipcisi.model


// MODEL:VERİ KALIPLARI için oluşturulmuştur  isimlendirmesi evrensel


import com.google.gson.annotations.SerializedName

// Tek bir filmi temsil eden yapı
data class Movie(    //bu sınıfı sadece veri tutmak için kullanacağım
    val id: Int,     //değiştirilemez
    val title: String, // Filmin adı

    //---Bu kod şunu der: "İnternetten 'overview' diye bir şey gelirse, onu al benim 'description' kutuma koy." -> bunu retrofite diyoruz
    @SerializedName("overview") val description: String, // Konusu
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("poster_path") val posterPath: String?, // Resim yolu (tam link değil, parçası) ! ? anlamı:bu veri boş gelebilir hata  verme
    @SerializedName("vote_average") val rating: Double, // Puanı (örn: 7.8)
    @SerializedName("release_date") val releaseDate: String? // Çıkış tarihi
) {
    // TMDB resim linklerini tamamlamak için yardımcı bir özellik(tmdb bize resim linkini yarım veriyor tama çevirmek için, resim.jpg gibi)
    val fullPosterUrl: String
        get() = "https://image.tmdb.org/t/p/w500$posterPath"  //bu yapıya Computed Property (Hesaplanan Özellik) denir.


    // Yardımcı: Arka Plan (Backdrop) URL'si oluşturucu (YENİ)
    val fullBackdropUrl: String
        get() = "https://image.tmdb.org/t/p/w780$backdropPath"
    /*
    Mantık Şudur: Bu değişken (fullPosterUrl), hafızada yer kaplayan sabit bir kutu değildir.
    Her çağrıldığında yeniden çalışan bir mini fonksiyondur.


   !!!!  Senaryo: Kodun bir yerinde movie.fullPosterUrl dediğin ANDA şu olur:
   program get() bloğunun içine girer.
   sabit linki (https://...) alır.
   üzerine o anki filmin yarım linkini (posterPath) yapıştırır.
   sonucu sana verir.
    */
}


