public abstract class Paket {
    private String resi;
    private double berat;
    private int p, l, t, zona;
    private String status = "belum dimuat";
    public Paket(String resi, double berat, int p, int l, int t, int zona) {
        this.resi = resi; this.berat = berat; this.p = p; this.l = l; this.t = t; this.zona = zona;
    }
    public String getResi() { return resi; }
    public double getBerat() { return berat; }
    public String getStatus() { return status; }
    public void setStatus(String s) { status = s; }
    public double beratTagih() { return Math.ceil(Math.max(berat, (double) p * l * t / 6000)); }
    protected double pengali() { return zona == 1 ? 1.0 : zona == 2 ? 1.5 : 2.0; }
    public abstract double hitungOngkir();
}
