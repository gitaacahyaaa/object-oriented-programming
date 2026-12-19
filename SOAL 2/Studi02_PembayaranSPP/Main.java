import java.util.*;

public class Main {
    public static void main(String[] args) {
        KeuanganSekolah k = new KeuanganSekolah();
        k.tambah(new TagihanSPP("T1", "Ani", 1));
        k.tambah(new TagihanPraktikum("T2", "Ani", 2, 3));
        k.tambah(new TagihanSPP("T3", "Budi", 2));
        k.tambah(new TagihanKegiatan("T4", "Citra", 3, "studytour"));
        while (true) {
            System.out.println("\n1.Tagihan 2.BayarSatu 3.LunasiSemua 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) k.daftar();
            else if (m == 4) k.laporan();
            else {
                ArrayList<Tagihan> list = k.belumLunas(Input.teks("Nama siswa"));
                if (m == 2) {
                    String kode = Input.teks("Kode tagihan");
                    list.removeIf(t -> !t.getKodeTagihan().equalsIgnoreCase(kode));
                }
                int bulan = Input.bulat("Bulan sekarang", 1, 12);
                int tanggal = Input.bulat("Tanggal bayar", 1, 31);
                k.bayar(list, bulan, tanggal, m == 3);
            }
        }
    }
}
