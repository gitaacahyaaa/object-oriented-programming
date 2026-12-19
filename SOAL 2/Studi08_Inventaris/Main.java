public class Main {
    public static void main(String[] args) {
        InventarisSekolah inv = new InventarisSekolah();
        inv.tambah(new PeralatanElektronik("E1", "Laptop", 3, "Baik", 200000));
        inv.tambah(new PeralatanElektronik("E2", "Proyektor", 1, "Baik", 300000));
        inv.tambah(new PeralatanElektronik("E3", "Kamera", 1, "Rusak", 250000));
        inv.tambah(new PeralatanPraktikum("P1", "Mikroskop", 5, "Baik", 500000));
        inv.tambah(new Peminjam("G1", "Pak Made", "Guru"));
        inv.tambah(new Peminjam("S1", "Ani", "Siswa"));
        while (true) {
            System.out.println("\n1.Pinjam 2.Kembali 3.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 3);
            if (m == 0) break;
            if (m == 3) { inv.laporan(); continue; }
            Peminjam p = inv.cariPeminjam(Input.teks("ID peminjam"));
            Peralatan a = inv.cariAlat(Input.teks("Kode barang"));
            if (p == null || a == null) { System.out.println("Ditolak: data tidak ditemukan."); continue; }
            int hari = Input.bulat("Hari ke", 1, 100000);
            if (m == 1) inv.pinjam(p, a, hari);
            else inv.kembalikan(p, a, hari);
        }
    }
}
