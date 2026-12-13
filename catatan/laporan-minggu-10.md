# Laporan Minggu 10: Design Pattern dan Testing

## 1. Tujuan dan ruang lingkup
Menerapkan pola Strategy dan Factory, serta menulis unit test sendiri.

## 2. Desain
- Strategy: LayananDenda menerima AturanDenda lewat konstruktor, sehingga aturan denda bisa diganti tanpa mengubah LayananDenda.
- Factory: AsetFactory.buat menjadi satu tempat untuk membuat Ruang, Laptop, dan AlatLab.

## 3. Hasil
67 tes lulus, 0 gagal.
![Tes minggu 10](asset/minggu-10-tes.png)
![Build sukses](asset/minggu-10-build.png)

## 4. Keputusan dan asumsi
Bentrok batas waktu (A-01) diuji di BatasBentrokTest. Peminjaman yang ditolak tidak menempati jadwal (A-07) diuji di TesPatternTest.
Tes yang menurut saya paling penting: bentrok batas waktu, karena kalau salah, satu aset bisa dipesan dua orang pada jam yang sama.

## 5. Kendala dan solusi
- Perintah mvn tidak dikenali di terminal. Solusinya menambahkan folder Maven proyek ke Path sebelum menjalankan tes.
- Tes jumlah sempat gagal karena tes buatan sendiri baru 8, sedangkan syaratnya 9. Solusinya menambah satu tes untuk aset yang berbeda.
- Saat membuat tes peminjaman ditolak, saya sempat memakai status DISETUJUI. Saya ganti menjadi DITOLAK agar sesuai dengan yang mau diuji.

## 6. Refleksi
Manfaat testing yang saya rasakan: kesalahan cepat ketahuan, dan saya bisa memastikan perubahan baru tidak merusak kode minggu sebelumnya.
Yang akan saya ubah bila mengulang: menulis tes sedikit demi sedikit sambil membuat kodenya, dan mencocokkannya dengan aturan.
