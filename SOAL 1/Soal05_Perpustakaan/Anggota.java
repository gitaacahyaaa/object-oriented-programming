public abstract class Anggota {
    private String id, nama;
    private int jumlahPinjam;
    private double denda;
    public Anggota(String id, String nama) { this.id = id; this.nama = nama; }
    public String getId() { return id; }
    public String getNama() { return nama; }
    public int getJumlahPinjam() { return jumlahPinjam; }
    public double getDenda() { return denda; }
    public abstract int maksPinjam();
    public int tambahanHari() { return 0; }

    /** Mengembalikan null jika berhasil, atau alasan penolakan. */
    public String pinjam(Koleksi k, int hari) {
        if (denda > 20000) return "denda di atas Rp20.000";
        if (jumlahPinjam >= maksPinjam()) return "batas pinjam";
        if (!k.bolehDipinjam(this)) return "koleksi dipinjam atau direservasi orang lain";
        k.tandaiPinjam(this, hari + k.lamaPinjam() + tambahanHari());
        k.setelahDipinjam(this);
        jumlahPinjam++;
        return null;
    }
    /** Mengembalikan besar denda baru, atau -1 jika ditolak. */
    public double kembalikan(Koleksi k, int hari) {
        if (k.getPeminjam() != this) return -1;
        double d = k.hitungDenda(hari - k.getJatuhTempo());
        denda += d;
        jumlahPinjam--;
        k.tandaiKembali();
        return d;
    }
    public boolean bayar(double n) {
        if (n <= 0 || n > denda) return false;
        denda -= n;
        return true;
    }
}
