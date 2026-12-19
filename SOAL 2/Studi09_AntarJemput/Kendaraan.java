import java.util.*;

public abstract class Kendaraan implements DapatMengangkut {
    private String nomorKendaraan, rute;
    private int kapasitas, jumlahPenumpang;
    private double biayaBulanan;
    private final ArrayList<Siswa> penumpang = new ArrayList<>();
    public Kendaraan(String nomor, int kapasitas, String rute, double biayaBulanan) {
        nomorKendaraan = nomor; this.kapasitas = kapasitas; this.rute = rute; this.biayaBulanan = biayaBulanan;
    }
    public String getNomorKendaraan() { return nomorKendaraan; }
    public int getJumlahPenumpang() { return jumlahPenumpang; }
    public double getBiayaBulanan() { return biayaBulanan; }
    public void setBiayaBulanan(double b) { if (b > 0) biayaBulanan = b; }
    public boolean berisi(Siswa s) { return penumpang.contains(s); }
    public boolean penuh() { return jumlahPenumpang >= kapasitas; }
    @Override public boolean tambahPenumpang(Siswa s) {
        if (penuh() || berisi(s)) return false;
        penumpang.add(s);
        jumlahPenumpang++;
        return true;
    }
    @Override public boolean hapusPenumpang(Siswa s) {
        if (!penumpang.remove(s)) return false;
        jumlahPenumpang--;
        return true;
    }
    public abstract double hitungBiayaOperasional();
    public void tampilkanInfo() {
        System.out.println(nomorKendaraan + " | " + rute + " | " + jumlahPenumpang + "/" + kapasitas
                + " | bulanan " + Input.rp(biayaBulanan) + " | operasional " + Input.rp(hitungBiayaOperasional()));
    }
    public void laporan() {
        tampilkanInfo();
        System.out.println("  Keterisian " + (jumlahPenumpang * 100 / kapasitas) + "%");
        for (Siswa s : penumpang) System.out.println("  - " + s.getNama() + " (" + s.getAlamat() + ")");
    }
}
