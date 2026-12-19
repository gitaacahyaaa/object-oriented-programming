public class Reguler extends Paket {
    public Reguler(String resi, double berat, int p, int l, int t, int zona) { super(resi, berat, p, l, t, zona); }
    @Override public double hitungOngkir() { return beratTagih() * 9000 * pengali(); }
}
