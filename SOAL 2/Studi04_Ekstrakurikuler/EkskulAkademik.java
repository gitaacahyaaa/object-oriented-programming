public class EkskulAkademik extends Ekstrakurikuler {
    private double modul;
    public EkskulAkademik(String k, String n, int kap, double biaya) { super(k, n, kap); modul = biaya; }
    @Override public double hitungBiayaKegiatan() { return 30000 + modul; }
}
