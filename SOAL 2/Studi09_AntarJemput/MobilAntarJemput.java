public class MobilAntarJemput extends Kendaraan {
    private double konsumsiBBM, jarakTempuh; // km per liter, km
    public MobilAntarJemput(String n, int k, String r, double b, double konsumsi, double jarak) {
        super(n, k, r, b);
        konsumsiBBM = konsumsi; jarakTempuh = jarak;
    }
    @Override public double hitungBiayaOperasional() { return jarakTempuh / konsumsiBBM * 10000; }
}
