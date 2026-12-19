import java.util.*;

public class TransaksiKantin implements DapatDidiskon {
    private final LinkedHashMap<Produk, Integer> keranjang = new LinkedHashMap<>();
    public boolean tambah(Produk p, int jumlah) {
        int sudah = keranjang.getOrDefault(p, 0);
        if (jumlah <= 0 || sudah + jumlah > p.getStok()) return false;
        keranjang.put(p, sudah + jumlah);
        return true;
    }
    public boolean kosong() { return keranjang.isEmpty(); }
    public double subtotal() {
        double t = 0;
        for (var e : keranjang.entrySet()) t += e.getKey().hitungHargaJual() * e.getValue();
        return t;
    }
    @Override public double hitungDiskon(double total) {
        if (total >= 100000) return total * 0.15;
        if (total >= 50000) return total * 0.10;
        if (total >= 25000) return total * 0.05;
        return 0;
    }
    public double totalAkhir() { return subtotal() - hitungDiskon(subtotal()); }
    public boolean bayar(double uang) {
        if (kosong() || uang < totalAkhir()) return false;
        System.out.println("===== STRUK =====");
        for (var e : keranjang.entrySet()) {
            Produk p = e.getKey();
            System.out.println(p.getNamaProduk() + " x" + e.getValue() + " = " + Input.rp(p.hitungHargaJual() * e.getValue()));
        }
        System.out.println("Subtotal " + Input.rp(subtotal()));
        System.out.println("Diskon " + Input.rp(hitungDiskon(subtotal())));
        System.out.println("Total " + Input.rp(totalAkhir()));
        System.out.println("Bayar " + Input.rp(uang));
        System.out.println("Kembalian " + Input.rp(uang - totalAkhir()));
        keranjang.forEach(Produk::kurangiStok);
        return true;
    }
}
