package com.furkaneroglu.filmdizitakipcisi.model
// bu sınıf bir arasınıftır. kargo kutusu gibi düşün sadece kargo içindeki bana ver yapamıyorsun
import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("results") val results: List<Movie>
//Eğer MovieResponse'un içinde sadece liste olması, onun türünü otomatik olarak listeye dönüştürseydi haklıydın. Ama dönüştürmüyor. O hala içinde liste taşıyan bir nesne olarak kalıyor.
)
// TMDB direkt film listesi vermez, "results" içinde verir.
// Bu yüzden bir kapsayıcı (Response) sınıfı yapıyoruz. bu sınıfın adı da MovieResponse