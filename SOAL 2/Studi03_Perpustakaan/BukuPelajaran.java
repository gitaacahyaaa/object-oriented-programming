public class BukuPelajaran extends Buku implements DapatDipinjam {
    public BukuPelajaran(String k, String j, String p, int s) { super(k, j, p, s); }
    @Override public int hitungBatasPinjam() { return 14; }
    @Override public double dendaPerHari() { return 1000; }
}
