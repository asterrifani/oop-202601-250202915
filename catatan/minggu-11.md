# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya mengimplementasikan JdbcAsetDAO dan JdbcPeminjamanDAO dengan JDBC untuk PostgreSQL yang dijalankan lewat Docker. Semua tes DAO lulus (10 tes, total 77).

## Keputusan desain
Hierarki aset disimpan dalam satu tabel aset dengan kolom jenis (docs/asumsi.md A-08). Semua SQL memakai PreparedStatement, dan SQLException dibungkus DataAksesException. Objek aset dibuat kembali lewat AsetFactory.

## Kendala
Docker Desktop awalnya gagal menyala karena virtualisasi. Saya menjalankan wsl --install lalu restart, dan setelah itu Docker berjalan. Saya juga perlu mengatur DB_URL, DB_USER, dan DB_PASSWORD di terminal supaya tes DAO tidak di-skip.

## Penggunaan AI
- Alat yang dipakai: Claude dan Copilot
- Bagian yang dibantu AI: kerangka JdbcAsetDAO dan JdbcPeminjamanDAO, panduan setup Docker, serta membenarkan kode yang salah.
- Prompt utama: "apa yang harus dilakukan di minggu 11", "gimana cara setup dockernya".
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada.
- Satu hal yang saya pahami lebih baik sekarang: tanda tanya (?) pada PreparedStatement membuat masukan diperlakukan sebagai data, bukan sebagai perintah SQL.