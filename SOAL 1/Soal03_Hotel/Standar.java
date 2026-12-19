public class Standar extends Kamar {
    private boolean extraBed;
    public Standar(String nomor, double tarif, boolean extraBed) {
        super(nomor, tarif);
        this.extraBed = extraBed;
    }
    @Override public double hitungBiaya(int hariMasuk, int malam) {
        double total = biayaTarif(hariMasuk, malam) + (extraBed ? 75000.0 * malam : 0);
        return diskon(total, malam);
    }
}
