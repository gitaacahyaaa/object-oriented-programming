public class PeralatanElektronik extends Peralatan {
    private double biayaPerawatan;
    public PeralatanElektronik(String k, String n, int s, String kondisi, double biaya) {
        super(k, n, s, kondisi);
        biayaPerawatan = biaya;
    }
    @Override public double hitungBiayaDenda(int telat, boolean rusak) {
        return telat * 10000.0 + (rusak ? biayaPerawatan : 0);
    }
}
