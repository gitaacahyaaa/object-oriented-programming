import java.util.*;

public class Main {
    public static void main(String[] args) {
        Bangsal bangsal = new Bangsal(Input.bulat("Kapasitas bangsal", 0, 1000));
        ArrayList<Pasien> antrean = new ArrayList<>();
        ArrayList<Pasien> dirawat = new ArrayList<>();
        ArrayList<String> terdaftar = new ArrayList<>();
        double dariPasien = 0, klaim = 0;
        while (true) {
            System.out.println("\n1.Daftar 2.Proses 3.Pulangkan 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) {
                String rm = Input.teks("No RM").toUpperCase();
                if (terdaftar.contains(rm)) { System.out.println("Ditolak: No RM ganda."); continue; }
                String nama = Input.teks("Nama");
                int usia = Input.bulat("Usia", 0, 130);
                int gawat = Input.bulat("Kegawatan (1-5)", 1, 5);
                int jenis = Input.bulat("Jenis (1=Jalan, 2=Inap)", 1, 2);
                int kelas = 0, hari = 0;
                if (jenis == 2) {
                    kelas = Input.bulat("Kelas (1-3)", 1, 3);
                    hari = Input.bulat("Lama (hari)", 1, 365);
                }
                double obat = Input.desimal("Biaya obat", 0, 1e12);
                Penjamin p = Input.ya("BPJS") ? new BPJS() : null;
                antrean.add(jenis == 1 ? new RawatJalan(rm, nama, usia, gawat, p, obat)
                        : new RawatInap(rm, nama, usia, gawat, p, kelas, hari, obat));
                terdaftar.add(rm);
                System.out.println("Terdaftar.");
            } else if (m == 2) {
                antrean.sort(Comparator.comparingInt(Pasien::getKegawatan)
                        .thenComparingInt(Pasien::getUsia).reversed());
                int urutan = 1;
                for (Pasien p : antrean) {
                    if (p instanceof RawatInap) {
                        if (!bangsal.isi()) {
                            System.out.println(urutan++ + ". " + p.getNama() + " ditolak: bangsal penuh");
                            terdaftar.remove(p.getNoRM());
                            continue;
                        }
                        dirawat.add(p);
                    }
                    dariPasien += p.dibayarPasien();
                    klaim += p.tanggungan();
                    System.out.println(urutan++ + ". " + p.getNama() + " bayar " + Input.rp(p.dibayarPasien()));
                }
                antrean.clear();
            } else if (m == 3) {
                String rm = Input.teks("No RM");
                if (dirawat.removeIf(p -> p.getNoRM().equalsIgnoreCase(rm))) {
                    bangsal.kosongkan();
                    System.out.println("Pasien dipulangkan.");
                } else System.out.println("Ditolak: tidak sedang dirawat inap.");
            } else {
                System.out.println("Bangsal " + bangsal.getTerisi() + "/" + bangsal.getKapasitas());
                System.out.println("Dari pasien " + Input.rp(dariPasien) + ", klaim BPJS " + Input.rp(klaim));
            }
        }
    }
}
