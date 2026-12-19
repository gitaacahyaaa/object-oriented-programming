import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Laboratorium> lab = new ArrayList<>(List.of(
                new Laboratorium("L1", "Lab A", 36, 30), new Laboratorium("L2", "Lab B", 24, 20)));
        ArrayList<Guru> guru = new ArrayList<>(List.of(
                new Guru("G1", "Pak Made", "Informatika"), new Guru("G2", "Bu Sari", "Matematika")));
        ManajemenLaboratorium m = new ManajemenLaboratorium();
        while (true) {
            System.out.println("\n1.Info 2.Ajukan 3.JadwalPerLab 4.TotalBiaya 0.Keluar");
            int p = Input.bulat("Pilih", 0, 4);
            if (p == 0) break;
            if (p == 1) {
                lab.forEach(Laboratorium::tampilkanInformasi);
                guru.forEach(Guru::tampilkanInformasi);
            } else if (p == 2) {
                String nip = Input.teks("NIP"), kode = Input.teks("Kode lab");
                Guru g = null;
                Laboratorium l = null;
                for (Guru x : guru) if (x.getNip().equalsIgnoreCase(nip)) g = x;
                for (Laboratorium x : lab) if (x.getKodeLab().equalsIgnoreCase(kode)) l = x;
                if (g == null || l == null) { System.out.println("Ditolak: data tidak ditemukan."); continue; }
                String tgl = Input.teks("Tanggal (yyyy-mm-dd)");
                try { java.time.LocalDate.parse(tgl); }
                catch (java.time.format.DateTimeParseException e) { System.out.println("Ditolak: tanggal salah."); continue; }
                int jam = Input.bulat("Jam mulai (7-16)", 7, 16);
                int durasi = Input.bulat("Durasi (jam)", 1, 17 - jam);
                if (!l.cukup(Input.bulat("Jumlah peserta", 1, 1000))) { System.out.println("Ditolak: melebihi kapasitas."); continue; }
                JadwalPenggunaan j = Input.bulat("Jenis (1=Praktikum, 2=Pembelajaran)", 1, 2) == 1
                        ? new Praktikum(tgl, jam, durasi, l, g, Input.bulat("Komputer dipakai", 1, l.getJumlahKomputer()))
                        : new Pembelajaran(tgl, jam, durasi, l, g);
                System.out.println(m.ajukan(j) ? "Jadwal diterima." : "Ditolak: jadwal bentrok.");
            } else if (p == 3) m.tampilkan(Input.teks("Nama lab"));
            else System.out.println("Total biaya " + Input.rp(m.totalBiaya()));
        }
    }
}
