public class Pembelajaran extends JadwalPenggunaan {
    public Pembelajaran(String t, int j, int d, Laboratorium l, Guru g) { super(t, j, d, l, g); }
    @Override public double hitungBiayaOperasional() { return getDurasi() * 50000.0; }
}
