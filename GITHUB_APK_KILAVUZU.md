# GitHub üzerinden APK oluşturma

1. Bu ZIP'i bilgisayarında bir klasöre çıkar.
2. GitHub'da yeni bir repository oluştur (ör. `SealU-Companion`).
3. Proje klasörünün İÇİNDEKİ dosya ve klasörleri repository'nin ana dizinine yükle. Ana dizinde `settings.gradle.kts`, `build.gradle.kts` ve `app` klasörü görünmeli.
4. `.github/workflows/android.yml` dosyasının da yüklendiğini kontrol et. GitHub web arayüzünde klasör oluşturmak için Add file > Create new file seçip dosya adı alanına `.github/workflows/android.yml` yazabilirsin.
5. Repository'de Actions sekmesine gir.
6. Soldan `Build Android APK` iş akışını seç ve `Run workflow` düğmesine bas. (main/master'a push yapınca da otomatik çalışır.)
7. İşlem tamamlanınca aynı çalıştırmanın sayfasında Artifacts bölümünden `SealU-Companion-debug-APK` dosyasını indir.
8. İnen ZIP'i aç. İçindeki `app-debug.apk` dosyasını Android telefonuna gönderip kur.

Notlar:
- Bu işlem imzalı mağaza sürümü değil, test amaçlı debug APK üretir.
- İlk derleme birkaç dakika sürebilir.
- Projede görünen batarya/menzil değerleri demo veridir. BYD canlı araç bağlantısı, uygulama içi navigasyon ve uzaktan araç kontrolü bu kaynak sürümünde bulunmuyor.
- Kaynak projede `gradlew` olmadığı için iş akışı Gradle 8.13'ü GitHub runner üzerinde kurup `gradle assembleDebug` komutunu çalıştırır.
