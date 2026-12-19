import java.util.*;

public class InventarisSekolah {
    private static final int LAMA = 3;
    private final ArrayList<Peralatan> alat = new ArrayList<>();
    private final ArrayList<Peminjam> peminjam = new ArrayList<>();
    private final ArrayList<Pinjaman> riwayat = new ArrayList<>();
    public void tambah(Peralatan a) { alat.add(a); }
    public void tambah(Peminjam p) { peminjam.add(p); }
    public Peralatan cariAlat(String kode) {
        for (Peralatan a : alat) if (a.getKodeBarang().equalsIgnoreCase(kode)) return a;
        return null;
    }
    public Peminjam cariPeminjam(String id) {
        for (Peminjam p : peminjam) if (p.getIdPeminjam().equalsIgnoreCase(id)) return p;
        return null;
    }
    public void pinjam(Peminjam p, Peralatan a, int hari) {
        int aktif = 0;
        for (Pinjaman x : riwayat) if (x.aktif() && x.getPeminjam() == p) aktif++;
        if (aktif >= p.batas()) System.out.println("Ditolak: batas " + p.batas() + " barang.");
        else if (!a.layak()) System.out.println("Ditolak: barang tidak layak.");
        else if (!a.pinjamUnit()) System.out.println("Ditolak: stok kosong.");
        else {
            riwayat.add(new Pinjaman(p, a, hari));
            System.out.println("Berhasil, batas kembali hari " + (hari + LAMA));
        }
    }
    public void kembalikan(Peminjam p, Peralatan a, int hari) {
        for (Pinjaman x : riwayat) {
            if (!x.aktif() || x.getPeminjam() != p || x.getBarang() != a) continue;
            if (hari < x.getHariPinjam()) { System.out.println("Ditolak: hari tidak valid."); return; }
            boolean rusak = Input.ya("Barang rusak");
            double denda = a.hitungBiayaDenda(Math.max(0, hari - x.getHariPinjam() - LAMA), rusak);
            a.kembalikanUnit(rusak);
            x.selesai(hari, denda);
            System.out.println("Dikembalikan, denda " + Input.rp(denda));
            return;
        }
        System.out.println("Ditolak: tidak ada pinjaman.");
    }
    public void laporan() {
        System.out.println("Riwayat:");
        for (Pinjaman x : riwayat) System.out.println(x.info());
        System.out.println("Stok terkini:");
        alat.forEach(Peralatan::tampilkanData);
    }
}
