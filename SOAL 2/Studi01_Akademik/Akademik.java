import java.util.*;

public class Akademik {
    private static final double KKM = 75;
    private final ArrayList<Siswa> daftar = new ArrayList<>();
    public boolean tambah(Siswa s) {
        for (Siswa x : daftar) if (x.getNis().equalsIgnoreCase(s.getNis())) return false;
        return daftar.add(s);
    }
    public void laporan() {
        if (daftar.isEmpty()) { System.out.println("Belum ada data."); return; }
        double total = 0;
        int lulus = 0;
        Siswa max = daftar.get(0), min = daftar.get(0);
        for (Siswa s : daftar) {
            double n = s.hitungPrestasi();
            s.tampilkanData();
            String predikat = s instanceof DapatDinilai d ? d.tentukanPredikat() : "-";
            System.out.printf(" | nilai %.2f | %s%n", n, predikat);
            total += n;
            if (n >= KKM) lulus++;
            if (n > max.hitungPrestasi()) max = s;
            if (n < min.hitungPrestasi()) min = s;
        }
        System.out.printf("Rata-rata: %.2f%n", total / daftar.size());
        System.out.printf("Tertinggi: %s (%.2f)%n", max.getNama(), max.hitungPrestasi());
        System.out.printf("Terendah: %s (%.2f)%n", min.getNama(), min.hitungPrestasi());
        System.out.println("Lulus: " + lulus + ", tidak lulus: " + (daftar.size() - lulus));
    }
}
