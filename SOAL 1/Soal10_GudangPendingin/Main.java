import java.util.*;

public class Main {
    public static void main(String[] args) {
        Rak beku = new Rak("R1", Input.positif("Kapasitas rak beku R1"));
        Rak segar = new Rak("R2", Input.positif("Kapasitas rak segar R2"));
        ArrayList<Barang> barang = new ArrayList<>();
        ArrayList<String> kodeTerpakai = new ArrayList<>();
        int hari = 1;
        double pendapatan = 0;
        while (true) {
            System.out.println("\n1.Masuk 2.Periksa 3.Keluar 4.Laporan 0.Selesai");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 4) {
                System.out.printf("R1 %.0f/%.0f, R2 %.0f/%.0f, pendapatan %s%n", beku.getTerisi(),
                        beku.getKapasitas(), segar.getTerisi(), segar.getKapasitas(), Input.rp(pendapatan));
                continue;
            }
            hari = Input.bulat("Hari ini", hari, 100000);
            if (m == 1) {
                String kode = Input.teks("Kode").toUpperCase();
                if (kodeTerpakai.contains(kode)) { System.out.println("Ditolak: kode ganda."); continue; }
                String produk = Input.teks("Produk");
                int jenis = Input.bulat("Jenis (1=Beku, 2=Segar)", 1, 2);
                double kg = Input.positif("Berat (kg)");
                int exp = Input.bulat("Hari kadaluarsa", hari, 100000);
                Rak rak = jenis == 1 ? beku : segar;
                if (!rak.tambah(kg)) { System.out.println("Ditolak: " + rak.getKode() + " kurang."); continue; }
                barang.add(jenis == 1 ? new Beku(kode, produk, kg, hari, exp) : new Segar(kode, produk, kg, hari, exp));
                kodeTerpakai.add(kode);
                System.out.println("Masuk " + rak.getKode());
            } else if (m == 2) {
                Iterator<Barang> it = barang.iterator();
                while (it.hasNext()) {
                    Barang b = it.next();
                    if (!b.kadaluarsa(hari)) continue;
                    double tagihan = b.hitungSewa(b.getBerat(), hari) + 50000;
                    (b instanceof Beku ? beku : segar).kurangi(b.getBerat());
                    pendapatan += tagihan;
                    System.out.println(b.getKode() + " dibuang, tagihan " + Input.rp(tagihan));
                    it.remove();
                }
            } else {
                String produk = Input.teks("Produk");
                double minta = Input.positif("Jumlah (kg)");
                ArrayList<Barang> cocok = new ArrayList<>();
                double stok = 0;
                for (Barang b : barang)
                    if (b.getProduk().equalsIgnoreCase(produk) && !b.kadaluarsa(hari)) {
                        cocok.add(b);
                        stok += b.getBerat();
                    }
                if (minta > stok + 1e-9) { System.out.println("Ditolak: stok kurang."); continue; }
                cocok.sort(Comparator.comparingInt(Barang::getHariKadaluarsa));
                double total = 0;
                for (Barang b : cocok) {
                    if (minta <= 1e-9) break;
                    double kg = Math.min(minta, b.getBerat());
                    total += b.hitungSewa(kg, hari);
                    System.out.println(b.getKode() + " keluar " + kg + " kg");
                    b.ambil(kg);
                    (b instanceof Beku ? beku : segar).kurangi(kg);
                    minta -= kg;
                    if (b.getBerat() <= 1e-9) barang.remove(b);
                }
                pendapatan += total;
                System.out.println("Biaya sewa " + Input.rp(total));
            }
        }
    }
}
