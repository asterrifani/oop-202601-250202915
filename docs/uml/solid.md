## OCP (Open/Closed)
Kelas: Aset, Ruang, Laptop, AlatLab
Alasan: Kalau ada jenis aset baru seperti Proyektor, cukup menambah subclass baru yang extends Aset, sehingga Aset dan subclass lain tidak perlu diubah dan risiko merusak kode lama kecil.
## SRP (Single Responsibility Principle)
Kelas:Aset,DendaFlat,DendaProgresif
Alasan:Aset mengurus kode, nama, status, dan kondisi aset,sedangkan DendaFlat dan DendaProgresif masing-masing hanya mengurus satu aturan perhitungan denda.Jadi kalau rumus progresif berubah,yang diubah hanya DendaProgresif,bukan Aset.
