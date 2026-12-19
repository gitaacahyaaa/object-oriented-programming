public class BukuReferensi extends Buku {
    public BukuReferensi(String k, String j, String p, int s) { super(k, j, p, s); }
    @Override public int hitungBatasPinjam() { return 0; }
    @Override public boolean pinjamBuku() { return false; }
}
