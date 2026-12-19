public abstract class Koleksi {
    private String kode, judul;
    private boolean dipinjam;
    private Anggota peminjam;
    private int jatuhTempo;
    public Koleksi(String kode, String judul) { this.kode = kode; this.judul = judul; }
    public String getKode() { return kode; }
    public String getJudul() { return judul; }
    public boolean isDipinjam() { return dipinjam; }
    public Anggota getPeminjam() { return peminjam; }
    public int getJatuhTempo() { return jatuhTempo; }
    public void tandaiPinjam(Anggota a, int tempo) { dipinjam = true; peminjam = a; jatuhTempo = tempo; }
    public void tandaiKembali() { dipinjam = false; peminjam = null; }
    public boolean bolehDipinjam(Anggota a) { return !dipinjam; }
    public void setelahDipinjam(Anggota a) { }
    public abstract int lamaPinjam();
    public abstract double hitungDenda(int hariTelat);
}
