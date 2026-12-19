public abstract class Tiket {
    private Pembeli pembeli;
    private Kursi kursi;
    private double dibayar;
    public Tiket(Pembeli pembeli, Kursi kursi) { this.pembeli = pembeli; this.kursi = kursi; }
    public Pembeli getPembeli() { return pembeli; }
    public Kursi getKursi() { return kursi; }
    public double getDibayar() { return dibayar; }
    public void bayar(boolean earlyBird) { dibayar = earlyBird ? hargaDasar() * 0.8 : hargaDasar(); }
    public abstract double hargaDasar();
}
