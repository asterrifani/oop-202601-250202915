package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
                if (jenis == null) {
            throw new IllegalArgumentException("jenis aset wajib diisi");
        }
        return switch (jenis) {
            case RUANG -> {
                cekJumlah(atribut, 1);
                yield new Ruang(kode, nama, Integer.parseInt(atribut[0]));
            }
            case LAPTOP -> {
                cekJumlah(atribut, 2);
                yield new Laptop(kode, nama, atribut[0], atribut[1]);
            }
            case ALAT_LAB -> {
                cekJumlah(atribut, 2);
                yield new AlatLab(kode, nama, atribut[0], TingkatRisiko.valueOf(atribut[1].toUpperCase()));
            }
        };
    }

    private static void cekJumlah(String[] atribut, int jumlahYangDiharapkan) {
        if (atribut == null || atribut.length != jumlahYangDiharapkan) {
            throw new IllegalArgumentException("Jumlah atribut tidak sesuai");
        }
    }
}
