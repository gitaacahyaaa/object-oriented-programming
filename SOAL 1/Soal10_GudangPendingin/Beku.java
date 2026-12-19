public class Beku extends Barang {
    public Beku(String kode, String produk, double berat, int masuk, int exp) { super(kode, produk, berat, masuk, exp); }
    @Override public double tarifPerKg() { return 2000; }
}
