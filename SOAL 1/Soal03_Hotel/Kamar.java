public abstract class Kamar {
    private String nomor;
    private double tarif;
    private boolean terisi;
    private Tamu tamu;
    private int hariMasuk, malam;

    public Kamar(String nomor, double tarif) { this.nomor = nomor; this.tarif = tarif; }
    public boolean checkIn() {
        if (terisi) return false;
        terisi = true;
        return true;
    }
    public boolean checkOut() {
        if (!terisi) return false;
        terisi = false;
        tamu = null;
        return true;
    }
    public boolean pesan(Tamu t) {
        if (!checkIn()) return false;
        tamu = t;
        return true;
    }
    public void setJadwal(int hariMasuk, int malam) { this.hariMasuk = hariMasuk; this.malam = malam; }
    public int getHariMasuk() { return hariMasuk; }
    public int getMalam() { return malam; }
    public String getNomor() { return nomor; }
    public boolean isTerisi() { return terisi; }
    public Tamu getTamu() { return tamu; }

    /** Tarif kamar saja, dengan kenaikan 20% untuk malam Jumat (5) dan Sabtu (6). */
    protected double biayaTarif(int hariMasuk, int malam) {
        double total = 0;
        for (int i = 0; i < malam; i++) {
            int hari = (hariMasuk - 1 + i) % 7 + 1;
            total += (hari == 5 || hari == 6) ? tarif * 1.2 : tarif;
        }
        return total;
    }
    protected double diskon(double total, int malam) { return malam >= 5 ? total * 0.9 : total; }
    public abstract double hitungBiaya(int hariMasuk, int malam);
}
