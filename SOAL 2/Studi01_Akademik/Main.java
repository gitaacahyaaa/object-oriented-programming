public class Main {
    public static void main(String[] args) {
        Akademik a = new Akademik();
        a.tambah(new SiswaReguler("001", "Ani", "XI-A", 80, 75, 85));
        a.tambah(new SiswaReguler("002", "Budi", "XI-A", 60, 65, 70));
        a.tambah(new SiswaUnggulan("003", "Citra", "XI-B", 90, 88, 92, 95));
        a.tambah(new SiswaUnggulan("004", "Dodi", "XI-B", 75, 70, 72, 80));
        a.tambah(new SiswaReguler("005", "Eka", "XI-A", 95, 90, 85));
        while (true) {
            System.out.println("\n1.Laporan 2.Tambah 0.Keluar");
            int m = Input.bulat("Pilih", 0, 2);
            if (m == 0) break;
            if (m == 1) { a.laporan(); continue; }
            int jenis = Input.bulat("Jenis (1=Reguler, 2=Unggulan)", 1, 2);
            String nis = Input.teks("NIS"), nama = Input.teks("Nama"), kelas = Input.teks("Kelas");
            double t = Input.desimal("Tugas", 0, 100), u = Input.desimal("UTS", 0, 100), f = Input.desimal("UAS", 0, 100);
            Siswa s = jenis == 1 ? new SiswaReguler(nis, nama, kelas, t, u, f)
                    : new SiswaUnggulan(nis, nama, kelas, t, u, f, Input.desimal("Proyek", 0, 100));
            System.out.println(a.tambah(s) ? "Berhasil." : "Ditolak: NIS sudah ada.");
        }
    }
}
