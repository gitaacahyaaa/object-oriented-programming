public abstract class Produk {
    private String kodeProduk, namaProduk;
    private double harga;
    private int stok, terjual;
    public Produk(String kode, String nama, double harga, int stok) {
        kodeProduk = kode; namaProduk = nama; this.harga = harga; this.stok = stok;
    }
    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }
    public int getTerjual() { return terjual; }
    public void setHarga(double h) { if (h > 0) harga = h; }
    public boolean kurangiStok(int n) {
        if (n <= 0 || n > stok) return false;
        stok -= n;
        terjual += n;
        return true;
    }
    public boolean tambahStok(int n) {
        if (n <= 0) return false;
        stok += n;
        return true;
    }
    public abstract double hitungHargaJual();
    public void tampilkanProduk() {
        System.out.println(kodeProduk + " | " + namaProduk + " | " + Input.rp(hitungHargaJual()) + " | stok " + stok);
    }
}
