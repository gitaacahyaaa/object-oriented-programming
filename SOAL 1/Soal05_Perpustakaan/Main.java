import java.util.*;

public class Main {
    private static final ArrayList<Koleksi> koleksi = new ArrayList<>();
    private static final ArrayList<Anggota> anggota = new ArrayList<>();

    private static Koleksi cariK(String kode) {
        for (Koleksi k : koleksi) if (k.getKode().equalsIgnoreCase(kode)) return k;
        return null;
    }
    private static Anggota cariA(String id) {
        for (Anggota a : anggota) if (a.getId().equalsIgnoreCase(id)) return a;
        return null;
    }
    public static void main(String[] args) {
        // Data awal sesuai skenario uji
        for (int i = 1; i <= 3; i++) {
            anggota.add(new Mahasiswa("M" + i, "Mahasiswa " + i));
            koleksi.add(new Buku("B" + i, "Buku " + i));
        }
        anggota.add(new Dosen("S1", "Dosen 1"));
        koleksi.add(new DVD("D1", "DVD 1"));
        int hariTerakhir = 1;
        while (true) {
            System.out.println("\n1.Pinjam 2.Kembali 3.Reservasi 4.BayarDenda 5.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 5);
            if (m == 0) break;
            if (m == 5) {
                for (Anggota a : anggota)
                    System.out.println(a.getId() + " pinjam " + a.getJumlahPinjam() + ", denda " + Input.rp(a.getDenda()));
                for (Koleksi k : koleksi)
                    System.out.println(k.getKode() + " " + (k.isDipinjam() ? "dipinjam " + k.getPeminjam().getId() : "tersedia"));
                continue;
            }
            Anggota a = cariA(Input.teks("ID anggota"));
            if (a == null) { System.out.println("Ditolak: anggota tidak ditemukan."); continue; }
            if (m == 4) {
                if (a.getDenda() == 0) { System.out.println("Tidak ada denda."); continue; }
                if (a.bayar(Input.positif("Jumlah bayar"))) System.out.println("Sisa denda " + Input.rp(a.getDenda()));
                else System.out.println("Ditolak: melebihi denda.");
                continue;
            }
            Koleksi k = cariK(Input.teks("Kode koleksi"));
            if (k == null) { System.out.println("Ditolak: koleksi tidak ditemukan."); continue; }
            if (m == 3) {
                if (k instanceof Buku b && b.reservasi(a)) System.out.println("Antrean ke-" + b.posisi(a));
                else System.out.println("Ditolak: tidak bisa direservasi.");
                continue;
            }
            int hari = Input.bulat("Hari ke", hariTerakhir, 100000);
            hariTerakhir = hari;
            if (m == 1) {
                String alasan = a.pinjam(k, hari);
                System.out.println(alasan == null ? "Berhasil, jatuh tempo hari " + k.getJatuhTempo() : "Ditolak: " + alasan);
            } else {
                double d = a.kembalikan(k, hari);
                System.out.println(d < 0 ? "Ditolak: bukan pinjaman anggota ini."
                        : "Denda " + Input.rp(d) + ", total denda " + Input.rp(a.getDenda()));
            }
        }
    }
}
