public class Minuman extends Produk {
    private String ukuran;
    private double biayaTambahan;
    public Minuman(String k, String n, double h, int s, String ukuran, double tambahan) {
        super(k, n, h, s);
        this.ukuran = ukuran; biayaTambahan = tambahan;
    }
    @Override public double hitungHargaJual() {
        return ukuran.equalsIgnoreCase("besar") ? getHarga() + biayaTambahan : getHarga();
    }
}
