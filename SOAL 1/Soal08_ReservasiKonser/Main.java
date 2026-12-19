import java.util.*;

public class Main {
    public static void main(String[] args) {
        Venue venue = new Venue();
        ArrayList<Pembeli> pembeli = new ArrayList<>();
        ArrayList<Tiket> tiket = new ArrayList<>();
        int kuotaEarly = 3;
        double pendapatan = 0;
        while (true) {
            System.out.println("\n1.Denah 2.Pesan 3.Batalkan 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) venue.denah();
            else if (m == 2) {
                String nama = Input.teks("Nama");
                Pembeli p = null;
                for (Pembeli x : pembeli) if (x.getNama().equalsIgnoreCase(nama)) p = x;
                if (p == null) { p = new Pembeli(nama); pembeli.add(p); }
                int jenis = Input.bulat("Jenis (1=VIP, 2=Regular, 3=Promo)", 1, 3);
                int n = Input.bulat("Jumlah tiket", 1, 15);
                if (p.getJumlahTiket() + n > 4) { System.out.println("Ditolak: melebihi 4 tiket."); continue; }
                Kursi[] pilih = venue.cariBersebelahan(jenis == 1 ? 0 : jenis == 2 ? 1 : 2, jenis == 1 ? 0 : 2, n);
                if (pilih == null) { System.out.println("Ditolak: kursi bersebelahan tidak tersedia."); continue; }
                p.tambah(n);
                double total = 0;
                for (Kursi k : pilih) {
                    Tiket t = jenis == 1 ? new VIP(p, k) : jenis == 2 ? new Regular(p, k) : new Promo(p, k);
                    boolean early = !(t instanceof Promo) && kuotaEarly > 0;
                    if (early) kuotaEarly--;
                    t.bayar(early);
                    k.setTerisi(true);
                    tiket.add(t);
                    total += t.getDibayar();
                    System.out.print(k.getKode() + " ");
                }
                pendapatan += total;
                System.out.println("; " + Input.rp(total));
            } else if (m == 3) {
                String nama = Input.teks("Nama");
                String kode = Input.teks("Kode kursi");
                Tiket t = null;
                for (Tiket x : tiket)
                    if (x.getKursi().getKode().equalsIgnoreCase(kode)
                            && x.getPembeli().getNama().equalsIgnoreCase(nama)) t = x;
                if (t == null) { System.out.println("Ditolak: tiket tidak ditemukan."); continue; }
                if (!(t instanceof Refundable r)) { System.out.println("Ditolak: tiket Promo tidak bisa dibatalkan."); continue; }
                double refund = r.hitungRefund(Input.bulat("Hari sebelum konser", 0, 365));
                pendapatan -= refund;
                t.getKursi().setTerisi(false);
                t.getPembeli().kurangi();
                tiket.remove(t);
                System.out.println("Refund " + Input.rp(refund));
            } else {
                System.out.println(tiket.size() + " tiket aktif, pendapatan bersih " + Input.rp(pendapatan));
            }
        }
    }
}
