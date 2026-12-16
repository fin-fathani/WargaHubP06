# Pemeriksaan Berkas Paket — 15 Desember 2026

## Yang sudah diperiksa pada lingkungan penyusunan

- 20 sumber Kotlin produksi sesuai susunan dari modul Praktikum 06 (A–L).
- 4 file Kotlin test pada `test` serta `androidTest`.
- 6 file resource/manifest XML lolos parsing XML oleh Python ElementTree.
- Kotlin: kurung biasa/siku/kurawal serta pembatas string diperiksa statis menggunakan scanner sederhana; tidak ada ketidakseimbangan yang ditemukan.
- Tiga verifier PBKDF2-HMAC-SHA256 (120.000 iterasi; key 256 bit) cocok dengan sandi latihan `Warga#062026` untuk salt yang tertera di modul.
- `AndroidManifest.xml` meminta `POST_NOTIFICATIONS`, tidak meminta `INTERNET`.
- Tersedia skrip `gradlew`, `gradlew.bat`, konfigurasi 8.13, dan Java bootstrap launcher. Source Java dibuild menjadi `gradle-wrapper.jar` lokal dengan JDK 21 dan target Java 17; ini **bukan** wrapper resmi.
- Dokumentasi M01–M28 dan panduan 12 screenshot tersedia.

## Belum diperiksa dan tidak boleh diklaim berhasil

- Gradle Sync dan pengunduhan dependensi Android/Kotlin/Room.
- Compile Kotlin/Compose, pemrosesan KSP/Room dan generasi skema JSON Room.
- APK debug dan pemasangan APK di emulator/HP.
- Seluruh unit/Repository/Compose/connected UI test dan lint Android.
- Penolakan/izin/cabut notifikasi di Android API 33+ serta API 26–32.
- Pengambilan screenshot asli dan eksperimen debugging/usability.

**Alasan:** Android SDK, Gradle distribusi, emulator, dan akses jaringan untuk dependensi Android tidak tersedia di lingkungan penyusunan proyek. `app/schemas/` baru memiliki README dan JSON seharusnya dihasilkan otomatis setelah build. Kolom aktual hasil uji disiapkan sebagai **Belum Diuji**, bukan sebagai hasil fiktif.
