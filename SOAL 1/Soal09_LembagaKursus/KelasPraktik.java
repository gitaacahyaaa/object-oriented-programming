public class KelasPraktik extends Kelas {
    private double biayaLab;
    public KelasPraktik(String kode, double biaya, double biayaLab, int kapasitas, Kelas prasyarat) {
        super(kode, biaya, kapasitas, prasyarat);
        this.biayaLab = biayaLab;
    }
    @Override public double hitungBiaya(int aktif) { return biayaDiskon(aktif) + biayaLab; }
    @Override public boolean lulus(Peserta p) { return super.lulus(p) && p.getPraktikum() >= 70; }
}
