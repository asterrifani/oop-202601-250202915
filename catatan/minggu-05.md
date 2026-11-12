# Catatan Minggu 05: Abstraksi

## Yang saya kerjakan
Saya menjadikan `Aset` sebagai abstract class yaitu `getJenis()` dan `hitungDenda(int)`, sedangkan `bisaDipinjam()` tetap diimplementasikan di `Aset`. Saya mengimplementasikan interface `AturanDenda` lewat dua class, yaitu `DendaFlat` dan `DendaProgresif` (denda makin berat jika semakin lama terlambat). 

## Keputusan desain
Karena `hitungDenda` jadi abstrak, `super.hitungDenda(...)` tidak bisa dipanggil lagi. Validasi hari negatif dan perhitungan hari x tarif varian dipindah ke `protected hitungDendaDasar` di `Aset`, lalu tiap subclass mengalikannya dengan multiplier (Ruang x1, Laptop x2, AlatLab x4).

## Kendala
- Setelah `hitungDenda` abstrak, tiga subclass error karena masih memanggil `super.hitungDenda(...)`. Saya mengganti panggilannya menjadi `hitungDendaDasar(...)`.
- Saya sempat salaah dalam penulisan kode.

## Penggunaan AI
- Alat yang dipakai: Claude dan Co Pilot
- Bagian yang dibantu AI: `Aset` (abstract class dan helper), override `hitungDenda` di tiga subclass, `DendaFlat`, `DendaProgresif`, serta membaca error di VS Code.
- Prompt utama:
  1. (menempel isi tugas Minggu 5 dan meminta penjelasan)
  2. "ruang diganti apa"
  3. (menempel `DendaProgresif.java` untuk dicek)
- Yang saya ubah atau tolak dari saran AI, dan alasannya: -
- Satu hal yang saya pahami lebih baik sekarang: abstract class dipakai saat subclass berbagi state dan sebagian perilaku (seperti `Aset`), sedangkan interface (seperti `AturanDenda`) hanya mendefinisikan kontrak yang bisa diimplementasikan class mana pun. Method abstrak memaksa tiap subclass menulis implementasinya sendiri, dan tidak bisa dipanggil lewat `super`.