public class Pembayaran {
    private String nomorTransaksi;
    private int tanggalBayar;
    private double jumlahBayar;
    public Pembayaran(String nomor, int tanggal, double jumlah) {
        nomorTransaksi = nomor; tanggalBayar = tanggal; jumlahBayar = jumlah;
    }
    public String getNomorTransaksi() { return nomorTransaksi; }
    public int getTanggalBayar() { return tanggalBayar; }
    public double getJumlahBayar() { return jumlahBayar; }
    public double sisaTagihan(double total) { return Math.max(0, total - jumlahBayar); }
    public double kembalian(double total) { return Math.max(0, jumlahBayar - total); }
}
