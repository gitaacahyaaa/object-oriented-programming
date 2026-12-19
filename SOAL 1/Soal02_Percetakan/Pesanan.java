public abstract class Pesanan {
    private String kode, pelanggan;
    private int jumlah;
    public Pesanan(String kode, String pelanggan, int jumlah) {
        this.kode = kode; this.pelanggan = pelanggan; this.jumlah = jumlah;
    }
    public String getKode() { return kode; }
    public String getPelanggan() { return pelanggan; }
    public int getJumlah() { return jumlah; }
    public boolean isEkspres() { return false; }
    public abstract double hitungBiaya();
    public abstract boolean prosesStok(Gudang g);
    public double totalTagihan() { return hitungBiaya(); }
}
