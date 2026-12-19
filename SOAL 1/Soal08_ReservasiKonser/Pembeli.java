public class Pembeli {
    private String nama;
    private int jumlahTiket;
    public Pembeli(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public int getJumlahTiket() { return jumlahTiket; }
    public boolean tambah(int n) {
        if (n <= 0 || jumlahTiket + n > 4) return false;
        jumlahTiket += n;
        return true;
    }
    public void kurangi() { if (jumlahTiket > 0) jumlahTiket--; }
}
