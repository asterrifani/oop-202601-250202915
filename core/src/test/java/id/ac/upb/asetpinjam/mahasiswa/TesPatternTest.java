package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

@Tag("week10")
class TesPatternTest {

    @Test
    void factoryMenolakKapasitasNol() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMeneruskanKeAturan() {
        LayananDenda layanan = new LayananDenda((aset, hari) -> 100L);

        long hasil = layanan.hitung(new Ruang("R-1", "Aula", 10), 3);

        assertThat(hasil).isEqualTo(100L);
    }

    @Test
    void factoryMenolakLaptopSatuAtribut() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "Intel i5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakKapasitasHuruf() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "sepuluh"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakJenisNull() {
        assertThatThrownBy(() -> AsetFactory.buat(null, "X-1", "Aset"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMenolakAturanNull() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void peminjamanDitolakTidakBikinBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        var lama = TestSupport.pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);

        var baru = TestSupport.pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);

        assertThat(jadwal.bentrok(baru)).isFalse();
    }
    @Test
    void asetBerbedaTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(TestSupport.pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11));

        var baru = TestSupport.pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-2"), 9, 11);

        assertThat(jadwal.bentrok(baru)).isFalse();
    }
}

