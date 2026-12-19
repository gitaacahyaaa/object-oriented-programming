import java.util.*;

public class SeleksiBeasiswa {
    private final ArrayList<CalonPenerima> calon = new ArrayList<>();
    public boolean tambah(CalonPenerima c) {
        for (CalonPenerima x : calon) if (x.getNis().equalsIgnoreCase(c.getNis())) return false;
        return calon.add(c);
    }
    public void seleksi(int kuota) {
        ArrayList<CalonPenerima> urut = new ArrayList<>(calon);
        urut.sort(Comparator.comparingDouble(CalonPenerima::hitungSkorSeleksi).reversed()
                .thenComparingDouble(CalonPenerima::getPenghasilanOrangTua));
        ArrayList<CalonPenerima> lolos = new ArrayList<>(), gagal = new ArrayList<>();
        for (CalonPenerima c : urut) {
            if (lolos.size() < kuota && c.hitungSkorSeleksi() >= c.minimalSkor()) lolos.add(c);
            else gagal.add(c);
        }
        System.out.println("PENERIMA:");
        lolos.forEach(CalonPenerima::tampilkanData);
        System.out.println("TIDAK LOLOS:");
        gagal.forEach(CalonPenerima::tampilkanData);
    }
}
