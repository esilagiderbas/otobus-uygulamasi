# 🚌 Android Otobüs Bilet Rezervasyon Uygulaması

Kullanıcıların otobüs seferlerini arayabileceği, koltuk seçimi yapabileceği ve satın aldıkları biletleri yönetebileceği modern bir Android uygulaması.

## ✨ Özellikler

- **Kullanıcı Kayıt ve Giriş:** Şifreli giriş sistemi ve `SharedPreferences` entegrasyonu sayesinde oturumu açık tutma ve güvenli çıkış desteği.
- **Sefer Listeleme:** `DatePicker` ile tarih seçimi, nereden-nereye filtrelemesi ve uygun seferlerin `RecyclerView` ile listelenmesi.
- **Koltuk Seçim Ekranı:** `GridLayout` tabanlı görsel koltuk düzeni, dolu koltukların pasif gösterilmesi ve aynı koltuğun tekrar satılmasının engellenmesi.
- **Billet Satın Alma İşlemi:** Yolcu bilgileri formu, seçilen sefer/koltuk detaylarının gösterimi ve kart/nakit simülasyonu ile veritabanına kayıt.
- **Biletlerim Ekranı:** Kullanıcının satın aldığı geçmiş/aktif biletlerin listelenmesi, detay görüntüleme ve bilet iptal (koltuğu tekrar boşa çıkarma) işlemi.

## 🛠️ Teknik Detaylar

- **Dil:** Java
- **Minimum SDK:** API 24+ (Android 7.0)
- **Kullanılan Yapılar:** SharedPreferences, RecyclerView, GridLayout, DatePicker

## 🚀 Çalıştırma

Projeyi Android Studio ile açtıktan sonra Gradle senkronizasyonunun tamamlanmasını bekleyip doğrudan bir emülatör veya gerçek cihaz üzerinde çalıştırabilirsiniz.
