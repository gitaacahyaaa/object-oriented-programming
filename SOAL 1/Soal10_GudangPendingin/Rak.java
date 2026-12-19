public class Rak {
    private String kode;
    private double kapasitas, terisi;
    public Rak(String kode, double kapasitas) { this.kode = kode; this.kapasitas = kapasitas; }
    public String getKode() { return kode; }
    public double getKapasitas() { return kapasitas; }
    public double getTerisi() { return terisi; }
    public boolean tambah(double kg) {
        if (kg <= 0 || terisi + kg > kapasitas + 1e-9) return false;
        terisi += kg;
        return true;
    }
    public void kurangi(double kg) { terisi = Math.max(0, terisi - kg); }
}
