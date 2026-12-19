public abstract class Pasien {
    private String noRM, nama;
    private int usia, kegawatan;
    private Penjamin penjamin;
    public Pasien(String noRM, String nama, int usia, int kegawatan, Penjamin penjamin) {
        if (usia < 0 || kegawatan < 1 || kegawatan > 5)
            throw new IllegalArgumentException("Data pasien tidak valid");
        this.noRM = noRM; this.nama = nama; this.usia = usia;
        this.kegawatan = kegawatan; this.penjamin = penjamin;
    }
    public String getNoRM() { return noRM; }
    public String getNama() { return nama; }
    public int getUsia() { return usia; }
    public int getKegawatan() { return kegawatan; }

    protected abstract double biayaLayanan();
    public double hitungBiaya() { return usia >= 60 ? biayaLayanan() * 0.9 : biayaLayanan(); }
    public double tanggungan() { return penjamin == null ? 0 : penjamin.hitungTanggungan(hitungBiaya()); }
    public double dibayarPasien() { return hitungBiaya() - tanggungan() + 25000; }
}
