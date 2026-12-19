public abstract class CalonPenerima implements DapatDiseleksi {
    private String nis, nama, kelas, prestasi = "-";
    private double penghasilanOrangTua, nilaiAkademik;
    public CalonPenerima(String nis, String nama, String kelas, double penghasilan) {
        this.nis = nis; this.nama = nama; this.kelas = kelas; penghasilanOrangTua = penghasilan;
    }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public String getPrestasi() { return prestasi; }
    public double getNilaiAkademik() { return nilaiAkademik; }
    public double getPenghasilanOrangTua() { return penghasilanOrangTua; }
    public void setPenghasilanOrangTua(double p) { if (p >= 0) penghasilanOrangTua = p; }
    public void inputNilai(double nilai, String prestasi) { nilaiAkademik = nilai; this.prestasi = prestasi; }
    public abstract double hitungSkorSeleksi();
    public void tampilkanData() {
        System.out.printf("%s | %s | %s | %s | skor %.2f%n", nis, nama, kelas,
                getClass().getSimpleName(), hitungSkorSeleksi());
    }
}
