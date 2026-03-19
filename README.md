# Film ve Dizi Takip Uygulaması (Android)
Bu uygulama, kullanıcıların popüler film ve dizileri keşfetmesini, detaylı bilgilerine ulaşmasını ve kendi izleme listelerini oluşturmasını sağlayan modern bir **Android** uygulamasıdır. 
Okul kapsamında geliştirilen bu proje, güncel Android geliştirme standartları (Jetpack Compose, MVVM) gözetilerek inşa edilmiştir.

## Öne Çıkan Özellikler

* **Dinamik Veri Akışı:** TMDB (The Movie Database) API entegrasyonu ile gerçek zamanlı popüler içerik listeleme.
* **Gelişmiş Arama:** Kullanıcıların istedikleri film veya diziyi anlık olarak sorgulayabildiği arama motoru.
* **Kişiselleştirilmiş İzleme Listesi:** Beğenilen içeriklerin yerel veritabanına kaydedilmesi ve internet bağlantısı olmasa bile erişilebilmesi.
* **Modern UI/UX:** Jetpack Compose kullanılarak geliştirilmiş, akıcı ve kullanıcı dostu arayüz tasarımı.
* **Detaylı Analiz:** Her içerik için afiş, özet, puanlama ve çıkış tarihi gibi kapsamlı bilgilerin sunulması.

## Teknik ve Kütüphaneler
* **Dil:** Kotlin
* **UI Framework:** Jetpack Compose (Declarative UI)
* **Networking:** Retrofit & GSON (REST API yönetimi)
* **Local Database:** Room Persistence Library (Favori yönetimi için SQLite soyutlaması)
* **Image Loading:** Coil (Asenkron resim yükleme ve cache yönetimi)
* **Navigation:** Navigation-Compose (Ekranlar arası geçiş yönetimi)

## Mimari Yapı
Uygulama, veri kaynağı (TMDB API) ve yerel depolama (Room) arasında köprü kuran bir yapıya sahiptir. API'den gelen veriler `Retrofit` ile çekilirken, kullanıcı etkileşimleri sonucunda favoriye alınan içerikler `Room` veritabanında `favorites` tablosunda saklanmaktadır.

## Sunum ve Rapor
Projenin tasarım aşamalarını, teknik zorluklarını ve çözüm yöntemlerini içeren **detaylı proje raporu ve sunum dosyası** repo içerisinde yer almaktadır.
