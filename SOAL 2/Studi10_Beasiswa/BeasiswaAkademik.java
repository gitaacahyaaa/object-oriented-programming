import java.util.*;

public class BeasiswaAkademik extends CalonPenerima {
    private double[] rapor;
    public BeasiswaAkademik(String nis, String n, String k, double p, double... rapor) {
        super(nis, n, k, p);
        this.rapor = rapor.clone();
    }
    @Override public double hitungSkorSeleksi() { return Arrays.stream(rapor).average().orElse(0); }
    @Override public double minimalSkor() { return 80; }
}
