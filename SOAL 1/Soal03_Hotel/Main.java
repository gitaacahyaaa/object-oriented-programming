import java.util.*;

public class Main {
    private static final ArrayList<Kamar> kamar = new ArrayList<>();

    private static Kamar cari(String no) {
        for (Kamar k : kamar) if (k.getNomor().equalsIgnoreCase(no)) return k;
        return null;
    }
    public static void main(String[] args) {
        double pendapatan = 0;
        while (true) {
            System.out.println("\n1.TambahKamar 2.CheckIn 3.Layanan 4.CheckOut 5.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 5);
            if (m == 0) break;
            if (m == 5) {
                int isi = 0;
                for (Kamar k : kamar)
                    if (k.isTerisi()) { isi++; System.out.println(k.getNomor() + " - " + k.getTamu().getNama()); }
                System.out.println(isi + " kamar terisi, pendapatan " + Input.rp(pendapatan));
                continue;
            }
            String no = Input.teks("Nomor kamar");
            Kamar k = cari(no);
            if (m == 1) {
                if (k != null) { System.out.println("Ditolak: nomor sudah ada."); continue; }
                int jenis = Input.bulat("Jenis (1=Standar, 2=Suite)", 1, 2);
                double tarif = Input.positif("Tarif per malam");
                kamar.add(jenis == 1 ? new Standar(no, tarif, Input.ya("Extra bed")) : new Suite(no, tarif));
                System.out.println("Berhasil.");
                continue;
            }
            if (k == null) { System.out.println("Ditolak: kamar tidak ditemukan."); continue; }
            if (m == 2) {
                if (k.isTerisi()) { System.out.println("Ditolak: kamar terisi."); continue; }
                k.pesan(new Tamu(Input.teks("Nama tamu")));
                k.setJadwal(Input.bulat("Hari masuk (1=Senin)", 1, 7), Input.bulat("Jumlah malam", 1, 365));
                System.out.println("Check-in berhasil.");
            } else if (!k.isTerisi()) {
                System.out.println("Ditolak: kamar kosong.");
            } else if (m == 3) {
                if (k instanceof LayananTambahan l) {
                    l.tambahLayanan(Input.teks("Nama layanan"), Input.positif("Biaya"));
                    System.out.println("Layanan dicatat.");
                } else System.out.println("Ditolak: hanya untuk Suite.");
            } else {
                double biaya = k.hitungBiaya(k.getHariMasuk(), k.getMalam());
                double layanan = k instanceof LayananTambahan l ? l.totalLayanan() : 0;
                double pajak = (biaya + layanan) * 0.10;
                double total = biaya + layanan + pajak;
                System.out.println("Kamar  : " + Input.rp(biaya));
                System.out.println("Layanan: " + Input.rp(layanan));
                System.out.println("Pajak  : " + Input.rp(pajak));
                System.out.println("Total  : " + Input.rp(total));
                pendapatan += total;
                k.checkOut();
            }
        }
    }
}
