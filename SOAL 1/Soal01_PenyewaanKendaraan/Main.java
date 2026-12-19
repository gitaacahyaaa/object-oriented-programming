import java.util.*;

public class Main {
    private static final ArrayList<Kendaraan> daftar = new ArrayList<>();

    private static Kendaraan cari(String plat) {
        for (Kendaraan k : daftar) if (k.getPlat().equalsIgnoreCase(plat)) return k;
        return null;
    }
    public static void main(String[] args) {
        int transaksi = 0;
        double pendapatan = 0;
        while (true) {
            System.out.println("\n1.Tambah 2.Tersedia 3.Sewa 4.Kembalikan 5.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 5);
            if (m == 0) break;
            if (m == 1) {
                int jenis = Input.bulat("Jenis (1=Mobil, 2=Motor)", 1, 2);
                String plat = Input.teks("Plat");
                if (cari(plat) != null) { System.out.println("Ditolak: plat sudah ada."); continue; }
                double tarif = Input.positif("Tarif harian");
                if (jenis == 1) daftar.add(new Mobil(plat, tarif, Input.bulat("Jumlah kursi", 1, 60)));
                else daftar.add(new Motor(plat, tarif, Input.bulat("CC", 1, 3000)));
                System.out.println("Berhasil ditambahkan.");
            } else if (m == 2) {
                for (Kendaraan k : daftar)
                    if (k.isTersedia()) System.out.println(k.getPlat() + " - " + Input.rp(k.getTarifHarian()));
            } else if (m == 3) {
                Kendaraan k = cari(Input.teks("Plat"));
                if (k == null) { System.out.println("Ditolak: plat tidak ditemukan."); continue; }
                if (!k.isTersedia()) { System.out.println("Ditolak: sedang disewa."); continue; }
                int hari = Input.bulat("Lama sewa (hari)", 1, 365);
                double total = k.hitungBiaya(hari);
                if (k instanceof Asuransi a) total += a.hitungPremi(hari);
                k.sewa();
                transaksi++;
                pendapatan += total;
                System.out.println("Total: " + Input.rp(total));
            } else if (m == 4) {
                Kendaraan k = cari(Input.teks("Plat"));
                if (k == null || k.isTersedia()) System.out.println("Ditolak: tidak sedang disewa.");
                else { k.kembalikan(); System.out.println("Sudah dikembalikan."); }
            } else {
                System.out.println(transaksi + " transaksi, " + Input.rp(pendapatan));
            }
        }
    }
}
