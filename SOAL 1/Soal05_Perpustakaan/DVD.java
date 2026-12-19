public class DVD extends Koleksi {
    public DVD(String kode, String judul) { super(kode, judul); }
    @Override public int lamaPinjam() { return 3; }
    @Override public double hitungDenda(int telat) {
        return telat <= 0 ? 0 : Math.min(telat * 5000, 50000);
    }
}
