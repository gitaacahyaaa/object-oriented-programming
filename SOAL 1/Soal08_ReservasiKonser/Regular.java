public class Regular extends Tiket implements Refundable {
    public Regular(Pembeli p, Kursi k) { super(p, k); }
    @Override public double hargaDasar() { return 200000; }
    @Override public double hitungRefund(int h) { return getDibayar() * (h >= 7 ? 0.8 : h >= 3 ? 0.5 : 0); }
}
