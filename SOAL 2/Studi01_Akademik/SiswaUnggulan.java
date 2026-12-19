public class SiswaUnggulan extends Siswa implements DapatDinilai {
    private double proyek;
    public SiswaUnggulan(String nis, String nama, String kelas, double t, double m, double a, double proyek) {
        super(nis, nama, kelas, t, m, a);
        this.proyek = proyek;
    }
    @Override public double hitungPrestasi() { return hitungNilaiAkhir() * 0.8 + proyek * 0.2; }
    @Override public String tentukanPredikat() {
        double n = hitungPrestasi();
        return n >= 85 ? "A" : n >= 75 ? "B" : n >= 60 ? "C" : "D";
    }
}
