public abstract class Tagihan implements DapatDibayar {
    private String kodeTagihan, namaSiswa;
    private int bulan;
    private double jumlahTagihan;
    private boolean lunas;
    public Tagihan(String kode, String nama, int bulan) { kodeTagihan = kode; namaSiswa = nama; this.bulan = bulan; }
    public String getKodeTagihan() { return kodeTagihan; }
    public String getNamaSiswa() { return namaSiswa; }
    public int getBulan() { return bulan; }
    public double getJumlahTagihan() { return jumlahTagihan; }
    public void setJumlahTagihan(double j) { if (j > 0) jumlahTagihan = j; }
    public void setNamaSiswa(String n) { namaSiswa = n; }
    public boolean isLunas() { return lunas; }
    public abstract double hitungTotalTagihan();
    /** Denda Rp10.000 untuk setiap bulan menunggak. */
    public double denda(int bulanSekarang) { return Math.max(0, bulanSekarang - bulan) * 10000; }
    @Override public boolean prosesPembayaran(Pembayaran p, double harus) {
        if (lunas || p.getJumlahBayar() < harus) return false;
        lunas = true;
        return true;
    }
    public void tampilkanTagihan() {
        System.out.println(kodeTagihan + " | " + namaSiswa + " | bulan " + bulan + " | "
                + Input.rp(getJumlahTagihan()) + (lunas ? " | LUNAS" : " | BELUM"));
    }
}
