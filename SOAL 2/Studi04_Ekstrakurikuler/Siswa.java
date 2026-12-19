public class Siswa {
    private String nis, nama, kelas;
    public Siswa(String nis, String nama, String kelas) { this.nis = nis; this.nama = nama; this.kelas = kelas; }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public void tampilkanInfo() { System.out.println(nis + " | " + nama + " | " + kelas); }
}
