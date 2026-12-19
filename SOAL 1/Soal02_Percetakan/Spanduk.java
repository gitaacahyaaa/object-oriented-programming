public class Spanduk extends Pesanan {
    private double panjang, lebar;
    public Spanduk(String kode, String pelanggan, int jumlah, double panjang, double lebar) {
        super(kode, pelanggan, jumlah);
        this.panjang = panjang; this.lebar = lebar;
    }
    private double luasTagih() { return Math.max(1, panjang * lebar) * getJumlah(); }
    @Override public double hitungBiaya() { return luasTagih() * 25000; }
    @Override public boolean prosesStok(Gudang g) { return g.pakaiBahan(luasTagih()); }
}
