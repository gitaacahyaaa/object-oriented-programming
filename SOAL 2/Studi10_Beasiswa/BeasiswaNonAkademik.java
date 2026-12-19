public class BeasiswaNonAkademik extends CalonPenerima {
    private int tingkat; // 1 sekolah, 2 kota, 3 provinsi, 4 nasional
    public BeasiswaNonAkademik(String nis, String n, String k, double p, int tingkat) {
        super(nis, n, k, p);
        this.tingkat = tingkat;
    }
    @Override public double hitungSkorSeleksi() {
        return tingkat == 4 ? 100 : tingkat == 3 ? 80 : tingkat == 2 ? 70 : 50;
    }
    @Override public double minimalSkor() { return 70; }
}
