# Seal U Companion v0.6 Pro — Teslim Notu

Bu klasör Android Studio'ya aktarılmak üzere hazırlanmış Kotlin + Jetpack Compose kaynak projesidir.

## Arkadaşına iletilecekler
- `SealU_Companion_v0.6/` proje klasörü (bu ZIP'in içindedir).
- Bu README ve `HANDOFF_TR.md` dosyası.

## Android Studio'da açma ve derleme
1. ZIP'i bir klasöre çıkarın.
2. Android Studio > **Open** ile `SealU_Companion_v0.6` klasörünü açın.
3. JDK 17 ve Android SDK Platform 36 kurulu olsun.
4. Gradle senkronizasyonunu tamamlayın.
5. Telefonu USB hata ayıklama ile bağlayın veya emülatör açın.
6. Run ile uygulamayı başlatın.
7. Derleme hatası olursa Android Studio'nun önerdiği uyumlu Gradle/AGP güncellemesini uygulayın ve yeniden senkronize edin.

## Bu teslimde bulunanlar
- Telefon ekranında alt gezinme çubuğu.
- 600dp ve üzeri genişlikte yatay/araç ekranı için sol gezinme rayı.
- Genel bakış, navigasyon, şarj, yolculuk ve araç sayfaları.
- Navigasyon hedefini Google Maps uygulamasına aktarma; Google Maps yoksa web yönlendirmesi.
- Demo verilerinin açıkça işaretlenmesi.

## Henüz yapılmamış / doğrulanmamış
- Bu ortamda Android SDK ve Gradle derlemesi yapılmadı; APK teslimi değildir.
- Kaynak kod gerçek cihazda test edilmedi.
- Uygulama içi harita, canlı trafik, sesli turn-by-turn, EV şarj istasyonu API'si ve rota üstü şarj optimizasyonu yoktur.
- BYD canlı telematik, batarya okuma, klima/kilit gibi uzaktan komutlar yoktur.
- Gerçek araç entegrasyonu için üretici tarafından yetkilendirilmiş API/erişim ve güvenli kimlik doğrulama gerekir.
- Şarj/menzil değerleri temsili demo veridir; gerçek araç durumu olarak kullanılmamalıdır.

## Teknik yapı
- Kotlin
- Jetpack Compose / Material 3
- Android Gradle Plugin 8.13.2
- Kotlin 2.2.21
- minSdk 26, targetSdk 36, compileSdk 36
- JDK 17
