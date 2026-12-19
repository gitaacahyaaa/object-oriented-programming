public class TagihanSPP extends Tagihan {
    public TagihanSPP(String kode, String nama, int bulan) {
        super(kode, nama, bulan);
        setJumlahTagihan(hitungTotalTagihan());
    }
    @Override public double hitungTotalTagihan() { return 300000; }
}
