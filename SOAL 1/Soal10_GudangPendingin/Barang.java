public abstract class Barang implements Diperiksa {
    private String kode, produk;
    private double berat;
    private int hariMasuk, hariKadaluarsa;
    public Barang(String kode, String produk, double berat, int hariMasuk, int hariKadaluarsa) {
        this.kode = kode; this.produk = produk; this.berat = berat;
        this.hariMasuk = hariMasuk; this.hariKadaluarsa = hariKadaluarsa;
    }
    public String getKode() { return kode; }
    public String getProduk() { return produk; }
    public double getBerat() { return berat; }
    public int getHariKadaluarsa() { return hariKadaluarsa; }
    public void ambil(double kg) { if (kg > 0 && kg <= berat) berat -= kg; }
    public abstract double tarifPerKg();
    public double hitungSewa(double kg, int hariIni) {
        int lama = hariIni - hariMasuk;
        double sewa = kg * tarifPerKg() * lama;
        return lama >= 7 ? sewa * 0.9 : sewa;
    }
    @Override public boolean kadaluarsa(int hariIni) { return hariIni > hariKadaluarsa; }
}
