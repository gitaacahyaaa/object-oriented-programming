import java.util.*;

public class Main {
    public static void main(String[] args) {
        ManajemenTransportasi m = new ManajemenTransportasi();
        m.tambah(new MobilAntarJemput("M1", 2, "Renon", 300000, 10, 30));
        m.tambah(new BusSekolah("B1", 30, "Sanur", 200000, 4, 40));
        ArrayList<Siswa> siswa = new ArrayList<>(List.of(new Siswa("001", "Ani", "Renon"),
                new Siswa("002", "Budi", "Renon"), new Siswa("003", "Citra", "Sanur")));
        while (true) {
            System.out.println("\n1.Kendaraan 2.Daftar 3.Hapus 4.Laporan 0.Keluar");
            int p = Input.bulat("Pilih", 0, 4);
            if (p == 0) break;
            if (p == 1) m.info();
            else if (p == 4) m.laporan();
            else {
                String nis = Input.teks("NIS");
                Siswa s = null;
                for (Siswa x : siswa) if (x.getNis().equalsIgnoreCase(nis)) s = x;
                Kendaraan k = m.cari(Input.teks("Nomor kendaraan"));
                if (s == null || k == null) System.out.println("Ditolak: data tidak ditemukan.");
                else if (p == 2) m.daftar(s, k);
                else System.out.println(k.hapusPenumpang(s) ? "Dihapus." : "Ditolak: bukan penumpang.");
            }
        }
    }
}
