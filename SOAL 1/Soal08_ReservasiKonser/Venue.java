import java.util.*;

public class Venue {
    private final Kursi[][] kursi = new Kursi[3][5];
    public Venue() {
        for (int b = 0; b < 3; b++)
            for (int n = 0; n < 5; n++) kursi[b][n] = new Kursi("" + (char) ('A' + b) + (n + 1));
    }
    /** Kursi bersebelahan pertama pada baris yang diizinkan, atau null. */
    public Kursi[] cariBersebelahan(int barisAwal, int barisAkhir, int jumlah) {
        for (int b = barisAwal; b <= barisAkhir; b++) {
            int beruntun = 0;
            for (int n = 0; n < 5; n++) {
                beruntun = kursi[b][n].isTerisi() ? 0 : beruntun + 1;
                if (beruntun == jumlah) return Arrays.copyOfRange(kursi[b], n - jumlah + 1, n + 1);
            }
        }
        return null;
    }
    public void denah() {
        for (Kursi[] baris : kursi) {
            for (Kursi k : baris) System.out.print((k.isTerisi() ? "[XX]" : "[" + k.getKode() + "]") + " ");
            System.out.println();
        }
    }
}
