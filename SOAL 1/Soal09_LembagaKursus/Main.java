import java.util.*;

public class Main {
    public static void main(String[] args) {
        Kelas java1 = new KelasPraktik("JAVA1", 500000, 200000, 1, null);
        ArrayList<Kelas> kelas = new ArrayList<>(List.of(java1,
                new KelasTeori("WEB", 400000, 10, null),
                new KelasPraktik("JAVA2", 600000, 250000, 10, java1)));
        ArrayList<Peserta> peserta = new ArrayList<>(List.of(
                new Peserta("Ayu", 2000000), new Peserta("Bima", 600000)));
        while (true) {
            System.out.println("\n1.Daftar 2.Batal 3.IsiSaldo 4.Selesaikan 5.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 5);
            if (m == 0) break;
            if (m == 5) {
                for (Peserta p : peserta)
                    System.out.println(p.getNama() + " saldo " + Input.rp(p.getSaldo()) + ", kelas aktif " + p.jumlahAktif());
                continue;
            }
            String nama = Input.teks("Nama peserta");
            Peserta p = null;
            for (Peserta x : peserta) if (x.getNama().equalsIgnoreCase(nama)) p = x;
            if (p == null) { System.out.println("Ditolak: peserta tidak ditemukan."); continue; }
            if (m == 3) {
                p.isiSaldo(Input.positif("Jumlah"));
                System.out.println("Saldo " + Input.rp(p.getSaldo()));
                continue;
            }
            String kode = Input.teks("Kode kelas");
            Kelas k = null;
            for (Kelas x : kelas) if (x.getKode().equalsIgnoreCase(kode)) k = x;
            if (k == null) { System.out.println("Ditolak: kelas tidak ditemukan."); continue; }
            if (m == 1) {
                if (p.aktif(k) != null || k.getAntrean().contains(p) || p.sudahLulus(k))
                    System.out.println("Ditolak: sudah terdaftar, antre, atau lulus.");
                else if (k.getPrasyarat() != null && !p.sudahLulus(k.getPrasyarat()))
                    System.out.println("Ditolak: belum lulus " + k.getPrasyarat().getKode());
                else if (k.penuh()) {
                    k.getAntrean().add(p);
                    System.out.println("Kelas penuh, masuk antrean.");
                } else if (p.daftar(k)) {
                    k.isiKursi();
                    System.out.println("Terdaftar, saldo " + Input.rp(p.getSaldo()));
                } else System.out.println("Ditolak: saldo kurang.");
            } else if (m == 2) {
                if (k.getAntrean().remove(p)) { System.out.println("Keluar dari antrean."); continue; }
                if (!p.batal(k)) { System.out.println("Ditolak: tidak terdaftar."); continue; }
                k.lepasKursi();
                System.out.println("Dibatalkan, saldo " + Input.rp(p.getSaldo()));
                promosikan(k);
            } else {
                Pendaftaran d = p.aktif(k);
                if (d == null) { System.out.println("Ditolak: tidak terdaftar."); continue; }
                int nilai = Input.bulat("Nilai", 0, 100);
                int praktikum = Input.bulat("Nilai praktikum (0 jika teori)", 0, 100);
                int hadir = Input.bulat("Jumlah hadir", 0, 1000);
                int sesi = Input.bulat("Jumlah pertemuan", Math.max(1, hadir), 1000);
                p.setHasil(nilai, hadir * 100 / sesi, praktikum);
                d.selesaikan(k.lulus(p));
                System.out.println(d.isLulus() ? "Lulus" : "Tidak lulus");
                k.lepasKursi();
                promosikan(k);
            }
        }
    }
    private static void promosikan(Kelas k) {
        while (!k.penuh() && !k.getAntrean().isEmpty()) {
            Peserta p = k.getAntrean().remove(0);
            if (p.daftar(k)) {
                k.isiKursi();
                System.out.println(p.getNama() + " masuk dari antrean.");
            } else System.out.println(p.getNama() + " ditolak: saldo kurang");
        }
    }
}
