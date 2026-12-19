public class Praktikum extends JadwalPenggunaan {
    private int komputerDipakai;
    public Praktikum(String t, int j, int d, Laboratorium l, Guru g, int komputer) {
        super(t, j, d, l, g);
        komputerDipakai = komputer;
    }
    @Override public double hitungBiayaOperasional() { return komputerDipakai * 5000.0; }
}
