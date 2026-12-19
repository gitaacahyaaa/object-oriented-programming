public class BeasiswaEkonomi extends CalonPenerima {
    private int tanggungan;
    public BeasiswaEkonomi(String nis, String n, String k, double p, int tanggungan) {
        super(nis, n, k, p);
        this.tanggungan = tanggungan;
    }
    @Override public double hitungSkorSeleksi() {
        double dasar = Math.max(0, 100 - getPenghasilanOrangTua() / 100000);
        return dasar * 0.8 + Math.min(tanggungan, 5) * 4;
    }
    @Override public double minimalSkor() { return 60; }
}
