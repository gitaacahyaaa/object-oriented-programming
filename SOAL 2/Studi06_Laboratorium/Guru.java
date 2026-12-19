public class Guru {
    private String nip, nama, mataPelajaran;
    public Guru(String nip, String nama, String mapel) { this.nip = nip; this.nama = nama; mataPelajaran = mapel; }
    public String getNip() { return nip; }
    public String getNama() { return nama; }
    public String getMataPelajaran() { return mataPelajaran; }
    public void tampilkanInformasi() { System.out.println(nip + " | " + nama + " | " + mataPelajaran); }
}
