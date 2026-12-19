public class PeralatanPraktikum extends Peralatan {
    private double biayaPenggantian;
    public PeralatanPraktikum(String k, String n, int s, String kondisi, double biaya) {
        super(k, n, s, kondisi);
        biayaPenggantian = biaya;
    }
    @Override public double hitungBiayaDenda(int telat, boolean rusak) {
        return telat * 5000.0 + (rusak ? biayaPenggantian : 0);
    }
}
