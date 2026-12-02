# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Saya mengisi empat method di JadwalPeminjaman: bentrok, semuaUrutMulai, perAset, dan hapus. bentrok memeriksa peminjaman pada aset dengan kode yang sama dan melihat apakah rentang waktunya saling mengenai. semuaUrutMulai mengurutkan salinan daftar dengan Comparator menurut waktu mulai. perAset mengelompokkan peminjaman ke Map menurut kode aset, dan hapus menghapus berdasarkan id. Saya juga menulis tes untuk keputusan batas waktu di BatasBentrokTest.

## Keputusan desain
 peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama saya putuskan bentrok. Alasannya, pada pukul 11:00 aset itu masih dipakai peminjam pertama, jadi peminjam kedua tidak bisa mengambilnya tepat di jam yang sama. Tidak ada waktu untuk serah terima, pemeriksaan kondisi, atau keterlambatan kecil. Aturan ini juga lebih aman: kalau salah, yang terjadi hanya pengajuan ditolak, bukan dua orang berebut aset. Di kode, ini terlihat pada rumus bentrok yang memakai !isAfter di kedua arah, jadi rentang yang bersentuhan tetap dihitung. Tesnya adalah BatasBentrokTest.selesaiSamaDenganMulai.
Struktur data: saya memakai List saja (daftar) sebagai penyimpanan utama. Map hanya dibuat sementara di dalam perAset(). Alasannya, data peminjaman di memori masih sedikit, dan kalau Map disimpan permanen, saya harus menjaganya tetap sinkron dengan List setiap kali tambah dan hapus. Ada risiko lupa memperbarui salah satunya.
Aset dianggap sama bila kode asetnya sama (getKode().equals), bukan objeknya, karena tes membuat objek Ruang baru setiap kali.
Peminjaman berstatus DITOLAK atau DIBATALKAN saat ini masih dihitung dalam bentrok karena status belum diperiksa. Itu keputusan yang akan saya tangani di minggu 9.

## Kendala
Saya bingung mengerjakan pada week ini karna di suruh menentukan bats waktu bentroknya, tapi saya selesaikan dengan baik.

## Penggunaan AI
- Alat yang dipakai: Claude (Anthropic)
- Bagian yang dibantu AI: JadwalPeminjaman (bentrok, semuaUrutMulai, perAset, hapus) dan kerangka BatasBentrokTest.
- Prompt utama:
  1. "minggu 7 disuruh apa ini? 
  2. Apa itu bentrok dan tidak bentrok?
  3. Bantu saya merangkai code nya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Keputusan batas waktu saya yang menentukan, AI hanya menanyakannya dan tidak memutuskan untuk saya. Saya juga memeriksa bahwa aset dibandingkan lewat kodenya dan bukan objeknya.
- Satu hal yang saya pahami lebih baik sekarang: dua rentang waktu saling mengenai bila awal masing-masing tidak setelah akhir yang lain. Kalau memakai isAfter tanpa tanda "!" di sisi yang tepat, rentang yang bersentuhan di ujung dihitung bentrok. Saya juga paham kenapa Map cocok untuk mengelompokkan menurut kode aset: pencarian per kunci langsung, dan computeIfAbsent membuat List baru saat kunci belum ada.