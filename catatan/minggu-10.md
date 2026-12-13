# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya membuat LayananDenda dengan pola Strategy dan AsetFactory dengan pola Factory. Saya juga membuat tes sendiri di folder mahasiswa, dan semua tes minggu 1 sampai 10 lulus.

## Keputusan desain
LayananDenda menerima aturan denda lewat konstruktor supaya aturannya bisa diganti. Pembuatan aset dikumpulkan di AsetFactory (docs/asumsi.md A-01 dan A-07 diuji di folder mahasiswa).

## Kendala
Perintah mvn tidak dikenali, lalu saya menambahkan Maven proyek ke Path. Tes buatan sendiri juga sempat kurang satu.

## Penggunaan AI
- Alat yang dipakai: Claude dan CoPilot
- Bagian yang dibantu AI: kerangka kode LayananDenda dan AsetFactory, kerangka dan contoh tes di TesPatternTest.
- Prompt utama: "apa yang harus dilakukan di minggu 10" 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Lokasi laporan saya pindahkan dari docs ke catatan supaya berkumpul dengan catatan mingguan.
- Satu hal yang saya pahami lebih baik sekarang: dengan Factory, pemanggil cukup menyebut jenis aset dan objeknya dibuatkan di satu tempat.