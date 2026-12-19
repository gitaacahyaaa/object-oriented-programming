import java.util.*;

public class Main {
    public static void main(String[] args) {
        Gudang g = new Gudang(Input.bulat("Stok kertas (lembar)", 0, 1000000),
                              Input.desimal("Stok bahan (m2)", 0, 1000000));
        ArrayList<Pesanan> antrean = new ArrayList<>();
        ArrayList<String> kodeTerpakai = new ArrayList<>();
        double omzet = 0;
        while (true) {
            System.out.println("\n1.Dokumen 2.Spanduk 3.Proses 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m <= 2) {
                String kode = Input.teks("Kode").toUpperCase();
                if (kodeTerpakai.contains(kode)) { System.out.println("Ditolak: kode ganda."); continue; }
                String nama = Input.teks("Pelanggan");
                if (m == 1) {
                    int hal = Input.bulat("Halaman", 1, 10000);
                    int salinan = Input.bulat("Salinan", 1, 10000);
                    antrean.add(new Dokumen(kode, nama, salinan, hal,
                            Input.ya("Berwarna"), Input.ya("Bolak-balik"), Input.ya("Ekspres")));
                } else {
                    double p = Input.positif("Panjang (m)");
                    double l = Input.positif("Lebar (m)");
                    antrean.add(new Spanduk(kode, nama, Input.bulat("Jumlah", 1, 10000), p, l));
                }
                kodeTerpakai.add(kode);
                System.out.println("Masuk antrean.");
            } else if (m == 3) {
                ArrayList<Pesanan> urut = new ArrayList<>();
                for (Pesanan p : antrean) if (p.isEkspres()) urut.add(p);
                for (Pesanan p : antrean) if (!p.isEkspres()) urut.add(p);
                for (Pesanan p : urut) {
                    if (p.prosesStok(g)) {
                        omzet += p.totalTagihan();
                        System.out.println(p.getKode() + " diproses, " + Input.rp(p.totalTagihan()));
                    } else System.out.println(p.getKode() + " ditolak: stok kurang");
                }
                antrean.clear();
            } else {
                System.out.printf("Kertas %d, bahan %.2f m2, omzet %s%n",
                        g.getStokKertas(), g.getStokBahan(), Input.rp(omzet));
            }
        }
    }
}
