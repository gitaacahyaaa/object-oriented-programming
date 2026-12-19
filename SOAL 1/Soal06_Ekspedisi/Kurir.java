public class Kurir {
    private String nama;
    private double kapasitas, muatan;
    public Kurir(String nama, double kapasitas) { this.nama = nama; this.kapasitas = kapasitas; }
    public String getNama() { return nama; }
    public double getMuatan() { return muatan; }
    public boolean muat(Paket x) {
        if (muatan + x.getBerat() > kapasitas + 1e-9) return false;
        muatan += x.getBerat();
        return true;
    }
}
