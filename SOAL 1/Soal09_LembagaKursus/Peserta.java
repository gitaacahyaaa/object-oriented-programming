import java.util.*;

public class Peserta {
    private String nama;
    private double saldo;
    private int nilai, hadir, praktikum;
    private final ArrayList<Pendaftaran> riwayat = new ArrayList<>();
    public Peserta(String nama, double saldo) { this.nama = nama; this.saldo = saldo; }
    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
    public int getNilai() { return nilai; }
    public int getHadir() { return hadir; }
    public int getPraktikum() { return praktikum; }
    public void setHasil(int nilai, int persenHadir, int praktikum) {
        this.nilai = nilai; this.hadir = persenHadir; this.praktikum = praktikum;
    }
    public void isiSaldo(double n) { if (n > 0) saldo += n; }
    public int jumlahAktif() {
        int n = 0;
        for (Pendaftaran d : riwayat) if (!d.isSelesai()) n++;
        return n;
    }
    public Pendaftaran aktif(Kelas k) {
        for (Pendaftaran d : riwayat) if (d.getKelas() == k && !d.isSelesai()) return d;
        return null;
    }
    public boolean sudahLulus(Kelas k) {
        for (Pendaftaran d : riwayat) if (d.getKelas() == k && d.isLulus()) return true;
        return false;
    }
    public boolean daftar(Kelas k) {
        double biaya = k.hitungBiaya(jumlahAktif());
        if (biaya > saldo) return false;
        saldo -= biaya;
        riwayat.add(new Pendaftaran(k, biaya));
        return true;
    }
    public boolean batal(Kelas k) {
        Pendaftaran d = aktif(k);
        if (d == null) return false;
        saldo += d.getDibayar();
        riwayat.remove(d);
        return true;
    }
}
