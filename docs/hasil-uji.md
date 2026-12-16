# Matriks Pengujian Manual WargaHub P06 (M01–M28)

**Mahasiswa:** Muhammad Alfin Fathani — 240104040150  
**Tanggal uji:** _isi setelah pengujian_  
**Perangkat/API:** _isi setelah pengujian_  
**Commit atau versi sumber:** _isi setelah pengujian_  
**Status:** Seluruh baris di bawah **Belum Diuji**; hasil harapan berasal dari Modul P06, bukan klaim pengujian nyata.

Isi kolom **Hasil aktual** dan ubah status menjadi **Lulus/Gagal** setelah benar-benar menjalankan scenario. Jangan mengubah jadi Lulus sekadar karena kode sudah dibuat.

| ID | Kondisi | Ringkasan uji | Harapan | Hasil aktual | Status | Bukti |
| --- | --- | --- | --- | --- | --- | --- |
| M01 | Depan & privasi | Buka aplikasi; privasi → tutup → Mulai | Keterangan lokal tampil, tidak ada dialog izin saat login | — | **Belum Diuji** | 01 |
| M02 | Login salah | Masukkan kredensial keliru | Pesan netral, beranda tidak terbuka | — | **Belum Diuji** | 02 |
| M03 | Login benar | Login Nadia | Beranda Nadia dan empat tab tersedia | — | **Belum Diuji** | 03 |
| M04 | Navigasi | Pindah tab, buka/tutup Layanan | Navigasi tepat dan panduan bekerja | — | **Belum Diuji** | 10 |
| M05 | Awal kosong | Buka Laporan saat database kosong | Empty state dan Tambah tersedia | — | **Belum Diuji** | 06 |
| M06 | Validasi | Masukkan judul 4, lokasi 2, deskripsi 19 | Pesan per field, tidak ada insert | — | **Belum Diuji** | 04 |
| M07 | Tambah | Tambah dua laporan Nadia, ID berbeda | Dua laporan tampil dengan data benar | — | **Belum Diuji** | 05 / 06 |
| M08 | Cari/filter | Cari judul/lokasi, filter dan reset | Daftar berubah sesuai kriteria tanpa hapus data | — | **Belum Diuji** | 06 |
| M09 | Ubah | Edit laporan Nadia berstatus BARU | ID/waktu tetap dan isi terbarui | — | **Belum Diuji** | 07 |
| M10 | Hapus batal | Buka konfirmasi lalu Batal | Record tetap ada | — | **Belum Diuji** | 07 |
| M11 | Hapus konfirmasi | Hapus laporan Nadia kedua | Record hilang, jumlah turun | — | **Belum Diuji** | 06 |
| M12 | Isolasi warga | Logout Nadia; login Raka, tambah miliknya | Data Nadia tidak terlihat dan akses langsung ditolak | — | **Belum Diuji** | 08 |
| M13 | Petugas | Login petugas; coba CRUD isi melalui repository test | Dapat baca semua tetapi tidak dapat CRUD isi | — | **Belum Diuji** | 09 |
| M14 | Status | Petugas naikkan A-001 dua kali | BARU → DIPROSES → SELESAI, tidak mundur | — | **Belum Diuji** | 09 |
| M15 | Pemilik sesudah diproses | Login Nadia, buka A-001 | Baca boleh; edit/hapus dilarang | — | **Belum Diuji** | 07 / 09 |
| M16 | Logout | Logout, Back, recent apps | Halaman terlindungi tidak terbuka tanpa login | — | **Belum Diuji** | 03 |
| M17 | Buka ulang | Force stop setelah simpan, login lagi | Sesi berakhir tetapi data & setelan pulih | — | **Belum Diuji** | 03 / 06 |
| M18 | Tema dan urutan | Ubah tema/urutan, rotasi, buka lagi | Tema dan urutan tetap serta terbaca | — | **Belum Diuji** | 11 |
| M19 | Izin ditunda/ditolak | API33+: Nanti → Tolak | Penolakan tidak menghalangi laporan | — | **Belum Diuji** | 12 |
| M20 | Izin diizinkan | API33+: Izinkan, uji notifikasi | Notifikasi umum tanpa data laporan | — | **Belum Diuji** | 12 |
| M21 | Cabut/blok izin | Cabut permission atau blok channel | Tanpa crash dan fitur laporan tetap bekerja | — | **Belum Diuji** | 12 |
| M22 | API 26–32 | Uji notifikasi perangkat API26–32 | Tidak meminta runtime permission; ikuti pengaturan channel | — | **Belum Diuji** | — |
| M23 | Rotasi dan keyboard | Rotasi form, keyboard, skala font | Draf bertahan dan konten dapat digulir | — | **Belum Diuji** | 05 |
| M24 | Ketukan ganda | Ketuk Simpan/Hapus/Status saat sibuk | Tidak menduplikasi operasi | — | **Belum Diuji** | — |
| M25 | ID tidak sah | Akses ID akun lain/-99 di test | Repository menolak akses | — | **Belum Diuji** | 13* |
| M26 | Privasi | Periksa manifest, logcat, preferences | Tak ada password/PII/permission ekstra | — | **Belum Diuji** | 13* |
| M27 | Offline | Mode pesawat setelah aplikasi terpasang | Login demo, CRUD dan status tetap bekerja | — | **Belum Diuji** | 06 / 09 |
| M28 | Aksesibilitas | TalkBack, font besar, kedua tema | Teks, fokus, status dan tombol dapat dibaca | — | **Belum Diuji** | 11 |

*Bukti 13 hanya diperlukan bila mengabadikan test report/Logcat; jika tidak, tautkan laporan HTML/XML test yang sungguh dihasilkan. Angka bukti yang sama pada beberapa baris berarti satu gambar membuktikan beberapa aspek **yang memang tampak**, bukan pengambilan gambar berulang.*

## Ringkasan hasil otomatis — isi setelah menjalankan

| Jenis pemeriksaan | Perintah | Hasil aktual | Jumlah lulus/gagal | Bukti |
| --- | --- | --- | --- | --- |
| Build debug | `assembleDebug` | Belum Diuji | — | Build Output |
| Unit + Repository + Compose Host | `testDebugUnitTest` | Belum Diuji | — | HTML/XML report |
| Kompilasi test instrumentasi | `assembleDebugAndroidTest` | Belum Diuji | — | Build Output |
| Test UI emulator/HP | `connectedDebugAndroidTest` | Belum Diuji | — | Connected report |
| Lint | `lintDebug` | Belum Diuji | — | Lint report |

## Keputusan MVP

**Kandidat MVP / belum diverifikasi di perangkat.** Keputusan akhir baru diubah menjadi *MVP lokal lulus* bila persyaratan modul terpenuhi: APK build dan dapat dipasang; skema Room dihasilkan; M01–M21 dan M23–M28 lulus; M22 dinyatakan belum diverifikasi bila tak ada emulator API 26–32; uji Repository dan UI benar-benar dijalankan; serta ada catatan debugging dan satu temuan usability yang diperbaiki.
