public class Pinjaman {
    private Peminjam peminjam;
    private Peralatan barang;
    private int hariPinjam, hariKembali;
    private double denda;
    public Pinjaman(Peminjam p, Peralatan b, int hari) { peminjam = p; barang = b; hariPinjam = hari; }
    public Peminjam getPeminjam() { return peminjam; }
    public Peralatan getBarang() { return barang; }
    public int getHariPinjam() { return hariPinjam; }
    public boolean aktif() { return hariKembali == 0; }
    public void selesai(int hari, double d) { hariKembali = hari; denda = d; }
    public String info() {
        return peminjam.getNama() + " | " + barang.getNamaBarang() + " | hari " + hariPinjam
                + (aktif() ? " | dipinjam" : " - " + hariKembali + " | denda " + Input.rp(denda));
    }
}
