public abstract class Peralatan implements DapatDipinjam {
    private String kodeBarang, namaBarang, kondisi;
    private int stok, rusak;
    public Peralatan(String kode, String nama, int stok, String kondisi) {
        kodeBarang = kode; namaBarang = nama; this.stok = stok; this.kondisi = kondisi;
    }
    public String getKodeBarang() { return kodeBarang; }
    public String getNamaBarang() { return namaBarang; }
    public String getKondisi() { return kondisi; }
    public int getStok() { return stok; }
    public void setKondisi(String k) { kondisi = k; }
    public boolean layak() { return kondisi.equalsIgnoreCase("Baik"); }
    public boolean kurangiStok() {
        if (stok <= 0) return false;
        stok--;
        return true;
    }
    public void tambahStok() { stok++; }
    @Override public boolean pinjamUnit() { return layak() && kurangiStok(); }
    /** Unit rusak tidak kembali ke stok siap pinjam. */
    @Override public void kembalikanUnit(boolean unitRusak) {
        if (unitRusak) rusak++;
        else tambahStok();
    }
    public abstract double hitungBiayaDenda(int hariTelat, boolean unitRusak);
    public void tampilkanData() {
        System.out.println(kodeBarang + " | " + namaBarang + " | stok " + stok + " | rusak " + rusak + " | " + kondisi);
    }
}
