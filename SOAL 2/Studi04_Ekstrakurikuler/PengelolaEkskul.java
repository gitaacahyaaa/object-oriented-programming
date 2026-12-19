import java.util.*;

public class PengelolaEkskul {
    private final ArrayList<Ekstrakurikuler> ekskul = new ArrayList<>();
    private final ArrayList<Siswa> siswa = new ArrayList<>();
    public void tambah(Ekstrakurikuler e) { ekskul.add(e); }
    public void tambah(Siswa s) { siswa.add(s); }
    public Siswa cariSiswa(String nis) {
        for (Siswa s : siswa) if (s.getNis().equalsIgnoreCase(nis)) return s;
        return null;
    }
    public Ekstrakurikuler cariEkskul(String kode) {
        for (Ekstrakurikuler e : ekskul) if (e.getKodeEkskul().equalsIgnoreCase(kode)) return e;
        return null;
    }
    private int jumlahIkut(Siswa s) {
        int n = 0;
        for (Ekstrakurikuler e : ekskul) if (e.berisi(s)) n++;
        return n;
    }
    public void daftar(Siswa s, Ekstrakurikuler e) {
        if (e.berisi(s)) System.out.println("Ditolak: sudah terdaftar di ekskul ini.");
        else if (jumlahIkut(s) >= 2) System.out.println("Ditolak: maksimal 2 ekskul.");
        else if (e.penuh()) System.out.println("Ditolak: kapasitas penuh.");
        else { e.daftarPeserta(s); System.out.println("Berhasil."); }
    }
    public void info() { for (Ekstrakurikuler e : ekskul) e.tampilkanInfo(); }
    public void laporan() {
        for (Ekstrakurikuler e : ekskul) e.tampilkanPeserta();
        System.out.println("Biaya per siswa:");
        for (Siswa s : siswa) {
            double total = 0;
            for (Ekstrakurikuler e : ekskul) if (e.berisi(s)) total += e.hitungBiayaKegiatan();
            System.out.println(s.getNama() + ": " + Input.rp(total));
        }
        int max = 0;
        for (Ekstrakurikuler e : ekskul) max = Math.max(max, e.getJumlahPeserta());
        System.out.println("Peserta terbanyak:");
        if (max == 0) System.out.println("Belum ada.");
        else for (Ekstrakurikuler e : ekskul)
            if (e.getJumlahPeserta() == max) System.out.println(e.getNamaEkskul() + " (" + max + ")");
    }
}
