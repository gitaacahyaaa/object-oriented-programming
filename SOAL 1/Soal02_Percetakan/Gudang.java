public class Gudang {
    private int stokKertas;
    private double stokBahan;
    public Gudang(int kertas, double bahan) { stokKertas = kertas; stokBahan = bahan; }
    public boolean pakaiKertas(int n) {
        if (n <= 0 || n > stokKertas) return false;
        stokKertas -= n;
        return true;
    }
    public boolean pakaiBahan(double m2) {
        if (m2 <= 0 || m2 > stokBahan + 1e-9) return false;
        stokBahan -= m2;
        return true;
    }
    public int getStokKertas() { return stokKertas; }
    public double getStokBahan() { return stokBahan; }
}
