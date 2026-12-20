# NOTICE — Atribusi dan perubahan fork

## Upstream

- Proyek asli: **CleanYourTV** oleh **Gathin**
  (<https://github.com/Gathin23/cleanyourtv>), lisensi MIT.
  Teks lisensi lengkap ada di [LICENSE](LICENSE) dan dipertahankan persis,
  termasuk baris copyright Gathin.
- Fork ini hanya mengambil folder `launcher/` dari upstream (bukan seluruh
  repo), pada versi launcher 3.7.

## Fork Android 6 (Cyber 004)

Fork tidak resmi ini dibuat dan dipelihara oleh **Cyber 004** agar launcher
bisa berjalan di Android 6 (API 23), contoh target ZTE B860H V1
(board `p212`, RAM 1 GB). Perubahan terhadap upstream:

1. `minSdk` 26 → 23; `versionName` `3.7-android6.1`, `versionCode` 18.
   (`3.7-android6`/`versionCode` 17 crash saat dibuka di STB Android 6 asli
   karena `kotlin-stdlib` transitif hilang; lihat poin 10.)
2. `applicationId` menjadi `id.cyber004.cleanyourtv6` dan label aplikasi
   menjadi **CleanYourTV 6**, supaya tidak bentrok dengan launcher resmi.
   Paket Java internal tetap `com.gathin.tvhome`.
3. Core library desugaring diaktifkan
   (`com.android.tools:desugar_jdk_libs:2.1.5`) untuk API Java
   `java.time`, `java.util.function`, `List.sort`, `Map.getOrDefault`,
   dan sejenisnya di bawah API 26.
4. Guard `Build.VERSION` + fallback untuk API Android 24–26:
   `UserManager.isUserUnlocked`, `AccessibilityService.disableSelf`,
   `View.forceHasOverlappingRendering`,
   `ConnectivityManager.registerDefaultNetworkCallback`,
   `PackageManager.getChangedPackages`, `Configuration.getLocales`,
   `TvInputInfo.isHidden`/`loadCustomLabel`,
   `BitmapFactory.Options.inPreferredColorSpace`, `Bitmap.Config.HARDWARE`,
   serta `Resources.getFont` di `UiFont`.
5. `WallpaperCaptions` membaca `captions.txt` dengan `BufferedReader`
   (bukan `java.nio.file.Files`, API 26).
6. Font: resource `@font/outfit*` (API 26) dan berkas `outfit.ttf`
   (Outfit, SIL Open Font License 1.1) **dihapus**; `values/fonts.xml`
   menunjuk keluarga font sistem seperti `values-vi` upstream.
7. Aset biner diganti vektor XML buatan fork dengan nama resource sama:
   - `drawable/banner.jpg` → `drawable/banner.xml`
   - `mipmap-xhdpi/ic_launcher.jpg` → `drawable/ic_launcher.xml`
   - `drawable-nodpi/halloween_bat.webp` → `drawable/halloween_bat.xml`
   - `drawable-nodpi/halloween_ghost.webp` → `drawable/halloween_ghost.xml`
   - `drawable-nodpi/halloween_pumpkin_dark.webp` →
     `drawable/halloween_pumpkin_dark.xml`
   - `drawable-nodpi/halloween_pumpkin_lit.webp` →
     `drawable/halloween_pumpkin_lit.xml`
   Gambar Halloween upstream adalah Microsoft Fluent Emoji 3D (MIT);
   penggantinya gambar vektor sederhana buatan fork, jadi tampilannya
   berbeda dari aslinya. Kode yang dulu memakai
   `BitmapFactory.decodeResource` untuk gambar itu kini memakai helper
   `DrawableBitmaps` yang me-rasterisasi vektor.
8. `<uses-sdk android:minSdkVersion="23" android:targetSdkVersion="34" />`
   eksplisit di manifest.
9. `gradle-wrapper.jar` tidak disertakan (repo murni teks); build memakai
   Gradle 8.9 terpasang atau workflow GitHub Actions.
10. `org.jetbrains.kotlin:kotlin-stdlib:1.7.10` dideklarasikan eksplisit.
    Konstruktor RecyclerView memanggil `customview-poolingcontainer`
    (Kotlin), jadi stdlib wajib ada saat runtime; build pertama yang
    kehilangannya crash di STB asli dengan
    `NoClassDefFoundError: Lkotlin/jvm/internal/Intrinsics;`
    (2026-12-21). Versi 1.7.10 selaras yang sudah diresolusi Gradle lewat
    `annotation-experimental:1.3.0`.

Tidak ada fitur inti yang dihapus diam-diam: semua pengurangan/fallback
di atas adalah konsekuensi API Android 6 dan dicatat di sini serta README.

## Lisensi dependensi

- AndroidX RecyclerView & DynamicAnimation: Apache License 2.0.
- Kotlin standard library (`kotlin-stdlib`): Apache License 2.0.
- `desugar_jdk_libs`: Apache License 2.0 / GPLv2+CE (OpenJDK).
- JUnit (test saja): Eclipse Public License 1.0.
