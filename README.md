# KDV Hesaplama — APKCIM

KDV Hesaplama — bir tutarın üzerine KDV ekler veya KDV dahil tutardan KDV'yi çıkarır. %20 genel, %10 ve %1 indirimli oranlar hazır, özel oran yazılabilir; aynı matrah için üç oranı yan yana gösterir. Çevrimdışı, reklamsız, izinsiz. APKCIM (com.apkcim.kdv)

- **Sürüm:** 1.0.0 (versionCode 1)
- **Paket:** `com.apkcim.kdv`
- **En düşük Android:** 7.0 (API 24) · hedef Android 15 (API 35)
- **Lisans:** MIT
- **Web:** https://apkcim.com/apk/kdv-hesaplama/

## Kurulum
1. **Releases** bölümünden `apkcim-kdv-1.0.0.apk` dosyasını indirin.
2. Android, bilinmeyen kaynaklardan yükleme için tarayıcı ya da dosya yöneticisine izin istediğinde onaylayın.
3. Uygulamayı açın. Hesap, kayıt ya da internet bağlantısı gerekmez.

## Gizlilik
Uygulama tehlikeli izin istemez, reklam içermez, üçüncü taraf SDK kullanmaz ve veri toplamaz. Tüm hesaplamalar cihazda yapılır.

## Kaynaktan derleme
Proje yalnızca Android çerçeve API'lerini kullanır (AndroidX yok). `javac` + `d8` + `aapt2` (build-tools 35) ile derlenir ya da `src/` ve `res/` standart bir Android projesine (minSdk 24) eklenir.

**APKCIM** ekibi tarafından geliştirildi — hafif, ücretsiz, çevrimdışı ve açık kaynak uygulamalar.
