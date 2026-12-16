# Bahan Awal Laporan Praktikum 06 — WargaHub

**Nama:** Muhammad Alfin Fathani  
**NIM:** 240104040150  
**Mata Kuliah:** Praktikum Pemrograman Mobile (PTI23043)  
**Dosen:** Muhayat, M.IT

> Berkas ini adalah **draf narasi dan panduan isi**. Paragraf hasil pengujian ditulis sesudah app dijalankan. Jangan menulis seolah-olah hasil build/test telah dibuktikan.

## Judul

**Implementasi Aplikasi WargaHub Berbasis Jetpack Compose dengan Autentikasi, Otorisasi, Permissions, dan Privasi pada Android**

## Pendahuluan

Praktikum 06 membahas cara membangun aplikasi Android yang mempunyai tampilan, pengelolaan data, dan aturan hak akses dalam satu alur. Aplikasi yang dibuat bernama WargaHub, yaitu contoh sistem pencatatan masalah lingkungan yang disimpan secara lokal pada satu perangkat. Dalam proses pengembangan, Jetpack Compose dipakai untuk membuat halaman secara deklaratif, Material Design 3 dipakai untuk menyeragamkan tampilan, sedangkan Room digunakan sebagai penyimpanan laporan. Model ini bertujuan memahami proses pembuatan aplikasi tanpa menyatakan bahwa laporan benar-benar dikirim ke layanan pemerintah.

## Tujuan

Praktikum bertujuan membuat alur halaman depan, login dan empat tab utama; menerapkan autentikasi lokal dan pembatasan akses berdasarkan peran; menjalankan tambah, baca, ubah dan hapus laporan; memberikan opsi tema dan notifikasi; serta menguji validasi, persistensi, keadaan gagal, dan perlindungan data sederhana. Keberhasilan masing-masing tujuan harus dibuktikan melalui pengujian langsung pada perangkat dan pengujian otomatis.

## Pembahasan Implementasi

Pengembangan dimulai dengan menyiapkan proyek Kotlin baru menggunakan Empty Activity yang mendukung Compose. Susunan file dipisahkan menjadi domain, security, data, platform, ui, dan ui.theme. Pada lapisan domain, model menyatakan identitas, peran, status laporan, isi formulir, validasi, dan kebijakan akses. Akun Nadia, Raka, dan Petugas Demo menjadi data latihan dengan sandi demo yang telah ditentukan modul. Proses login membandingkan verifier kata sandi dan membuat sesi sementara di memori.

Room menyimpan judul, kategori, lokasi umum, deskripsi, identitas pemilik dan status laporan. Repository menjadi penghubung antara antarmuka dan DAO. Setiap permintaan baca atau perubahan data diperiksa berdasarkan sesi yang aktif. Warga hanya dapat membaca laporannya sendiri serta mengubah atau menghapusnya selama berstatus BARU. Petugas dapat membaca seluruh laporan di perangkat dan menaikkan status secara berurutan, tetapi tidak diberi izin mengganti isi laporan. Pemeriksaan ini tidak hanya mengandalkan ada atau tidaknya tombol pada layar.

Lapisan UI terdiri atas halaman depan, login, Beranda, Laporan, Layanan, Akun, formulir dan rincian. Beranda menampilkan ringkasan status dari database. Halaman Laporan menyediakan pencarian judul atau lokasi, filter status, dan pengelolaan record. Halaman Layanan menyediakan informasi penggunaan, bukan layanan daring yang mengirim permintaan ke kelurahan. Halaman Akun menampilkan role, pengaturan tema, urutan daftar, opsi notifikasi, informasi privasi, dan tombol logout.

Izin notifikasi dibuat bersifat pilihan. Android 13 atau lebih baru meminta POST_NOTIFICATIONS setelah pengguna mengaktifkan opsi dari halaman Akun. Bila izin ditolak, fitur pencatatan laporan tetap dapat digunakan. Pesan notifikasi tidak memuat isi laporan atau identitas. Aplikasi tidak membutuhkan izin kamera, kontak, ataupun lokasi, serta tidak mengklaim melindungi database dengan enkripsi.

## Bagian hasil yang harus dilengkapi setelah menjalankan aplikasi

1. **Perangkat dan build:** perangkat/emulator, API, JDK, konfigurasi SDK, tanggal build, berhasil/gagal, APK dan skema Room.
2. **Akun dan laporan:** tangkapan layar Nadia dengan minimal dua laporan, Raka dengan satu laporan dan tampilan Petugas; bukti penolakan akses lintas akun.
3. **State UI:** validasi formulir, pencarian/filter, hasil update/delete dan tema gelap.
4. **Permission:** dialog persetujuan aplikasi, hasil izin ditolak/diizinkan/dicabut pada perangkat/API yang dipakai.
5. **Pengujian:** isi M01–M28 sesuai `docs/hasil-uji.md` dan ringkasan HTML/XML test asli.
6. **Debugging:** tuliskan kegagalan test eksperimen batas judul, pemulihan nilai 5, test ulang, dan satu temuan usability yang diperbaiki.

## Kesimpulan Awal (perlu disesuaikan dengan hasil)

Dari sisi rancangan, WargaHub menghubungkan tampilan Compose, pengelolaan state ViewModel, aturan akses Repository, dan penyimpanan Room dalam satu proyek Android lokal. Pemisahan tugas antarlapisan membantu menjaga agar akses pengguna diperiksa sebelum data diubah. Kesimpulan tentang keberhasilan aplikasi, kelulusan tes, dan kestabilan fitur baru dapat ditetapkan setelah seluruh pengujian dijalankan dan hasil aktual dicatat. Praktikum ini juga menunjukkan bahwa keamanan aplikasi tidak cukup dilakukan dengan menyembunyikan tombol, karena izin tetap harus diperiksa pada lapisan pengelolaan data.

## Lampiran

Ikuti 12 judul gambar yang sudah disiapkan di `screenshots/PANDUAN_12_SCREENSHOT.md`; tambahkan keterangan hasil test **yang benar-benar dijalankan**. Laporan akhir dapat disusun dalam Times New Roman 12 pt, spasi 1,5, heading hitam, dan tanpa daftar isi sesuai format praktik sebelumnya.
