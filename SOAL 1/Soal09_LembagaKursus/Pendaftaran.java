public class Pendaftaran {
    private Kelas kelas;
    private double dibayar;
    private boolean selesai, lulus;
    public Pendaftaran(Kelas kelas, double dibayar) { this.kelas = kelas; this.dibayar = dibayar; }
    public Kelas getKelas() { return kelas; }
    public double getDibayar() { return dibayar; }
    public boolean isSelesai() { return selesai; }
    public boolean isLulus() { return lulus; }
    public void selesaikan(boolean hasil) { selesai = true; lulus = hasil; }
}
