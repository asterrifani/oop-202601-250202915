# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya mengubah tiga exception supaya pesannya jelas. Saya membuat ubahStatus agar hanya menerima perpindahan status yang sah, dan ajukan agar memeriksa bentrok serta kuota laptop sebelum menambah peminjaman.

## Keputusan desain
Peminjaman DITOLAK dan DIBATALKAN tidak menempati jadwal, karena asetnya tidak akan diserahkan. DIAJUKAN tidak dihitung dalam kuota, karena peminjam belum memegang laptopnya (docs/asumsi.md A-07).

## Kendala
Saya sempat menulis kode di Peminjam.java, padahal seharusnya di Peminjaman.java. Saya juga sempat salah mengisi tujuan status TERLAMBAT, lalu mencocokkannya lagi dengan tabel aturan.

## Penggunaan AI
- Alat yang dipakai: Claude dan co pilot
- Bagian yang dibantu AI: penjelasan dan membenarkan kode-kode mengenai tiga exception, Peminjaman.ubahStatus, JadwalPeminjaman.ajukan dan bentrok.
- Prompt utama: "minggu 9 disuruh apa ini? tolong jelaskan hal yang di lakukan" dan "pelan pelan biar aku paham"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada
- Satu hal yang saya pahami lebih baik sekarang: status harus diubah setelah pengecekan, supaya kalau ditolak datanya tidak ikut berubah.