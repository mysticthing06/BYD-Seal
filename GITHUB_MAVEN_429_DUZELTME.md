# Maven 429 düzeltmesi

Bu sürüm settings.gradle.kts dosyasına Aliyun Central yansısını ekler. Böylece normal Maven Central isteği 429 ile sınırlandığında bağımlılıklar alternatif depodan alınabilir. Google Maven deposu AndroidX bağımlılıkları için korunmuştur.

## GitHub'a uygulama
1. ZIP'i çıkar.
2. İçindeki `settings.gradle.kts` dosyasını repository ana dizinindeki dosyayla değiştir.
3. İçindeki `.github/workflows/android.yml` dosyasını repository'deki aynı dosyayla değiştir.
4. İki dosyayı commit et.
5. Actions > Build Android APK > Run workflow ile tekrar çalıştır.

Not: Aliyun deposuna GitHub Actions ortamından erişilemiyorsa bu kez logda bağlantı/SSL hatası görülebilir. O durumda logun ilk gerçek hata satırını paylaş.
