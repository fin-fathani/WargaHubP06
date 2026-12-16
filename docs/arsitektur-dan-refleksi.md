# Arsitektur dan Jawaban Refleksi — Praktikum 06

## Alur data

```mermaid
flowchart TD
  UI[Jetpack Compose: halaman dan komponen Material 3] --> VM[ViewModel & StateFlow]
  VM --> REPO[ReportRepository: otorisasi]
  VM --> AUTH[AuthRepository: autentikasi dan sesi dalam memori]
  REPO --> AUTH
  REPO --> DAO[ReportDao: query SQL terfilter]
  DAO --> ROOM[(Room 3: wargahub-p06.db)]
  VM --> PREF[Preferences: tema, urutan, opsi notifikasi]
  VM --> NOTIF[Notifier: izin sistem dan notifikasi umum]
```

1. **Autentikasi, otorisasi dan permission.** Autentikasi menjawab siapa yang masuk lewat email dan sandi demo; otorisasi menentukan apakah warga/petugas boleh melakukan aksi pada record tertentu; permission merupakan izin dari sistem Android, contohnya menampilkan notifikasi. Izin notifikasi tidak membuat warga menjadi petugas.
2. **Mengapa role tidak diambil dari checkbox/SharedPreferences?** Karena pengguna dapat mengubah pilihan UI dan preferensi; sumber hak akses harus berasal dari identitas yang diverifikasi. Di proyek ini akun demo memberikan role, lalu Repository memeriksa role dan owner setiap tindakan.
3. **Mengapa akses langsung ke ID akun lain tetap ditolak?** Angka ID dari navigasi bukan bukti kepemilikan. `readable` memeriksa `Policy.canRead`; edit/hapus juga mensyaratkan owner dan status BARU. DAO menambah syarat pada SQL UPDATE/DELETE.
4. **Mengapa kata sandi tidak `rememberSaveable`, sedangkan draf ada di ViewModel?** Sandi tidak boleh disimpan dalam saved instance state. Sebaliknya, draf bukan kredensial, sehingga aman dipertahankan di memori ViewModel ketika layar berotasi agar pengguna tak kehilangan pekerjaan sesaat.
5. **Apa yang bertahan setelah perubahan lingkungan?** Rotasi: state draf ViewModel biasanya bertahan. Logout: sesi hilang namun laporan/pengaturan di disk tetap ada. Force stop/proses berakhir: sesi memori hilang tetapi data Room dan preferensi bertahan. Clear storage/uninstall: data aplikasi lokal dapat hilang.
6. **Mengapa notifikasi gagal tidak membatalkan simpan?** Operasi utama adalah menyimpan record dalam Room. Notifikasi hanya bukti tambahan yang bergantung pada izin sistem. Maka kegagalannya tidak boleh mengubah kesimpulan keberhasilan CRUD.
7. **Mengapa UI konsisten?** `WargaTheme` memberi ColorScheme terang/gelap, Typography dan Shapes yang sama. `Page`, `InfoCard`, `Action` dan `ErrorText` membagi komponen bersama agar judul, spasi, tombol dan error terlihat seragam.
8. **Mengapa belum MVP produksi?** Akun demo dan peran hanya diperiksa di perangkat tunggal. Belum ada identitas warga terverifikasi, autentikasi/otorisasi server, audit, backup/retensi yang dievaluasi, maupun pengujian keamanan produksi. Status tindak lanjut hanyalah simulasi lokal.
