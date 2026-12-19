public class SoalPilihanGanda extends Soal {
    private String jawabanBenar, jawabanPeserta = "";
    public SoalPilihanGanda(String k, String p, double b, String benar) { super(k, p, b); jawabanBenar = benar; }
    @Override public void setJawabanPeserta(String j) { jawabanPeserta = j.trim(); }
    @Override public double hitungNilai() { return jawabanPeserta.equalsIgnoreCase(jawabanBenar) ? getBobotNilai() : 0; }
}
