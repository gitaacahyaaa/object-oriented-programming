public class RawatJalan extends Pasien {
    private double obat;
    public RawatJalan(String rm, String nama, int usia, int gawat, Penjamin p, double obat) {
        super(rm, nama, usia, gawat, p);
        this.obat = obat;
    }
    @Override protected double biayaLayanan() { return 150000 + obat; }
}
