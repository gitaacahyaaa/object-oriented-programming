public class Promo extends Tiket {
    public Promo(Pembeli p, Kursi k) { super(p, k); }
    @Override public double hargaDasar() { return 150000; }
}
