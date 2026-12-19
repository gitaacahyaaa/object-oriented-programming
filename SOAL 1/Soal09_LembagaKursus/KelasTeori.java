public class KelasTeori extends Kelas {
    public KelasTeori(String kode, double biaya, int kapasitas, Kelas prasyarat) {
        super(kode, biaya, kapasitas, prasyarat);
    }
    @Override public double hitungBiaya(int aktif) { return biayaDiskon(aktif); }
}
