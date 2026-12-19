public class Transaksi {
    private Anggota anggota;
    private Buku buku;
    private int hariPinjam, hariKembali;
    private double denda;
    public Transaksi(Anggota a, Buku b, int hari) { anggota = a; buku = b; hariPinjam = hari; }
    public Anggota getAnggota() { return anggota; }
    public Buku getBuku() { return buku; }
    public int getHariPinjam() { return hariPinjam; }
    public boolean aktif() { return hariKembali == 0; }
    public void selesai(int hari, double denda) { hariKembali = hari; this.denda = denda; }
    public String info() {
        return anggota.getNama() + " | " + buku.getJudul() + " | hari " + hariPinjam
                + (aktif() ? " | belum kembali" : " - " + hariKembali + " | denda " + Input.rp(denda));
    }
}
