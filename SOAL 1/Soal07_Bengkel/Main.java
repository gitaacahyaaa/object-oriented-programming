import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Sparepart> gudang = new ArrayList<>(List.of(
                new Sparepart("Oli", 60000, 5),
                new Sparepart("Kampas", 45000, 2),
                new Sparepart("Piston", 550000, 1)));
        ArrayList<Mekanik> mekanik = new ArrayList<>(List.of(new Mekanik("Andi"), new Mekanik("Beni")));
        ArrayList<Servis> riwayat = new ArrayList<>();
        int hariTerakhir = 1;
        while (true) {
            System.out.println("\n1.Servis 2.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 2);
            if (m == 0) break;
            if (m == 2) {
                double total = 0;
                for (Servis s : riwayat) total += s.total();
                System.out.println(riwayat.size() + " servis, " + Input.rp(total));
                for (Sparepart s : gudang) System.out.println(s.getNama() + " stok " + s.getStok());
                for (Mekanik k : mekanik) System.out.println(k.getNama() + " sisa " + k.getSisaJam() + " jam");
                continue;
            }
            int hari = Input.bulat("Hari ke", hariTerakhir, 100000);
            hariTerakhir = hari;
            String plat = Input.teks("Plat").toUpperCase();
            Servis s = Input.bulat("Jenis (1=Ringan, 2=Berat)", 1, 2) == 1
                    ? new ServisRingan(plat, hari)
                    : new ServisBerat(plat, hari, Input.bulat("Jam kerja", 1, 24));
            int jenisPart = Input.bulat("Berapa jenis sparepart", 0, gudang.size());
            for (int i = 0; i < jenisPart; i++) {
                Sparepart pilih = null;
                while (pilih == null) {
                    String nama = Input.teks("Nama sparepart");
                    for (Sparepart x : gudang) if (x.getNama().equalsIgnoreCase(nama)) pilih = x;
                    if (pilih == null) System.out.println("Sparepart tidak ditemukan.");
                }
                s.tambahPart(pilih, Input.bulat("Jumlah", 1, 1000));
            }
            if (!s.stokCukup()) { System.out.println("Ditolak: stok kurang."); continue; }
            Mekanik terpilih = mekanik.get(0);
            for (Mekanik k : mekanik) if (k.getSisaJam() > terpilih.getSisaJam()) terpilih = k;
            if (!terpilih.pakaiJam(s.jamKerja())) { System.out.println("Ditolak: mekanik tidak cukup."); continue; }
            if (s instanceof ServisBerat) {
                for (Servis lama : riwayat)
                    if (lama instanceof Bergaransi g && g.menjamin(s)) ((Bergaransi) s).klaimGaransi();
            }
            s.ambilStok();
            riwayat.add(s);
            System.out.println(terpilih.getNama() + ", jasa " + Input.rp(s.biayaJasa()) + ", total " + Input.rp(s.total()));
        }
    }
}
