import java.util.*;

public class Buku extends Koleksi implements Reservable {
    private final ArrayList<Anggota> antrean = new ArrayList<>();
    public Buku(String kode, String judul) { super(kode, judul); }
    @Override public int lamaPinjam() { return 7; }
    @Override public double hitungDenda(int telat) {
        if (telat <= 0) return 0;
        return Math.min(telat, 7) * 1000 + Math.max(0, telat - 7) * 2000;
    }
    @Override public boolean reservasi(Anggota a) {
        if (!isDipinjam() || getPeminjam() == a || antrean.contains(a)) return false;
        antrean.add(a);
        return true;
    }
    public int posisi(Anggota a) { return antrean.indexOf(a) + 1; }
    @Override public boolean bolehDipinjam(Anggota a) {
        return super.bolehDipinjam(a) && (antrean.isEmpty() || antrean.get(0) == a);
    }
    @Override public void setelahDipinjam(Anggota a) { antrean.remove(a); }
}
