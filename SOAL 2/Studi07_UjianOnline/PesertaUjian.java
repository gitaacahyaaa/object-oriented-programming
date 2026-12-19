import java.util.*;

public class PesertaUjian {
    private String nis, nama, kelas;
    private final LinkedHashMap<String, String> jawaban = new LinkedHashMap<>();
    private double nilaiAkhir;
    public PesertaUjian(String nis, String nama, String kelas) { this.nis = nis; this.nama = nama; this.kelas = kelas; }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public void setNama(String n) { nama = n; }
    public void setKelas(String k) { kelas = k; }
    public void simpanJawaban(String kodeSoal, String isi) { jawaban.put(kodeSoal, isi); }
    public String getJawaban(String kodeSoal) { return jawaban.getOrDefault(kodeSoal, ""); }
    public boolean sudahUjian() { return !jawaban.isEmpty(); }
    public double getNilaiAkhir() { return nilaiAkhir; }
    public void setNilaiAkhir(double n) { nilaiAkhir = n; }
}
