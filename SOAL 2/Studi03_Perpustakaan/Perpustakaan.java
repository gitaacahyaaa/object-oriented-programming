import java.util.*;

public class Perpustakaan {
    private static final int MAKS = 3;
    private final ArrayList<Buku> buku = new ArrayList<>();
    private final ArrayList<Anggota> anggota = new ArrayList<>();
    private final ArrayList<Transaksi> riwayat = new ArrayList<>();
    public void tambahBuku(Buku b) { buku.add(b); }
    public void tambahAnggota(Anggota a) { anggota.add(a); }
    public Anggota cariAnggota(String id) {
        for (Anggota a : anggota) if (a.getIdAnggota().equalsIgnoreCase(id)) return a;
        return null;
    }
    public int jumlahBuku() { return buku.size(); }
    public Buku ambil(int nomor) { return buku.get(nomor - 1); }
    public void daftarBuku() {
        for (int i = 0; i < buku.size(); i++) { System.out.print((i + 1) + ". "); buku.get(i).tampilkanData(); }
    }
    private Transaksi aktif(Anggota a, Buku b) {
        for (Transaksi t : riwayat) if (t.aktif() && t.getAnggota() == a && t.getBuku() == b) return t;
        return null;
    }
    public void pinjam(Anggota a, Buku b, int hari) {
        if (!(b instanceof DapatDipinjam)) System.out.println("Ditolak: buku referensi hanya dibaca di perpustakaan.");
        else if (a.getJumlahPinjaman() >= MAKS) System.out.println("Ditolak: batas maksimal " + MAKS + " buku.");
        else if (aktif(a, b) != null) System.out.println("Ditolak: buku ini masih dipinjam.");
        else if (!b.pinjamBuku()) System.out.println("Ditolak: stok kosong.");
        else {
            a.tambahPinjaman();
            riwayat.add(new Transaksi(a, b, hari));
            System.out.println("Berhasil, kembalikan paling lambat hari " + (hari + b.hitungBatasPinjam()));
        }
    }
    public void kembalikan(Anggota a, Buku b, int hari) {
        Transaksi t = aktif(a, b);
        if (t == null) { System.out.println("Ditolak: tidak ada pinjaman."); return; }
        if (hari < t.getHariPinjam()) { System.out.println("Ditolak: hari tidak valid."); return; }
        int telat = Math.max(0, hari - t.getHariPinjam() - b.hitungBatasPinjam());
        double denda = telat * ((DapatDipinjam) b).dendaPerHari();
        t.selesai(hari, denda);
        b.kembalikanBuku();
        a.kurangiPinjaman();
        System.out.println("Dikembalikan, denda " + Input.rp(denda));
    }
    public void laporan() {
        for (Anggota a : anggota) a.tampilkanData();
        System.out.println("Riwayat:");
        for (Transaksi t : riwayat) System.out.println(t.info());
        int max = 0;
        for (Buku b : buku) max = Math.max(max, b.getKaliDipinjam());
        System.out.println("Paling sering dipinjam:");
        if (max == 0) System.out.println("Belum ada.");
        else for (Buku b : buku) if (b.getKaliDipinjam() == max) System.out.println(b.getJudul() + " (" + max + "x)");
    }
}
