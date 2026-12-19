public class Mobil extends Kendaraan implements Asuransi {
    private int jumlahKursi;
    public Mobil(String plat, double tarif, int jumlahKursi) {
        super(plat, tarif);
        this.jumlahKursi = jumlahKursi;
    }
    @Override protected double tambahanPerHari() { return jumlahKursi > 5 ? 50000 : 0; }
    @Override public double hitungPremi(int hari) { return 30000.0 * hari; }
}
