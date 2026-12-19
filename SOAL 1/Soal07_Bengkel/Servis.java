import java.util.*;

public abstract class Servis {
    private String plat;
    private int hari;
    private final LinkedHashMap<Sparepart, Integer> part = new LinkedHashMap<>();
    public Servis(String plat, int hari) { this.plat = plat; this.hari = hari; }
    public String getPlat() { return plat; }
    public int getHari() { return hari; }
    public void tambahPart(Sparepart s, int n) { part.merge(s, n, Integer::sum); }
    public boolean stokCukup() {
        for (var e : part.entrySet()) if (e.getValue() > e.getKey().getStok()) return false;
        return true;
    }
    public void ambilStok() { part.forEach(Sparepart::kurangi); }
    public double biayaPart() {
        double total = 0;
        for (var e : part.entrySet()) total += e.getKey().getHarga() * e.getValue();
        return total >= 500000 ? total * 0.92 : total;
    }
    public double total() { return biayaJasa() + biayaPart(); }
    public abstract double biayaJasa();
    public abstract int jamKerja();
}
