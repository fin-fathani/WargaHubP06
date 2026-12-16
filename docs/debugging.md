# Lembar Debugging dan Perbaikan — WargaHub P06

Status: **rencana reproduksi, belum dilakukan di emulator/Android Studio**. Modul meminta catatan temuan–perbaikan yang benar-benar diuji. Jangan memindahkan panduan ini ke laporan seolah-olah sudah dilakukan.

## Eksperimen teknis resmi modul: validasi judul

1. **Keadaan normal:** `Models.kt` → `Validation.errors()` menolak panjang judul kurang dari 5 karakter (cek `length !in 5..100`). Test `validationBoundaries` di `PolicyAndValidationTest.kt` berharap judul empat karakter ditolak.
2. **Langkah reproduksi:** ubah sementara `5..100` menjadi `4..100` (JANGAN commit perubahan ini). Jalankan `./gradlew testDebugUnitTest --tests '*PolicyAndValidationTest*'` atau `gradlew.bat` pada Windows.
3. **Harapan:** Test mendeteksi bahwa aturan baru salah dan **gagal** pada batas 4 karakter.
4. **Hasil aktual:** _isi setelah tes, sertakan cuplikan kegagalan tanpa data sensitif_.
5. **Analisis:** Perubahan batas di satu titik menyebabkan ketidaksesuaian dengan spesifikasi panjang judul.
6. **Perbaikan:** Pulihkan `5..100`, lalu jalankan test yang sama **dan** seluruh `testDebugUnitTest`.
7. **Hasil uji ulang:** _isi lulus/gagal dan laporan test aktual_.
8. **Bukti:** _isi path report, screenshot yang benar-benar diperoleh, atau hash commit_.

**Jangan kirim source yang masih memakai `4..100`; folder ZIP ini mempertahankan batas `5..100`.**

## Breakpoint / Logcat

- Gunakan **Debug app**, pasang breakpoint pada `ReportRepository.save` di `Policy.canCreate` / `Policy.canEdit`. Uji login Nadia serta petugas tanpa memotret string sandi.
- Filter Logcat: `WargaHubP06`; cari label `AUTH_REJECTED`, `SAVE_OK`, `SAVE_REJECTED`, `ACTION_OK`, `ACTION_REJECTED`.
- Catat langkah → harapan → hasil aktual → bukti → dugaan penyebab → pemeriksaan → perubahan → hasil uji ulang.

## Eksperimen usability (wajib dilakukan dengan orang lain)

Minta satu orang mencoba **tambah → cari → buka rincian** tanpa arahan, menggunakan data fiktif. Isikan pengamatan di sini:

| Bagian | Hasil |
| --- | --- |
| Skenario dan perangkat | Belum diuji |
| Kesulitan pengguna yang diamati | Belum diisi |
| Bukti yang aman | Belum ada |
| Perbaikan spesifik yang dibuat | Belum ada |
| Hasil uji ulang oleh pengguna | Belum diuji |

Jangan menyatakan “perbaikan usability berhasil” sebelum ada pengamatan langsung dan uji ulang.
