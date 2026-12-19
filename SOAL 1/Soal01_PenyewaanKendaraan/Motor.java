public class Motor extends Kendaraan {
    private int cc;
    public Motor(String plat, double tarif, int cc) {
        super(plat, tarif);
        this.cc = cc;
    }
    @Override protected double tambahanPerHari() { return cc > 150 ? 20000 : 0; }
}
