public class SiswaReguler extends Siswa implements DapatDinilai {
    public SiswaReguler(String nis, String nama, String kelas, double t, double m, double a) {
        super(nis, nama, kelas, t, m, a);
    }
    @Override public double hitungPrestasi() { return hitungNilaiAkhir(); }
    @Override public String tentukanPredikat() {
        double n = hitungPrestasi();
        return n >= 85 ? "A" : n >= 75 ? "B" : n >= 60 ? "C" : "D";
    }
}
