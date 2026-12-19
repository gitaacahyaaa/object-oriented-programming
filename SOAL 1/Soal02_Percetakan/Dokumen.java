public class Dokumen extends Pesanan implements Ekspres {
    private int halaman;
    private boolean berwarna, bolakBalik, ekspres;
    public Dokumen(String kode, String pelanggan, int salinan, int halaman,
                   boolean berwarna, boolean bolakBalik, boolean ekspres) {
        super(kode, pelanggan, salinan);
        this.halaman = halaman; this.berwarna = berwarna;
        this.bolakBalik = bolakBalik; this.ekspres = ekspres;
    }
    @Override public double hitungBiaya() {
        double biaya = (double) halaman * getJumlah() * (berwarna ? 1500 : 500);
        if (getJumlah() >= 100) return biaya * 0.90;
        if (getJumlah() >= 50) return biaya * 0.95;
        return biaya;
    }
    @Override public boolean prosesStok(Gudang g) {
        int lembar = bolakBalik ? (halaman + 1) / 2 : halaman;
        return g.pakaiKertas(lembar * getJumlah());
    }
    @Override public boolean isEkspres() { return ekspres; }
    @Override public double biayaEkspres() { return ekspres ? hitungBiaya() * 0.25 : 0; }
    @Override public double totalTagihan() { return hitungBiaya() + biayaEkspres(); }
}
