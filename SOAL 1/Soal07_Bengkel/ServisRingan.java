public class ServisRingan extends Servis {
    public ServisRingan(String plat, int hari) { super(plat, hari); }
    @Override public double biayaJasa() { return 75000; }
    @Override public int jamKerja() { return 1; }
}
