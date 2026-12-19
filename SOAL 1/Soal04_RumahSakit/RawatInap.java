public class RawatInap extends Pasien {
    private int kelas, hari;
    private double obat;
    public RawatInap(String rm, String nama, int usia, int gawat, Penjamin p, int kelas, int hari, double obat) {
        super(rm, nama, usia, gawat, p);
        this.kelas = kelas; this.hari = hari; this.obat = obat;
    }
    @Override protected double biayaLayanan() {
        double perHari = kelas == 1 ? 750000 : kelas == 2 ? 500000 : 300000;
        return perHari * hari + obat;
    }
}
