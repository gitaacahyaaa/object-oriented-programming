public class Segar extends Barang {
    public Segar(String kode, String produk, double berat, int masuk, int exp) { super(kode, produk, berat, masuk, exp); }
    @Override public double tarifPerKg() { return 1000; }
}
