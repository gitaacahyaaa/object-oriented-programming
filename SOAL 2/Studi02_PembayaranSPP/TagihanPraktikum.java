public class TagihanPraktikum extends Tagihan {
    private int jumlahPraktikum;
    public TagihanPraktikum(String kode, String nama, int bulan, int jumlah) {
        super(kode, nama, bulan);
        jumlahPraktikum = jumlah;
        setJumlahTagihan(hitungTotalTagihan());
    }
    @Override public double hitungTotalTagihan() { return jumlahPraktikum * 50000.0; }
}
