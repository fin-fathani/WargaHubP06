# 12 Screenshot Utama — Praktikum 06 (Tidak Berulang)

Ambil gambar **dari emulator atau HP yang benar-benar menjalankan aplikasi**. Tidak perlu screenshot tiap ketukan, tiap halaman yang sama, atau tiap baris kode. Simpan sebagai PNG, nama persis seperti di bawah; **jangan menambahkan gambar rekayasa sebagai bukti**. Gunakan data fiktif. Usahakan satu gambar dapat menunjukkan dua aspek sekaligus secara alami.

| No. & nama file PNG | Yang ditampilkan | Mxx yang dibuktikan |
| --- | --- | --- |
| `01_depan_privasi.png` | Halaman depan dengan dialog “Privasi dan batas simulasi” terbuka. | M01, M26 |
| `02_login_ditolak.png` | Login dengan sandi salah; pesan error muncul (sandi harus tersamarkan). | M02 |
| `03_beranda_nadia.png` | Beranda sesudah login Nadia; nama dan hitungan laporan tampil. | M03, M16–M17 jika diuji terpisah |
| `04_validasi_form.png` | Form kosong/tidak valid; terlihat pesan batas judul atau isian. | M06 |
| `05_form_laporan_valid.png` | Form Nadia sudah diisi P06-A-001; kategori dan sebagian deskripsi terlihat, sebelum Simpan. | M07, M23 |
| `06_laporan_pencarian.png` | Tab Laporan dengan minimal dua laporan, kata kunci dan filter aktif. | M05/M07/M08/M11, pilih kondisi relevan |
| `07_rincian_warga.png` | Rincian laporan `BARU` milik Nadia, terlihat “Ubah” serta “Hapus”. | M09/M10 |
| `08_isolasi_raka.png` | Login Raka pada tab Laporan; hanya P06-B-001, tidak ada laporan Nadia. | M12 |
| `09_petugas_status.png` | Akun Petugas Demo membaca P06-A-001/P06-B-001, detail `DIPROSES` atau `SELESAI`; ada aksi perubahan status bila relevan. | M13, M14 |
| `10_layanan_panduan.png` | Tab Layanan dengan salah satu kartu panduan dibuka. | M04 |
| `11_akun_tema_gelap.png` | Tab Akun dalam tema gelap: peran, switch pengaturan, logout tampak. | M18, M28 |
| `12_izin_notifikasi.png` | Dialog izin sistem Android 13+ ketika pengguna mengaktifkan notifikasi dari Akun (setelah dialog persetujuan aplikasi). | M19–M21 |

**Bukti teknik disarankan (bukan tangkapan layar antarmuka yang berulang):** hasil `testDebugUnitTest` / `connectedDebugAndroidTest` berupa HTML/XML, serta satu screenshot Build Output jika dosen meminta. Tambahkan bukti `13_hasil_test.png` **hanya bila perlu**; laporan test sesungguhnya lebih informatif.

## Urutan praktis agar screenshot cepat

1. Run app bersih → 01; tekan Mulai → salah sandi → 02.
2. Login Nadia → ambil 03, sebelum membuat laporan coba Simpan kosong → 04.
3. Isi P06-A-001 valid → 05 → Simpan; buat P06-A-002 → 06; masuk rincian A-001 → 07.
4. Uji edit/hapus konfirmasi, lalu logout. Login Raka → buat P06-B-001 → 08.
5. Login Petugas Demo → naikkan status A-001 → 09; buka tab Layanan/dialog → 10.
6. Buka Akun dan tema gelap → 11; pilihan notifikasi, pilih Lanjutkan pada persetujuan → 12.
7. Jalankan suite test dan debugging, perbarui `docs/hasil-uji.md` dan `docs/debugging.md` dengan hasil **aktual**.

**Tidak ada screenshot yang disertakan di ZIP ini**, karena perangkat Android harus dijalankan di komputermu untuk memperoleh bukti sebenarnya.
