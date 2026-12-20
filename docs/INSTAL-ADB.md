# Instal CleanYourTV 6 lewat ADB (aman)

Panduan generik untuk STB/TV Android 6+. Ganti `<IP-STB>` dengan alamat IP
perangkat Anda. Tidak ada langkah yang menonaktifkan launcher lama, jadi
rollback selalu mudah.

## 0. Syarat

- ADB terpasang di komputer (`adb version`).
- USB debugging / ADB jaringan aktif di STB, dan Anda sudah menekan
  **Izinkan/Allow** pada popup otorisasi di layar TV.
- File `CleanYourTV-Android6-B860H-v1.apk` (atau APK dari tab Actions /
  rilis repo ini).

## 1. Sambungkan dan backup daftar paket

```bash
adb connect <IP-STB>:5555
adb -s <IP-STB>:5555 shell getprop ro.build.version.sdk   # harus 23 atau lebih
adb -s <IP-STB>:5555 shell pm list packages -f > packages-sebelum.txt
adb -s <IP-STB>:5555 shell cmd package resolve-activity --brief \
  -a android.intent.action.MAIN -c android.intent.category.HOME
```

Catat launcher Home yang sekarang aktif dari perintah terakhir.

## 2. Pasang berdampingan

```bash
adb -s <IP-STB>:5555 install -r CleanYourTV-Android6-B860H-v1.apk
```

Launcher lama **tidak** disentuh. Aplikasi baru muncul sebagai
**CleanYourTV 6** (`id.cyber004.cleanyourtv6`).

## 3. Buka manual dan tes dulu

```bash
adb -s <IP-STB>:5555 shell am start -n id.cyber004.cleanyourtv6/com.gathin.tvhome.MainActivity
```

Di TV, periksa dengan remote asli:

- tampilan Home muncul utuh, tidak blank/crash;
- D-pad atas/bawah/kiri/kanan dan OK bergerak normal;
- membuka aplikasi dari tile bekerja;
- tombol Back kembali ke Home CleanYourTV 6.

Bila crash atau remote tidak jalan, berhenti di sini dan rollback
(langkah 5). Jangan lanjut menjadikan Home.

## 4. Jadikan Home (hanya setelah langkah 3 beres)

Di Android 6, cara paling aman adalah lewat pengaturan perangkat:
**Pengaturan → Aplikasi → Aplikasi default → Layar utama** (nama menu
berbeda-beda per firmware), pilih **CleanYourTV 6**.

Alternatif lewat ADB (Android 7+; di Android 6 sering tidak tersedia):

```bash
adb -s <IP-STB>:5555 shell cmd package set-home-activity \
  id.cyber004.cleanyourtv6/com.gathin.tvhome.MainActivity
```

Lalu tekan tombol **Home** di remote asli dan pastikan CleanYourTV 6 yang
muncul. Restart STB sekali dan pastikan Home tetap CleanYourTV 6.

**Jangan menonaktifkan launcher bawaan** sebelum Home baru terbukti
bekerja sesudah restart. Fork ini tidak membutuhkan launcher lama
dinonaktifkan.

## 5. Rollback / uninstall

```bash
adb -s <IP-STB>:5555 uninstall id.cyber004.cleanyourtv6
```

Bila CleanYourTV 6 sedang menjadi Home, Android akan kembali menawarkan
launcher lama. Karena launcher lama tidak pernah dinonaktifkan, tidak ada
yang perlu dipulihkan selain memilihnya lagi sebagai Home bila diminta.

## 6. Sesudah selesai

Matikan ADB jaringan/USB debugging bila tidak lagi dibutuhkan. Port ADB
5555 adalah teks polos tanpa enkripsi; jangan biarkan terbuka terus.
