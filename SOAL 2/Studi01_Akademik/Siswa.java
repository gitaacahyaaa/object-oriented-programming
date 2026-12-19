public abstract class Siswa {
    private String nis, nama, kelas;
    private double tugas, uts, uas, nilai;
    public Siswa(String nis, String nama, String kelas, double tugas, double uts, double uas) {
        this.nis = nis; this.nama = nama; this.kelas = kelas;
        setNilaiUjian(tugas, uts, uas);
    }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public double getNilai() { return nilai; }
    public void setNama(String nama) { this.nama = nama; }
    public void setKelas(String kelas) { this.kelas = kelas; }
    public void setNilaiUjian(double tugas, double uts, double uas) {
        this.tugas = tugas; this.uts = uts; this.uas = uas;
        nilai = hitungNilaiAkhir();
    }
    public double hitungNilaiAkhir() { return tugas * 0.3 + uts * 0.3 + uas * 0.4; }
    public abstract double hitungPrestasi();
    public void tampilkanData() { System.out.print(nis + " | " + nama + " | " + kelas); }
}
