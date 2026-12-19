public class Anggota {
    private String idAnggota, nama, kelas;
    private int jumlahPinjaman;
    public Anggota(String id, String nama, String kelas) { idAnggota = id; this.nama = nama; this.kelas = kelas; }
    public String getIdAnggota() { return idAnggota; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }
    public int getJumlahPinjaman() { return jumlahPinjaman; }
    public void setNama(String n) { nama = n; }
    public void setKelas(String k) { kelas = k; }
    public void tambahPinjaman() { jumlahPinjaman++; }
    public void kurangiPinjaman() { if (jumlahPinjaman > 0) jumlahPinjaman--; }
    public void tampilkanData() { System.out.println(idAnggota + " | " + nama + " | " + kelas + " | pinjam " + jumlahPinjaman); }
}
