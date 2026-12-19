public class TagihanKegiatan extends Tagihan {
    private String jenis;
    public TagihanKegiatan(String kode, String nama, int bulan, String jenis) {
        super(kode, nama, bulan);
        this.jenis = jenis;
        setJumlahTagihan(hitungTotalTagihan());
    }
    @Override public double hitungTotalTagihan() {
        if (jenis.equalsIgnoreCase("studytour")) return 500000;
        if (jenis.equalsIgnoreCase("pentas")) return 150000;
        return 100000;
    }
}
