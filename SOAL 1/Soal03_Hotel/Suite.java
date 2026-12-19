import java.util.*;

public class Suite extends Kamar implements LayananTambahan {
    private final ArrayList<String> layanan = new ArrayList<>();
    private double total;
    public Suite(String nomor, double tarif) { super(nomor, tarif); }
    @Override public double hitungBiaya(int hariMasuk, int malam) {
        return diskon(biayaTarif(hariMasuk, malam) + 100000.0 * malam, malam);
    }
    @Override public void tambahLayanan(String nama, double biaya) {
        layanan.add(nama);
        total += biaya;
    }
    @Override public double totalLayanan() { return total; }
    @Override public boolean checkOut() {
        if (!super.checkOut()) return false;
        layanan.clear();
        total = 0;
        return true;
    }
}
