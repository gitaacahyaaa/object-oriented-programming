import java.util.*;

public class ManajemenLaboratorium {
    private final ArrayList<JadwalPenggunaan> jadwal = new ArrayList<>();
    public boolean ajukan(JadwalPenggunaan baru) {
        for (JadwalPenggunaan j : jadwal) if (j.bentrok(baru)) return false;
        return jadwal.add(baru);
    }
    public void tampilkan(String namaLab) {
        boolean ada = false;
        for (JadwalPenggunaan j : jadwal)
            if (j.getLab().getNamaLab().equalsIgnoreCase(namaLab)) { System.out.println(j.info()); ada = true; }
        if (!ada) System.out.println("Belum ada jadwal.");
    }
    public double totalBiaya() {
        double t = 0;
        for (JadwalPenggunaan j : jadwal) t += j.hitungBiayaOperasional();
        return t;
    }
}
