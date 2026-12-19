public class Kilat extends Paket implements Diasuransikan {
    private double nilaiBarang;
    public Kilat(String resi, double berat, int p, int l, int t, int zona, double nilaiBarang) {
        super(resi, berat, p, l, t, zona);
        this.nilaiBarang = nilaiBarang;
    }
    @Override public double hitungOngkir() { return beratTagih() * 15000 * pengali() + 10000; }
    @Override public double premi() { return nilaiBarang * 0.005; }
}
