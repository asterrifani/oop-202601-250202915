package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.Peminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }


    /** Dua rentang [mulai, selesai] saling mengenai bila masing-masing mulai tidak setelah selesai yang lain. */
    private static boolean bersinggunganAtauTumpangTindih(Peminjaman a, Peminjaman b) {
        return !a.getMulai().isAfter(b.getSelesai()) && !b.getMulai().isAfter(a.getSelesai());
    }

    /** Semua peminjaman, diurutkan menaik menurut waktu mulai. Mengembalikan salinan, daftar asli tidak berubah. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> peta = new LinkedHashMap<>();
        for (Peminjaman p : daftar) {
            peta.computeIfAbsent(p.getAset().getKode(), kode -> new ArrayList<>()).add(p);
        }
        return peta;
    }

    /** Hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * TODO minggu 9: periksa lalu tambahkan.
     * Bentrok: PeminjamanBentrokException. Peminjam sudah memegang {@link #kuotaLaptop()} laptop yang
     * aktif (status DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi: KuotaHabisException.
     */
    public void ajukan(Peminjaman baru) {
        if (baru == null) {
            throw new IllegalArgumentException("peminjaman wajib diisi");
        }
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(baru.getAset().getKode());
        }
        String idPeminjam = baru.getPeminjam().id();
        if (baru.getAset().getJenis() == JenisAset.LAPTOP && jumlahLaptopAktif(idPeminjam) >= kuotaLaptop()) {
            throw new KuotaHabisException(idPeminjam, kuotaLaptop());
        }
        tambah(baru);
    }

    private long jumlahLaptopAktif(String idPeminjam) {
        return daftarMutable().stream()
                .filter(p -> p.getPeminjam().id().equals(idPeminjam))
                .filter(p -> p.getAset().getJenis() == JenisAset.LAPTOP)
                .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI 
                     || p.getStatus() == StatusPeminjaman.DIPINJAM)
                .count();
    }
        /**
     * True jika baru bentrok dengan peminjaman lain untuk aset yang sama.
     * Bersentuhan di ujung waktu dianggap bentrok (A-01).
     * DITOLAK dan DIBATALKAN tidak menempati jadwal (A-07).
     */
        public boolean bentrok(Peminjaman baru) {
        for (Peminjaman ada : daftar) {
            boolean asetSama = ada.getAset().getKode().equals(baru.getAset().getKode());
            if (asetSama && menempatiJadwal(ada) && bersinggunganAtauTumpangTindih(ada, baru)) {
                return true;
            }
        }
        return false;
    }

    private static boolean menempatiJadwal(Peminjaman p) {
        return p.getStatus() != StatusPeminjaman.DITOLAK
                && p.getStatus() != StatusPeminjaman.DIBATALKAN;
    }
}
