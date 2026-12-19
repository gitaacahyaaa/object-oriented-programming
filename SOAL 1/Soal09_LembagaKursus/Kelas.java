import java.util.*;

public abstract class Kelas implements Bersertifikat {
    private String kode;
    private double biaya;
    private int kapasitas, terisi;
    private Kelas prasyarat;
    private final ArrayList<Peserta> antrean = new ArrayList<>();
    public Kelas(String kode, double biaya, int kapasitas, Kelas prasyarat) {
        this.kode = kode; this.biaya = biaya; this.kapasitas = kapasitas; this.prasyarat = prasyarat;
    }
    public String getKode() { return kode; }
    public Kelas getPrasyarat() { return prasyarat; }
    public ArrayList<Peserta> getAntrean() { return antrean; }
    public boolean penuh() { return terisi >= kapasitas; }
    public void isiKursi() { terisi++; }
    public void lepasKursi() { if (terisi > 0) terisi--; }
    protected double biayaDiskon(int aktif) {
        return biaya * (aktif >= 2 ? 0.8 : aktif == 1 ? 0.9 : 1.0);
    }
    public abstract double hitungBiaya(int jumlahKelasAktif);
    @Override public boolean lulus(Peserta p) { return p.getNilai() >= 75 && p.getHadir() >= 80; }
}
