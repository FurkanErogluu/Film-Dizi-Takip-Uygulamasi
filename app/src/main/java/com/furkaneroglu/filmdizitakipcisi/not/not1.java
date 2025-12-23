package com.furkaneroglu.filmdizitakipcisi.not;

public class not1 {

    /*

    RESTORAN MANTIGINDAN CLASSLAŞMA KISMI
    Garson (UI): Sadece müşteriyle konuşur. Yemek yapmayı bilmez.
    Aşçı (Data/Logic): Sadece yemek yapar. Müşterinin yüzünü görmez.
    Tedarikçi (API/Database): Sadece malzeme getirir.




    ui      ->   Salon (Showroom): Misafirlerin (kullanıcının) gördüğü yer. Koltuklar, TV (Butonlar, Listeler) buradadır.
    data    ->  Kiler ve Depo: Yiyeceklerin (verilerin) durduğu yer. Buzdolabı (Veritabanı) veya Market poşetleri (İnternet verisi) buradadır.
    model   ->  Tarif Defteri:  Yemeğin neye benzediğini tanımlayan kağıtlar. (Film nedir? Adı vardır, resmi vardır...)
    viewmodel veya domain   ->  Evin Babası/Annesi: Salonda oturan misafir "Çay var mı?" (Butona basar) dediğinde, mutfağa (Data) gidip çayı alıp salona getiren kişi.





    Bir projeye başlarken şu 3 klasörü her zaman oluşturabilirsin:
    1- data:    Veri nereden geliyor? (Retrofit, Room, API servisleri).
    2- ui veya presentation:    Ekranda ne görünüyor? (Screen dosyaları, Renkler, Temalar).
    3- model:   Veri neye benziyor? (Data class'lar: Movie, User vb.).

    ! İKİ İŞLEMİ BİRBİRİNE Mİ BAĞLAYACAĞIM VİEWMODEL

     */




    /*
    1-
    com.furkaneroglu.... dosyaları 3 tane bunun nedeni:
    1-main olan UYGULAMA KODUM
    2-TEST:test birimleri içinmiş -Jtest-;
    3-ANDROİD_TEST:cihaz üstünde  test için

    colors.xml
    themes.xml   ->Material3 seçme nedenimiz:Modern, Responsive, Az kodla güzel görünüm

    2-
    responsive: Ekran değişse bile bozulmayan yapıymış:
    Telefon yatay ↔ dikey
    Küçük ekran ↔ büyük ekran
    Tablet

    -> bunu sağlamak için:
     sabit piksel kullanmıyoruz,
     dp-sp kullanmıyoruz,
     ONSTRAINTLAYOUT kullanıyoruz


    3-
    built.grades içinde dependencies olarak eklenenler:
    Retrofit: İnternete bağlanıp veri çekmek için.
    Coil: Film afişlerini (resimleri) internetten yüklemek için.
    Navigation: Sayfalar arası geçiş için.
    Room: Verileri telefona kaydetmek için (bunu şimdilik eklemeyelim, 5. adımda kafa karışıklığı olmasın diye ekleriz).


    4-androidManifest.xml içine yazdık ->internete çıkabilmek için
    <uses-permission android:name="android.permission.INTERNET" />



    5-
    DMBS İÇİN:
    API: 8902c664b6acebb3fd6dd11c3b49e171
    API OKUMA JETONU: eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI4OTAyYzY2NGI2YWNlYmIzZmQ2ZGQxMWMzYjQ5ZTE3MSIsIm5iZiI6MTc2NjE1Mzk3OS4wMjIsInN1YiI6IjY5NDU1ZWZiYTYzOTRjMmFkMmZiMDZhMSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.6wo7bCziq4ygNMaXqHtY8uiH94EnnWPO_l2m3JhxX0g

    ve bu apiden veri format çeşitlerini görmek için:
    https://api.themoviedb.org/3/movie/popular?api_key=8902c664b6acebb3fd6dd11c3b49e171&language=tr-TR
    ŞEKLİNDE api keyimi tarayıcıda eklemem gerekiyor.





    6-
    @seriliazed ile @query her ikisi de isim değiştirme/eşleştirme yapar ama kullanıldıkları yerler zıt;
    serilized:gelen isteği etiketleme
    jsonu bizim koda uyarlama için

    query: giden isteği etiketleme
    @Query("page"): URL'nin sonuna ?page= ekle demektir




    7-
    LİST VE LİST<MOVİE> FARK:
    List bir "Torba"dır. Ama yazılımda torbaların içine ne koyacağımızı belirtmemiz gerekir (Buna "Generic" denir).
    List<String>: Sadece yazı (Metin) torbası.
    List<Int>: Sadece sayı torbası.
    List<Movie>: Sadece bizim oluşturduğumuz Movie nesnelerinin torbası.

    val meyveler: List<String> =listof("elma","armut") ------>       meyveler[0] "Elma" verir
    val notlar : List<Int> =listof(90,80)    ------>       notlar[1] 85 verir

    val film1 =Movie(id=5,title="Ben efsaneyim",...)
    val filmListesi: List<Movie>:listof(film1,film2)

**    filmListesi[0] bana "Matrix" yazısını VERMEZ.
    Bana, içinde Matrix'in adı, puanı, resmi olan KOMPLE FİLM NESNESİNİ verir.
    filmListesi[0].title -> "Matrix" olur.


    8-
    retrofitInstance içinde biz base url yi tanımladık TmdbApi içinde de @GET("movie/popular") isteği ile bir endpoint(uç isteği) yazdık
    retrofit çalışırken base+get içindekileri birleştirir.

    Neden @GET? İnternet dünyasında 4 temel hareket vardır:
    1-GET: Veri getir (Okuma) -> Biz bunu kullanıyoruz.
    2-POST: Veri gönder (Kayıt olma, Form doldurma).
    3-PUT: Veri güncelle (Profil düzenleme).
    4-DELETE: Veri sil.
Biz sadece "Filmleri listele" dediğimiz için GET (Getir) yöntemini kullanıyoruz.




    9-
    retrofitInstance neden yazdık benzetmesi :
    * TmdbApi (Interface): Evindeki Prizdir.
    Görünüşte elektriği verecek yer orasıdır ama arkasında kablo yoksa, santrale bağlı değilse priz tek başına plastikten ibarettir. Çalışmaz.

    * RetrofitInstance (Object): Şehrin Elektrik Santralidir.
    Prizlere (API'lere) hayat veren, elektriği (veriyi) pompalayan ana merkezdir.

    TmdbApi: Ne istediğimizin listesi (Menü).
    RetrofitInstance: İsteği gerçekleştiren, bağlantıyı kuran, çeviriyi yapan ana mekanizma (Aşçı/Mutfak).
    Mutfağı (Instance) kurmazsan, menüdeki (Api) yemekler masaya gelmez.




    10-
     NEDEN "object"? (Singleton Deseni):
     Class yerine Object kullanırsak, uygulama açıldığında bu yapıdan SADECE 1 TANE üretilir.
     Eğer "class" yapsaydık, her veri çekeceğimizde "yeni bir santral" kurmamız gerekirdi.
     (Bu hem telefonun hafızasını şişirir hem de interneti yorar.)
     ===> "object" diyerek: "Tüm uygulama boyunca tek bir bağlantı merkezi olsun" diyoruz.
    (object RetrofitInstance {)



       NEDEN: private const val BASE_URL = "https://api.themoviedb.org/3/":
         private: Bu adresi sadece bu dosya bilsin,const (Constant): Bu değer SABİTTİR. Uygulama çalışırken asla değişmez.
         Bu sayede bilgisayar bunu en baştan hafızanın hızlı bir yerine yazar.

         NEDEN "by lazy"?
         Uygulama ilk açıldığında hemen internete bağlanmaya çalışma.
         Belki kullanıcı uygulamanın ayarlar kısmına girecek, film listesini açmayacak?
         "lazy" (tembel) diyerek: "Bu api değişkeni İLK KEZ ÇAĞRILDIĞINDA oluşturulsun" diyoruz.
         Bu, uygulamanın hızlı açılmasını sağlar.


        val api: TmdbApi by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL) // 1. Santralin adresi bu.
                .addConverterFactory(GsonConverterFactory.create()) // 2. Gelen veriyi (JSON) çevirecek tercüman bu.
                .build() // 3. Santrali inşa et.
                .create(TmdbApi::class.java) // 4. Prizlere elektriği ver (Interface'i canlandır).
        }
    }



    11-
    apı dekilerin nasıl tutulduğını anlamak:
    en başta sayfaya(TMDB) gittik refernce baktık oradan bizim ihtiyacımız olan popular ona bastıktan sonra assagı indiğimizde
    query params kısmı bizim için onemli(required(yazmazsak hata verir)   - optinal(default değer atar) kısımları var) burada 3 özellik
    gözüküyor ->language,page, region,

    !language ve page kısımlarında default değerleri varken regionun yok; biz de language ve page kısımlarını değiştiriyoruz çünkü default
    halleri işimize yaramaz ama region kısmı defaultu yok o yüzden gerek yok





    12-
    STATEFLOW: Canlı Akış
    eski sistemden farklı olarak dinamik bir yapı var. _movies de bu yapıyı kurduk, _movies 'e yeni film attığımız anda ekran kendinii günceller



    13-
    ViewModelScope.launch:Coroutine
    veri çekme işlemini ana ekranda yaparsak çekilene kadar ana ekran donar bu yüzden bu kod ile de işlemi arka plana atarız




    14-
    bizim tmdb apisinden gelen formatın şekli  { } bu şekilde bu da bir NESNEDİR(object). Bu hatta içinde liste barındıran bir kutudur.



    15-
    Data içinde database sınıflarında kullandıgımız room modullerini kullanabilmek için buil.gradle.kts de
    plugins içinde bu id("kotlin-kapt") yazısını ekledim

    dependencies kısmında ise:
    // ROOM VERİTABANI KÜTÜPHANELERİ
    val room_version = "2.6.1"

    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version") // Coroutines desteği için
    kapt("androidx.room:room-compiler:$room_version")      // Kod üretici (Annotation Processor)   şeklinde yazdık








    Filmleri ve dizileri kafamızdan uyduramayacağımız için dünyanın en popüler ücretsiz film veritabanı
    olan TMDB (The Movie Database) kullanacağız.








     */
}
