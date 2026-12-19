public class Peminjam {
    private String idPeminjam, nama, jenisPeminjam;
    public Peminjam(String id, String nama, String jenis) { idPeminjam = id; this.nama = nama; jenisPeminjam = jenis; }
    public String getIdPeminjam() { return idPeminjam; }
    public String getNama() { return nama; }
    public String getJenisPeminjam() { return jenisPeminjam; }
    public void setNama(String n) { nama = n; }
    public int batas() { return jenisPeminjam.equalsIgnoreCase("Guru") ? 5 : 2; }
}
