import java.util.*;

public abstract class Ekstrakurikuler implements DapatMendaftar {
    private String kodeEkskul, namaEkskul;
    private int kapasitas, jumlahPeserta;
    private final ArrayList<Siswa> peserta = new ArrayList<>();
    public Ekstrakurikuler(String kode, String nama, int kapasitas) {
        kodeEkskul = kode; namaEkskul = nama; this.kapasitas = kapasitas;
    }
    public String getKodeEkskul() { return kodeEkskul; }
    public String getNamaEkskul() { return namaEkskul; }
    public int getJumlahPeserta() { return jumlahPeserta; }
    public boolean penuh() { return jumlahPeserta >= kapasitas; }
    public boolean berisi(Siswa s) { return peserta.contains(s); }
    @Override public boolean daftarPeserta(Siswa s) {
        if (penuh() || berisi(s)) return false;
        peserta.add(s);
        jumlahPeserta++;
        return true;
    }
    @Override public boolean batalkanPendaftaran(Siswa s) {
        if (!peserta.remove(s)) return false;
        jumlahPeserta--;
        return true;
    }
    public abstract double hitungBiayaKegiatan();
    public void tampilkanInfo() {
        System.out.println(kodeEkskul + " | " + namaEkskul + " | " + jumlahPeserta + "/" + kapasitas
                + " | " + Input.rp(hitungBiayaKegiatan()));
    }
    public void tampilkanPeserta() {
        tampilkanInfo();
        for (Siswa s : peserta) System.out.println("  - " + s.getNama());
    }
}
