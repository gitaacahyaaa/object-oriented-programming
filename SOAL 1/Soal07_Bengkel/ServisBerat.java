public class ServisBerat extends Servis implements Bergaransi {
    private int jam;
    private boolean gratis;
    public ServisBerat(String plat, int hari, int jam) { super(plat, hari); this.jam = jam; }
    @Override public double biayaJasa() { return gratis ? 0 : 300000 + 25000.0 * jam; }
    @Override public int jamKerja() { return jam; }
    @Override public boolean menjamin(Servis s) {
        int selisih = s.getHari() - getHari();
        return s.getPlat().equalsIgnoreCase(getPlat()) && selisih >= 0 && selisih <= 7;
    }
    @Override public void klaimGaransi() { gratis = true; }
}
