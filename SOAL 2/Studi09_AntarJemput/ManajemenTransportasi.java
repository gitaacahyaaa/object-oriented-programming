import java.util.*;

public class ManajemenTransportasi {
    private final ArrayList<Kendaraan> kendaraan = new ArrayList<>();
    public void tambah(Kendaraan k) { kendaraan.add(k); }
    public Kendaraan cari(String no) {
        for (Kendaraan k : kendaraan) if (k.getNomorKendaraan().equalsIgnoreCase(no)) return k;
        return null;
    }
    public void daftar(Siswa s, Kendaraan k) {
        for (Kendaraan x : kendaraan)
            if (x.berisi(s)) { System.out.println("Ditolak: sudah terdaftar di " + x.getNomorKendaraan()); return; }
        System.out.println(k.tambahPenumpang(s) ? "Berhasil." : "Ditolak: kendaraan penuh.");
    }
    public void info() { kendaraan.forEach(Kendaraan::tampilkanInfo); }
    public void laporan() {
        double total = 0;
        for (Kendaraan k : kendaraan) {
            k.laporan();
            total += k.getBiayaBulanan() * k.getJumlahPenumpang();
        }
        System.out.println("Total biaya transportasi siswa per bulan " + Input.rp(total));
    }
}
