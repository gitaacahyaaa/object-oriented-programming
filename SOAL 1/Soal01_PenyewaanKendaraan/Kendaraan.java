public abstract class Kendaraan {
    private String plat;
    private double tarifHarian;
    private boolean tersedia = true;

    public Kendaraan(String plat, double tarifHarian) {
        this.plat = plat;
        setTarifHarian(tarifHarian);
    }
    public boolean sewa() {
        if (!tersedia) return false;
        tersedia = false;
        return true;
    }
    public void kembalikan() { tersedia = true; }
    public void setTarifHarian(double t) { if (t > 0) tarifHarian = t; }
    public String getPlat() { return plat; }
    public double getTarifHarian() { return tarifHarian; }
    public boolean isTersedia() { return tersedia; }

    protected abstract double tambahanPerHari();

    public double hitungBiaya(int hari) {
        double total = (tarifHarian + tambahanPerHari()) * hari;
        if (hari >= 7) return total * 0.85;
        if (hari >= 3) return total * 0.95;
        return total;
    }
}
