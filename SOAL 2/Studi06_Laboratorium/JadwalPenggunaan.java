public abstract class JadwalPenggunaan implements DapatDijadwalkan {
    private String tanggal;
    private int jamMulai, durasi;
    private Laboratorium lab;
    private Guru guru;
    public JadwalPenggunaan(String tanggal, int jamMulai, int durasi, Laboratorium lab, Guru guru) {
        this.tanggal = tanggal; this.jamMulai = jamMulai; this.durasi = durasi; this.lab = lab; this.guru = guru;
    }
    public String getTanggal() { return tanggal; }
    public int getJamMulai() { return jamMulai; }
    public int getDurasi() { return durasi; }
    public Laboratorium getLab() { return lab; }
    public abstract double hitungBiayaOperasional();
    @Override public boolean bentrok(JadwalPenggunaan b) {
        return lab == b.lab && tanggal.equals(b.tanggal)
                && jamMulai < b.jamMulai + b.durasi && b.jamMulai < jamMulai + durasi;
    }
    public String info() {
        return tanggal + " " + jamMulai + ".00-" + (jamMulai + durasi) + ".00 | " + lab.getNamaLab() + " | "
                + guru.getNama() + " | " + getClass().getSimpleName() + " | " + Input.rp(hitungBiayaOperasional());
    }
}
