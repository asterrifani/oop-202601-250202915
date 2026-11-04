# Catatan Minggu 04: Polymorphism

## Yang saya kerjakan
Saya meng-override `hitungDenda(int)` di tiga subclass `Aset` yaitu `Ruang` (x1), `Laptop` (x2), dan `AlatLab` (x4). Saya juga mengisi dua overload yaitu `cari(...)` di `KatalogAset`. `cari(String)` mencari nama yang memuat kata tanpa membedakan huruf besar atau kecil, sedangkan `cari(String, JenisAset)` menambah syarat jenis aset.

## Keputusan desain
Validasi hari negatif (`IllegalArgumentException`) dan perhitungan dasar hari x `Varian.aktif().dendaPerHari` saya taruh di `Aset.hitungDenda`. Tiap subclass memanggil `super.hitungDenda(hariTerlambat)` lalu mengalikannya dengan multiplier jenisnya. Dengan begitu validasi dan tarif tidak ditulis tiga kali, dan tarif tidak di-hardcode. Hari 0 otomatis menghasilkan 0. Untuk `cari`, saya menulis loop sendiri di kedua overload.

## Kendala
- Kode `cari` sempat error "Unreachable code" karena baris `throw new UnsupportedOperationException` bawaan belum saya hapus. Setelah dihapus, error hilang.
- Versi awal `hitungDenda` di `AlatLab` hanya `hariTerlambat * 4`, sehingga tarif varian tidak ikut dihitung dan hari negatif tidak ditolak. Saya perbaiki dengan memakai `super.hitungDenda(...)`.

## Penggunaan AI
- Alat yang dipakai: Claude, co pilot
- Bagian yang dibantu AI: Codingan `Aset.hitungDenda` dan override `hitungDenda` di `Ruang`, `Laptop`, `AlatLab`; dua overload `cari` di `KatalogAset`; membaca error di tab Problems; menjelaskan isi tugas; dan cara menjalankan tes.
- Prompt utama:
  1. "jelaskan tugasnya disuruh ngapain aja"
  2. "overloading apa yang harus dilakukan di kode itu"
  3. (mengirim tangkapan layar tab Problems) untuk mencari penyebab error
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada
- Satu hal yang saya pahami lebih baik sekarang: overriding (nama dan parameter sama di subclass, metode yang jalan ditentukan saat runtime oleh tipe objek aslinya, disebut dynamic binding) berbeda dari overloading (nama sama tetapi parameter beda, dipilih saat kompilasi). Saya juga paham bahwa subclass bisa memakai `super` untuk menggunakan logika dari parent dan menambahkan perilakunya sendiri.