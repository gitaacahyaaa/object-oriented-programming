public class EkskulOlahraga extends Ekstrakurikuler {
    private double perlengkapan;
    public EkskulOlahraga(String k, String n, int kap, double biaya) { super(k, n, kap); perlengkapan = biaya; }
    @Override public double hitungBiayaKegiatan() { return 50000 + perlengkapan; }
}
