public class BusSekolah extends Kendaraan {
    private double konsumsiBBM, jarakTempuh;
    public BusSekolah(String n, int k, String r, double b, double konsumsi, double jarak) {
        super(n, k, r, b);
        konsumsiBBM = konsumsi; jarakTempuh = jarak;
    }
    @Override public double hitungBiayaOperasional() { return jarakTempuh / konsumsiBBM * 6800; }
}
