public class EkskulSeni extends Ekstrakurikuler {
    private double bahan;
    public EkskulSeni(String k, String n, int kap, double biaya) { super(k, n, kap); bahan = biaya; }
    @Override public double hitungBiayaKegiatan() { return 40000 + bahan; }
}
