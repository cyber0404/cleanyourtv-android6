# CleanYourTV 6 — Launcher untuk Android 6

Fork **tidak resmi** dari [CleanYourTV](https://github.com/Gathin23/cleanyourtv)
untuk TV/STB Android lama yang masih menjalankan **Android 6 (API 23)**.
Launcher resmi CleanYourTV membutuhkan Android 8 (API 26) atau lebih baru,
sehingga tidak bisa dipasang di perangkat seperti ZTE B860H V1. Fork ini
menurunkan `minSdk` ke 23 supaya launcher bersih yang sama bisa dipakai di
perangkat tersebut.

**Gratis dan open source** (lisensi MIT). Dibuat dan dipelihara oleh
**Cyber 004**.

> **Status pengujian (jujur):** build bersih, lint NewApi, dan 372 unit test
> lulus di lingkungan build lokal. APK pertama (`3.7-android6`) **crash saat
> dibuka** di STB Android 6 asli (ZTE B860H V1, 2026-12-21):
> `NoClassDefFoundError: Lkotlin/jvm/internal/Intrinsics;` karena
> `kotlin-stdlib` transitif AndroidX hilang dari build tersebut.
> `3.7-android6.1` memperbaikinya dengan mendeklarasikan
> `kotlin-stdlib:1.7.10` secara eksplisit. Versi perbaikan ini **sudah
> terbukti di STB asli** ZTE B860H V1 (board `p212`, RAM 1 GB, layar
> 1920×1080, Android 6.0.1) pada 2026-12-21: terpasang, tampil bagus,
> remote bekerja, dan sudah dijadikan Home — tombol Home langsung kembali
> ke CleanYourTV 6 tanpa pilihan launcher, dan sesudah restart STB
> langsung masuk CleanYourTV 6. Sesudah debloat 23 aplikasi bawaan
> (dinonaktifkan, bukan dihapus) dan restart, STB yang sama terasa lebih
> ringan menurut pemiliknya.
> Jangan jadikan ini satu-satunya launcher sebelum Anda membuktikan sendiri
> tombol Home dan remote bekerja di perangkat Anda.

## Fitur

- Home screen bersih bergaya Apple TV: deretan aplikasi, dock, jam, dan
  wallpaper, tanpa iklan dan tanpa pelacakan.
- **Tanpa izin INTERNET** — launcher ini tidak mengakses jaringan sama sekali.
- Ringan, dirancang untuk TV/STB RAM 1 GB.
- Navigasi remote D-pad, termasuk tombol Home/Input/Settings pada banyak
  remote (sebagian lewat accessibility service opsional).
- Banyak bahasa, tema, dan kustomisasi lewat `config.xml`/tema seperti
  launcher aslinya.
- Berdampingan dengan launcher resmi: `applicationId`
  `id.cyber004.cleanyourtv6`, label aplikasi **CleanYourTV 6**, jadi tidak
  menimpa instalasi CleanYourTV resmi bila ada.

## Syarat

- Android TV / STB Android **6.0 (API 23) atau lebih baru**.
- ADB aktif (USB debugging atau ADB jaringan) untuk pemasangan.
- Sekitar 5 MB ruang kosong.

## Instal (aman, lewat ADB)

Panduan lengkap: [docs/INSTAL-ADB.md](docs/INSTAL-ADB.md). Intinya:

1. Backup dulu daftar paket perangkat Anda.
2. Pasang APK **berdampingan** — jangan menonaktifkan launcher lama.
3. Buka CleanYourTV 6 manual dari daftar aplikasi, tes remote dan D-pad.
4. Baru jadikan Home setelah terbukti jalan.
5. Rollback cukup `adb uninstall id.cyber004.cleanyourtv6`; launcher lama
   kembali seperti semula karena tidak pernah dinonaktifkan.

APK siap pakai tersedia sebagai artifact di tab **Actions** repo ini
(job `build`), dan sebagai file rilis pada tag `v*` bila ada.

## Build sendiri

Butuh JDK 17 dan Android SDK platform 34 + build-tools 34.0.0, serta
Gradle 8.9. Repo ini sengaja **tidak** membawa `gradle-wrapper.jar` biner,
jadi gunakan Gradle yang terpasang (atau workflow GitHub Actions di repo
ini):

```bash
gradle :app:testReleaseUnitTest :app:lintRelease :app:assembleRelease
# APK: app/build/outputs/apk/release/app-release.apk
```

APK rilis ditandatangani kunci debug (seperti upstream), karena memang
untuk sideload lewat ADB, bukan untuk app store.

## Perbedaan dari upstream

- `minSdk` 26 → **23**.
- `applicationId` `com.gathin.tvhome` → **`id.cyber004.cleanyourtv6`**,
  label **CleanYourTV 6** (paket Java internal tetap `com.gathin.tvhome`
  agar diff ke upstream kecil).
- **Core library desugaring** (`desugar_jdk_libs`) untuk `java.time`,
  `java.util.function`, dan API Java lain yang baru ada di API 24–26.
- Guard runtime + fallback untuk API Android 24–26 (mis.
  `UserManager.isUserUnlocked`, `TvInputInfo.isHidden`, ColorSpace,
  callback jaringan default, `getChangedPackages`).
- Font Outfit (resource `@font`, API 26) diganti keluarga font sistem
  (`sans-serif`, `sans-serif-light`, `sans-serif-medium`, …) seperti yang
  sudah dilakukan upstream untuk locale Vietnam.
- Aset biner upstream (banner/ikon `.jpg`, gambar Halloween `.webp`,
  `outfit.ttf`) diganti vektor XML buatan fork dengan nama resource yang
  sama, supaya repo ini murni teks dan bisa diaudit. Tampilan Halloween
  jadi gambar vektor sederhana, bukan emoji 3D seperti aslinya.
- `<uses-sdk>` eksplisit di manifest.

## Batasan dan risiko

- Ini fork komunitas, **bukan** produk resmi CleanYourTV/Gathin. Untuk
  Android 8+ gunakan launcher resmi dari
  [repo aslinya](https://github.com/Gathin23/cleanyourtv).
- Teruji di satu perangkat asli ZTE B860H V1 (lihat status di atas);
  perangkat Android 6 lain belum tentu sama. Fitur yang
  bergantung API baru (label input kustom, input tersembunyi, warna
  ColorSpace, deteksi paket berubah) memakai fallback sederhana di
  Android 6.
- Fork ini hanya launcher. Ia tidak melakukan debloat, tidak mengubah
  firmware, dan tidak menonaktifkan aplikasi apa pun.
- Pemasangan lewat ADB selalu atas risiko Anda; ikuti urutan aman di
  panduan instal dan jangan menonaktifkan launcher bawaan sebelum Home
  baru terbukti bekerja.

## Kredit dan lisensi

- Launcher asli: **Gathin** — [github.com/Gathin23/cleanyourtv](https://github.com/Gathin23/cleanyourtv),
  lisensi MIT (lihat [LICENSE](LICENSE)).
- Fork Android 6: **Cyber 004**. Rincian atribusi dan perubahan:
  [NOTICE.md](NOTICE.md).
- Lisensi repo ini: MIT, sama seperti upstream.
