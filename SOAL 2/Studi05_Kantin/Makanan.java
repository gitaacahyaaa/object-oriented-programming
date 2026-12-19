public class Makanan extends Produk {
    private double biayaKemasan;
    private String jenisMakanan;
    public Makanan(String k, String n, double h, int s, double kemasan, String jenis) {
        super(k, n, h, s);
        biayaKemasan = kemasan; jenisMakanan = jenis;
    }
    public String getJenisMakanan() { return jenisMakanan; }
    @Override public double hitungHargaJual() { return getHarga() + biayaKemasan; }
}
