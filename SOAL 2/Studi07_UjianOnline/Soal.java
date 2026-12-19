public abstract class Soal implements DapatDinilai {
    private String kodeSoal, pertanyaan;
    private double bobotNilai;
    public Soal(String kode, String pertanyaan, double bobot) {
        kodeSoal = kode; this.pertanyaan = pertanyaan; bobotNilai = bobot;
    }
    public String getKodeSoal() { return kodeSoal; }
    public String getPertanyaan() { return pertanyaan; }
    public double getBobotNilai() { return bobotNilai; }
    public void setBobotNilai(double b) { if (b > 0) bobotNilai = b; }
    public void tampilkan() { System.out.println(kodeSoal + " (bobot " + bobotNilai + "): " + pertanyaan); }
    public abstract void setJawabanPeserta(String j);
    @Override public abstract double hitungNilai();
}
