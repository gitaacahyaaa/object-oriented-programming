public abstract class Buku {
    private String kodeBuku, judul, penulis;
    private int stok, kaliDipinjam;
    public Buku(String kode, String judul, String penulis, int stok) {
        kodeBuku = kode; this.judul = judul; this.penulis = penulis; this.stok = Math.max(0, stok);
    }
    public String getKodeBuku() { return kodeBuku; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getStok() { return stok; }
    public int getKaliDipinjam() { return kaliDipinjam; }
    public void setStok(int s) { if (s >= 0) stok = s; }
    public boolean pinjamBuku() {
        if (stok == 0) return false;
        stok--;
        kaliDipinjam++;
        return true;
    }
    public void kembalikanBuku() { stok++; }
    public abstract int hitungBatasPinjam();
    public void tampilkanData() { System.out.println(kodeBuku + " | " + judul + " | " + penulis + " | stok " + stok); }
}
