# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Saya membuat Class Diagram dan Sequence Diagram di draw.io, lalu menulis penjelasan dua prinsip SOLID di solid.md. Class Diagram memuat paket model, kontrak, denda, katalog, jadwal, dan exception. Sequence Diagram menggambar pengajuan peminjaman dengan fragmen alt untuk skenario sukses dan bentrok.

## Keputusan desain
Prinsip SOLID yang saya tunjukkan adalah OCP (Aset, Ruang, Laptop, AlatLab) dan SRP (Aset, DendaFlat, DendaProgresif). Saya tidak memilih DIP karena LayananDenda masih TODO (minggu 10), jadi belum ada kelas yang memakai AturanDenda. KatalogAset dan JadwalPeminjam digambar dengan aggregation karena Aset dan Peminjaman dibuat di luar lalu dimasukkan lewat tambah().

## Kendala
Method bentrok dan ajukan di JadwalPeminjaman masih TODO (minggu 7 dan 9). Sequence Diagram saya gambar mengikuti kontrak di komentar kode, bukan implementasi yang sudah jalan.

## Penggunaan AI
- Alat yang dipakai: claude
- Bagian yang dibantu AI: kerangka berkas class dan sequence diagram
- Prompt utama: 
  1. penjelasan dan langkah langkahnya
  2. ya sesuai tugas dari minggu 6 ini kan ga sampe minggu 7
- Yang saya ubah atau tolak dari saran AI, dan alasannya: diawal memakai prinsip SOLID DIP lalu aku ganti dengan SRP.
- Satu hal yang saya pahami lebih baik sekarang:Definisi dari prinsip SOLID.