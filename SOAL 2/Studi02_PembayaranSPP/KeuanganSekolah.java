import java.util.*;

public class KeuanganSekolah {
    private final ArrayList<Tagihan> tagihan = new ArrayList<>();
    private final ArrayList<String> riwayat = new ArrayList<>();
    private double pemasukan;
    private int nomor = 1;
    public void tambah(Tagihan t) { tagihan.add(t); }
    public void daftar() { for (Tagihan t : tagihan) t.tampilkanTagihan(); }
    public void bayar(ArrayList<Tagihan> dipilih, int bulan, int tanggal, boolean seluruh) {
        if (dipilih.isEmpty()) { System.out.println("Ditolak: tidak ada tagihan belum lunas."); return; }
        double pokok = 0, denda = 0;
        for (Tagihan t : dipilih) {
            if (t.getBulan() > bulan) { System.out.println("Catatan: termasuk tagihan bulan depan."); }
            pokok += t.getJumlahTagihan();
            denda += t.denda(bulan);
        }
        // Diskon 5% hanya jika melunasi SELURUH tagihan sebelum tanggal 10
        double diskon = seluruh && tanggal < 10 ? pokok * 0.05 : 0;
        double total = pokok + denda - diskon;
        System.out.println("Pokok " + Input.rp(pokok) + ", denda " + Input.rp(denda) + ", diskon " + Input.rp(diskon));
        System.out.println("Harus dibayar " + Input.rp(total));
        Pembayaran p = new Pembayaran("TRX" + nomor, tanggal, Input.positif("Jumlah uang"));
        if (p.getJumlahBayar() < total) {
            System.out.println("Ditolak: uang kurang " + Input.rp(p.sisaTagihan(total)));
            return;
        }
        for (Tagihan t : dipilih) t.prosesPembayaran(p, total);
        nomor++;
        pemasukan += total;
        riwayat.add(p.getNomorTransaksi() + " | " + dipilih.get(0).getNamaSiswa() + " | tgl "
                + tanggal + "/" + bulan + " | " + Input.rp(total));
        System.out.println("Berhasil, kembalian " + Input.rp(p.kembalian(total)));
    }
    public ArrayList<Tagihan> belumLunas(String nama) {
        ArrayList<Tagihan> hasil = new ArrayList<>();
        for (Tagihan t : tagihan) if (!t.isLunas() && t.getNamaSiswa().equalsIgnoreCase(nama)) hasil.add(t);
        return hasil;
    }
    public void laporan() {
        System.out.println("Riwayat:");
        for (String r : riwayat) System.out.println(r);
        System.out.println("Total pemasukan " + Input.rp(pemasukan));
        LinkedHashSet<String> tunggak = new LinkedHashSet<>();
        for (Tagihan t : tagihan) if (!t.isLunas()) tunggak.add(t.getNamaSiswa());
        System.out.println("Menunggak: " + tunggak);
    }
}
