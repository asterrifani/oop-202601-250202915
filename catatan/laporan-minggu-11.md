# Laporan Minggu 11: Persistensi Data: DAO dan JDBC

## 1. Tujuan dan ruang lingkup
Memisahkan akses data dari logika bisnis dengan pola DAO, dan menyimpan data aset dan peminjaman ke PostgreSQL memakai JDBC.

## 2. Desain
- JdbcAsetDAO dan JdbcPeminjamanDAO mengimplementasikan interface AsetDAO dan PeminjamanDAO.
- Semua SQL memakai PreparedStatement dengan tanda tanya, supaya masukan tidak dijalankan sebagai SQL (mencegah SQL injection).
- try-with-resources menutup koneksi otomatis, dan SQLException dibungkus DataAksesException.
- Objek aset dari database dibuat lewat AsetFactory, sehingga tidak ada logika pembuatan ganda.

## 3. Hasil
Ada 10 tes DAO yang lulus, dan total 77 tes lulus tanpa ada yang di-skip.

![Hasil tes minggu 11](asset/minggu-11-tes.png)

## 4. Keputusan dan asumsi
Hierarki aset disimpan dalam satu tabel aset dengan kolom jenis (docs/asumsi.md A-08).
Tes yang menurut saya paling penting: masukanBerbahayaTersimpanApaAdanyaBukanDieksekusi, karena membuktikan program aman dari SQL injection.

## 5. Kendala dan solusi
- Docker Desktop gagal menyala karena virtualisasi. Solusinya menjalankan wsl --install, lalu restart laptop.
- Tes DAO akan di-skip bila DB_URL tidak terbaca. Solusinya mengatur DB_URL, DB_USER, dan DB_PASSWORD di terminal yang sama, lalu memastikan baris Minggu11DaoTest muncul dengan Skipped: 0.
- Beberapa isian sempat keliru, misalnya getId() yang seharusnya id() karena Peminjam adalah record.

## 6. Refleksi
Yang akan saya ubah bila mengulang: menyiapkan Docker dan variabel DB_URL, DB_USER, dan DB_PASSWORD sejak awal sebelum menulis kode.