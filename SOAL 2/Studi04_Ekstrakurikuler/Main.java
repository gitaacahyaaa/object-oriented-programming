public class Main {
    public static void main(String[] args) {
        PengelolaEkskul p = new PengelolaEkskul();
        p.tambah(new EkskulOlahraga("E1", "Futsal", 2, 100000));
        p.tambah(new EkskulSeni("E2", "Lukis", 10, 75000));
        p.tambah(new EkskulAkademik("E3", "Olimpiade", 10, 50000));
        p.tambah(new Siswa("001", "Ani", "X"));
        p.tambah(new Siswa("002", "Budi", "X"));
        p.tambah(new Siswa("003", "Citra", "XI"));
        while (true) {
            System.out.println("\n1.Ekskul 2.Daftar 3.Batal 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) p.info();
            else if (m == 4) p.laporan();
            else {
                Siswa s = p.cariSiswa(Input.teks("NIS"));
                Ekstrakurikuler e = p.cariEkskul(Input.teks("Kode ekskul"));
                if (s == null || e == null) System.out.println("Ditolak: data tidak ditemukan.");
                else if (m == 2) p.daftar(s, e);
                else System.out.println(e.batalkanPendaftaran(s) ? "Dibatalkan." : "Ditolak: tidak terdaftar.");
            }
        }
    }
}
