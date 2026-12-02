package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.Peminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    /**
     * True jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     *
     * <p>Keputusan batas waktu (docs/asumsi.md A-01): rentang yang bersentuhan di ujungnya
     * (selesai sama dengan mulai) DIANGGAP bentrok.
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman ada : daftar) {
            boolean asetSama = ada.getAset().getKode().equals(baru.getAset().getKode());
            if (asetSama && bersinggunganAtauTumpangTindih(ada, baru)) {
                return true;
            }
        }
        return false;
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
        throw new UnsupportedOperationException("TODO minggu 9: ajukan");
    }
}