import java.util.*;

public class Main {
    public static void main(String[] args) {
        Kurir kurir = new Kurir(Input.teks("Nama kurir"), Input.positif("Kapasitas (kg)"));
        ArrayList<Paket> daftar = new ArrayList<>();
        while (true) {
            System.out.println("\n1.TambahPaket 2.Muat 3.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 3);
            if (m == 0) break;
            if (m == 1) {
                String resi = Input.teks("Resi").toUpperCase();
                if (daftar.stream().anyMatch(x -> x.getResi().equals(resi))) {
                    System.out.println("Ditolak: resi ganda.");
                    continue;
                }
                int jenis = Input.bulat("Jenis (1=Reguler, 2=Kilat)", 1, 2);
                double berat = Input.positif("Berat (kg)");
                int p = Input.bulat("Panjang (cm)", 1, 1000);
                int l = Input.bulat("Lebar (cm)", 1, 1000);
                int t = Input.bulat("Tinggi (cm)", 1, 1000);
                int zona = Input.bulat("Zona (1-3)", 1, 3);
                daftar.add(jenis == 1 ? new Reguler(resi, berat, p, l, t, zona)
                        : new Kilat(resi, berat, p, l, t, zona, Input.positif("Nilai barang")));
                System.out.println("Ongkir " + Input.rp(daftar.get(daftar.size() - 1).hitungOngkir()));
            } else if (m == 2) {
                ArrayList<Paket> urut = new ArrayList<>();
                for (Paket x : daftar) if (x instanceof Kilat) urut.add(x);
                for (Paket x : daftar) if (x instanceof Reguler) urut.add(x);
                for (Paket x : urut) {
                    if (x.getStatus().equals("termuat")) continue;
                    x.setStatus(kurir.muat(x) ? "termuat" : "tertunda");
                    System.out.println(x.getResi() + " " + x.getStatus());
                }
            } else {
                double ongkir = 0, premi = 0;
                for (Paket x : daftar) {
                    System.out.println(x.getResi() + " " + x.getStatus() + ", ongkir " + Input.rp(x.hitungOngkir()));
                    if (!x.getStatus().equals("termuat")) continue;
                    ongkir += x.hitungOngkir();
                    if (x instanceof Diasuransikan d) premi += d.premi();
                }
                if (ongkir >= 200000) ongkir *= 0.95;
                System.out.println("Muatan " + kurir.getMuatan() + " kg, tagihan " + Input.rp(ongkir + premi));
            }
        }
    }
}
