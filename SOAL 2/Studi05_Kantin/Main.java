import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Produk> produk = new ArrayList<>(List.of(
                new Makanan("P1", "Nasi Goreng", 15000, 10, 1000, "berat"),
                new Makanan("P2", "Roti Bakar", 10000, 8, 500, "ringan"),
                new Makanan("P3", "Mie Ayam", 12000, 5, 1000, "berat"),
                new Minuman("P4", "Es Teh", 4000, 20, "besar", 2000),
                new Minuman("P5", "Jus Jeruk", 8000, 6, "kecil", 3000)));
        double omzet = 0;
        while (true) {
            System.out.println("\n1.Produk 2.Belanja 3.TambahStok 4.Terlaris 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) produk.forEach(Produk::tampilkanProduk);
            else if (m == 2) {
                TransaksiKantin t = new TransaksiKantin();
                while (true) {
                    String kode = Input.teks("Kode produk (atau selesai)");
                    if (kode.equalsIgnoreCase("selesai")) break;
                    Produk p = cari(produk, kode);
                    if (p == null) System.out.println("Produk tidak ditemukan.");
                    else if (!t.tambah(p, Input.bulat("Jumlah", 1, 1000))) System.out.println("Ditolak: stok kurang.");
                }
                if (t.kosong()) continue;
                System.out.println("Total setelah diskon " + Input.rp(t.totalAkhir()));
                double total = t.totalAkhir();
                if (t.bayar(Input.positif("Uang"))) omzet += total;
                else System.out.println("Ditolak: uang kurang, transaksi dibatalkan.");
            } else if (m == 3) {
                Produk p = cari(produk, Input.teks("Kode produk"));
                if (p == null) System.out.println("Produk tidak ditemukan.");
                else { p.tambahStok(Input.bulat("Jumlah", 1, 10000)); p.tampilkanProduk(); }
            } else {
                ArrayList<Produk> urut = new ArrayList<>(produk);
                urut.sort(Comparator.comparingInt(Produk::getTerjual).reversed());
                System.out.println("Produk terlaris:");
                for (Produk p : urut) if (p.getTerjual() > 0) System.out.println(p.getNamaProduk() + ": " + p.getTerjual());
                System.out.println("Omzet " + Input.rp(omzet));
            }
        }
    }
    private static Produk cari(ArrayList<Produk> list, String kode) {
        for (Produk p : list) if (p.getKodeProduk().equalsIgnoreCase(kode)) return p;
        return null;
    }
}
