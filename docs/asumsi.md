# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Bentrok. Dua peminjaman pada aset yang sama yang bersentuhan di ujung (selesai sama dengan mulai) dianggap bentrok.
- Alasan: Pada pukul 11:00 aset masih dipakai peminjam pertama, jadi peminjam kedua tidak bisa mengambilnya tepat di jam yang sama. Tidak ada waktu untuk serah terima, pemeriksaan kondisi, atau keterlambatan kecil. Pilihan ini juga lebih aman: kalau salah, akibatnya hanya pengajuan ditolak, bukan dua orang berebut aset.
- Dampak ke kode: JadwalPeminjaman.bentrok memanggil method private bersinggunganAtauTumpangTindih, yang memakai rumus !a.getMulai().isAfter(b.getSelesai()) && !b.getMulai().isAfter(a.getSelesai()). Aset dibandingkan lewat kode asetnya (getKode().equals).
- Tes yang membuktikan: BatasBentrokTest.selesaiSamaDenganMulai (di folder mahasiswa/).


## A-02: rumus denda progresif
- Pertanyaan: Bagaimana denda dihitung agar makin berat bila makin lama terlambat? (syarat tes: 0 hari = 0, tidak pernah lebih murah dari flat, tidak pernah turun, hari ke-30 lebih mahal dari flat)
- Keputusan: 7 hari pertama sama dengan DendaFlat. Mulai hari ke-8, setiap hari kelebihan ditambah 50% dari tarif harian aset (aset.hitungDenda(1)). Rumus: flat + (tarifHarian x kelebihan) / 2, dengan kelebihan = hari - 7.
- Alasan: (tulis sendiri, misalnya: memberi toleransi seminggu, lalu menekan keterlambatan yang lama.)
- Dampak ke kode: DendaProgresif.hitung (konstanta BATAS_HARI = 7). Tarif harian sudah memuat multiplier jenis (Ruang 1x, Laptop 2x, AlatLab 4x) dan tarif varian (Varian.aktif().dendaPerHari), karena diambil dari aset.hitungDenda. Pembagian 2 memakai bilangan bulat, jadi ada pembulatan ke bawah, dan tambahannya tetap tidak pernah turun.


## A-07: status di jadwal dan di kuota
- Pertanyaan: Apakah DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota?
- Keputusan: DITOLAK dan DIBATALKAN tidak menempati jadwal. DIAJUKAN tidak dihitung dalam kuota.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak akan diserahkan asetnya. Pengajuan yang belum disetujui belum membuat peminjam memegang laptop.
- Dampak ke kode: JadwalPeminjaman.menempatiJadwal dan jumlahLaptopAktif.
- Tes yang membuktikan: belum dibuat

## A-08: pemetaan hierarki aset ke satu tabel
- Pertanyaan: Bagaimana Ruang, Laptop, dan AlatLab disimpan di satu tabel aset?
- Keputusan: Memakai skema bawaan, satu tabel aset dengan kolom jenis. Kolom khusus tiap jenis (kapasitas, spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) dibiarkan NULL bila tidak relevan.
- Alasan: Sederhana, tidak perlu JOIN antartabel, dan cukup untuk jumlah jenis aset yang hanya tiga.
- Dampak ke kode: JdbcAsetDAO.simpan mengisi kolom sesuai jenis aset (instanceof), dan JdbcAsetDAO.petakan membaca kolom sesuai kolom jenis lalu memanggil AsetFactory.
- Tes yang membuktikan: Minggu11DaoTest.simpanLaluCariRuang dan simpanLaluCariLaptop
## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
