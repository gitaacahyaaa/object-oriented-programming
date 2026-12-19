public class Siswa {
    private String nis, nama, alamat;
    public Siswa(String nis, String nama, String alamat) { this.nis = nis; this.nama = nama; this.alamat = alamat; }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String a) { alamat = a; }
    public void tampilkanInfo() { System.out.println(nis + " | " + nama + " | " + alamat); }
}
