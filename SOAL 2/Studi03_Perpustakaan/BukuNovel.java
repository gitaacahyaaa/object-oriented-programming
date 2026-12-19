public class BukuNovel extends Buku implements DapatDipinjam {
    public BukuNovel(String k, String j, String p, int s) { super(k, j, p, s); }
    @Override public int hitungBatasPinjam() { return 7; }
    @Override public double dendaPerHari() { return 2000; }
}
