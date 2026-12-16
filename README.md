# WargaHub P06 — Praktikum Pemrograman Mobile 06

**Mahasiswa:** Muhammad Alfin Fathani  
**NIM:** 240104040150  
**Dosen:** Muhayat, M.IT  
**Mata kuliah:** Praktikum Pemrograman Mobile (PTI23043)  
**Jenis:** Aplikasi Android pembelajaran, **MVP lokal satu perangkat** (bukan sistem kelurahan produksi)

## Ringkasan

Proyek **WargaHubP06** disusun berdasarkan Modul Praktikum 06 (bagian A–L). Aplikasi memakai **Kotlin**, **Jetpack Compose**, **Material Design 3**, **Room 3**, **Repository**, **StateFlow/ViewModel**, **Navigation Compose**, sesi autentikasi lokal dan `POST_NOTIFICATIONS` kontekstual.

Alur utama: Halaman Depan → Login → Beranda/Laporan/Layanan/Akun → Form/Rincian → Logout. Warga hanya boleh mengakses laporan miliknya, mengubah atau menghapus ketika status masih `BARU`. Petugas dapat membaca seluruh laporan dan menaikkan status `BARU → DIPROSES → SELESAI`, tetapi tidak boleh mengubah isi laporan. Pemeriksaan izin diterapkan di Repository; menutupi tombol saja tidak cukup.

## Mulai dari Android Studio (Windows)

1. Ekstrak ZIP, buka **Android Studio → Open**, kemudian pilih **folder `WargaHubP06`** (bukan file Kotlin). Pilih **Trust Project** bila Anda yakin terhadap arsip ini.
2. Persiapkan **Android SDK Platform 36**, **Build Tools 36.0.0**, JDK **17/21**, dan emulator API **33+** sesuai panduan modul. Siapkan internet untuk download Gradle, plugin, dan dependensi awal.
3. Tunggu **Gradle Sync**. Paket menyertakan `gradlew.bat`, `gradlew`, `gradle/wrapper/gradle-wrapper.properties`, dan launcher JAR. **Catatan:** launcher JAR adalah bootstrap minimal berbasis Java buatan paket ini (sumber disertakan di `gradle/wrapper/launcher-src`), **bukan binari Gradle Wrapper resmi**. Launcher mengunduh dan menjalankan Gradle 8.13. Setelah Gradle bisa dijalankan, Anda dapat menggantinya dengan Gradle Wrapper resmi menggunakan `gradle wrapper --gradle-version 8.13` jika dibutuhkan untuk pengumpulan.
4. Pilih device emulator yang hidup, lalu **Run app**. Pertama kali database kosong; buat data latihan melalui UI.
5. Jalankan perintah di Terminal Android Studio (PowerShell):

```powershell
.\gradlew.bat --version
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebugAndroidTest
.\gradlew.bat connectedDebugAndroidTest
.\gradlew.bat lintDebug
```

`connectedDebugAndroidTest` memerlukan emulator/HP aktif; menjalankan `assembleDebugAndroidTest` **tidak** sama dengan lulus tes UI perangkat.

## Identitas teknis

| Item | Nilai modul |
| --- | --- |
| Project | `WargaHubP06` |
| Application ID | `id.antasari.p06.wargahub` |
| compileSdk / targetSdk / minSdk | 36 / 36 / 26 |
| AGP / Gradle | 8.13.1 / 8.13 |
| Kotlin / Compose Compiler | 2.2.21 / 2.2.21 |
| Material 3 | Compose BOM 2025.10.01 |
| Room3 / KSP | 3.0.3 / 2.3.12 |
| Database | `wargahub-p06.db` (Room lokal) |

## Akun demo (fiktif)

| Nama | Email | Peran |
| --- | --- | --- |
| Nadia | `nadia@demo.local` | WARGA |
| Raka | `raka@demo.local` | WARGA |
| Petugas Demo | `petugas@demo.local` | PETUGAS |

**Sandi untuk ketiga akun latihan: `Warga#062026`**. Hanya fixture publik pengujian. Jangan menggunakan informasi warga sungguhan pada data maupun screenshot.

## Data latihan untuk uji manual

- Nadia — **P06-A-001**, judul `Lampu jalan padam di taman`, kategori `Lampu`, lokasi `Jalan Demo Utara`, deskripsi `Lampu jalan pada area taman simulasi mati saat malam sehingga jalan terlihat gelap.`
- Nadia — **P06-A-002**, judul `Sampah menumpuk di taman`, kategori `Sampah`, lokasi `Taman Fiktif Timur`, deskripsi `Tempat sampah pada taman latihan penuh selama beberapa hari dan membutuhkan penanganan.`
- Raka — **P06-B-001**, judul `Saluran air tersumbat`, kategori `Drainase`, lokasi `Jalan Contoh Barat`, deskripsi `Saluran air pada lokasi uji terlihat tersumbat dedaunan sehingga air menggenang.`

Teks penanda P06-A-001/P06-B-001 bisa ditambahkan pada judul (misalnya `P06-A-001 Lampu jalan padam`) agar dapat ditelusuri pada hasil uji. Semua catatan tersebut **harus dimasukkan melalui UI** agar membuktikan CRUD, bukan disisipkan ke source atau database.

## Lokasi hasil

- APK debug setelah build: `app/build/outputs/apk/debug/app-debug.apk`
- Skema Room setelah KSP: `app/schemas/`
- Laporan JVM: `app/build/reports/tests/testDebugUnitTest/index.html`
- Test perangkat: umumnya `app/build/reports/androidTests/connected/debug/index.html`
- Checklist screenshot **tanpa duplikasi**: `screenshots/PANDUAN_12_SCREENSHOT.md`
- Matriks M01–M28: `docs/hasil-uji.md`
- Panduan debugging: `docs/debugging.md`
- Penjelasan dan refleksi: `docs/arsitektur-dan-refleksi.md`
- Bahan laporan: `docs/bahan-laporan.md`

## Status pemeriksaan yang telah dilakukan

Kode produksi, file uji, resource XML, dan konfigurasi disalin dari blok Modul 06. File XML diperiksa bisa diparse, serta ketiga verifier PBKDF2 diperiksa cocok terhadap sandi demo. **Gradle Sync, compile Android, APK, uji unit/instrumentasi, screenshot, dan eksplorasi emulator belum dijalankan di lingkungan penyusunan ini** (tidak tersedia Android SDK/Gradle serta internet unduhan). Maka proyek **belum diklaim build sukses**, belum mempunyai APK, dan status M01–M28 masih **Belum Diuji** sampai dijalankan secara nyata.

### Batasan privasi

Tidak memakai server, `INTERNET`, GPS, kamera, atau kontak. Laporan tersimpan privat di Room, tetapi database **tidak dienkripsi**. Logout mengakhiri sesi dalam memori, tidak menghapus laporan. Force stop memerlukan login ulang; clear storage/uninstall dapat menghapus data. Notifikasi hanya memuat pesan umum dan harus diminta setelah pilihan pengguna.
