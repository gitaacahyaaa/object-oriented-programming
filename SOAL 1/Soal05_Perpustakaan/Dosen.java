public class Dosen extends Anggota {
    public Dosen(String id, String nama) { super(id, nama); }
    @Override public int maksPinjam() { return 5; }
    @Override public int tambahanHari() { return 7; }
}
