public class Mahasiswa extends Anggota {
    public Mahasiswa(String id, String nama) { super(id, nama); }
    @Override public int maksPinjam() { return 3; }
}
