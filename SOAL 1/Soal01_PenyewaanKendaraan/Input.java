import java.util.*;

/** Membaca input dengan aman: input salah diminta ulang, program tidak berhenti. */
public class Input {
    private static final Scanner SC = new Scanner(System.in);

    public static String teks(String label) {
        while (true) {
            System.out.print(label + ": ");
            if (!SC.hasNextLine()) System.exit(0);
            String s = SC.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Tidak boleh kosong.");
        }
    }
    public static double desimal(String label, double min, double max) {
        while (true) {
            try {
                double d = Double.parseDouble(teks(label).replace(',', '.'));
                if (Double.isFinite(d) && d >= min && d <= max) return d;
            } catch (NumberFormatException e) { /* jatuh ke pesan di bawah */ }
            System.out.println("Input tidak valid.");
        }
    }
    public static double positif(String label) { return desimal(label, 0.0001, 1e12); }
    public static int bulat(String label, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(teks(label));
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) { /* jatuh ke pesan di bawah */ }
            System.out.println("Input harus bilangan bulat " + min + " s.d. " + max + ".");
        }
    }
    public static boolean ya(String label) {
        while (true) {
            String s = teks(label + " (y/n)");
            if (s.equalsIgnoreCase("y")) return true;
            if (s.equalsIgnoreCase("n")) return false;
            System.out.println("Ketik y atau n.");
        }
    }
    public static String rp(double v) { return "Rp" + String.format(Locale.GERMANY, "%,.0f", v); }
}
