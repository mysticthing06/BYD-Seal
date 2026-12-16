# Düzeltilmiş GitHub APK derlemesi

Bu pakette Android SDK kurulum adımı güncellendi. Eski `tools` paketini arayan `android-actions/setup-android` adımı kaldırıldı. GitHub'ın Ubuntu runner'ında bulunan Android command-line tools kullanılıyor.

## Uygulama
1. ZIP'i çıkar.
2. GitHub repository ana dizinindeki mevcut `.github/workflows/android.yml` dosyasını bu ZIP içindeki aynı yoldaki dosyayla değiştir.
3. Değişikliği commit et.
4. GitHub > Actions > Build Android APK > Run workflow ile yeniden çalıştır.

Proje ana dizininde `settings.gradle.kts`, `build.gradle.kts` ve `app` klasörü bulunmalıdır. İşlem başarılı olursa Actions çalıştırma sayfasındaki Artifacts bölümünden `SealU-Companion-debug-APK` indirilir; ZIP içinden `app-debug.apk` çıkarılır.

Bu debug/test APK'sıdır; mağaza dağıtımı için ayrıca release imzalama gerekir.
