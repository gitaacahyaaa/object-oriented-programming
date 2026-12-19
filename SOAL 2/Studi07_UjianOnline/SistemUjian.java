import java.util.*;

public class SistemUjian {
    private final ArrayList<Soal> soal = new ArrayList<>();
    private final ArrayList<PesertaUjian> peserta = new ArrayList<>();
    public void tambah(Soal s) { soal.add(s); }
    public boolean tambah(PesertaUjian p) {
        if (cari(p.getNis()) != null) return false;
        return peserta.add(p);
    }
    public PesertaUjian cari(String nis) {
        for (PesertaUjian p : peserta) if (p.getNis().equalsIgnoreCase(nis)) return p;
        return null;
    }
    public void ujian(PesertaUjian p) {
        double dapat = 0, maks = 0;
        for (Soal s : soal) {
            s.tampilkan();
            p.simpanJawaban(s.getKodeSoal(), Input.teks("Jawaban"));
            s.setJawabanPeserta(p.getJawaban(s.getKodeSoal()));
            dapat += s.hitungNilai();
            maks += s.getBobotNilai();
        }
        p.setNilaiAkhir(maks == 0 ? 0 : dapat / maks * 100);
        System.out.printf("Nilai %.2f, predikat %s%n", p.getNilaiAkhir(), predikat(p.getNilaiAkhir()));
    }
    private String predikat(double n) { return n >= 85 ? "A" : n >= 75 ? "B" : n >= 60 ? "C" : "D"; }
    public void peringkat() {
        ArrayList<PesertaUjian> urut = new ArrayList<>(peserta);
        urut.removeIf(p -> !p.sudahUjian());
        urut.sort(Comparator.comparingDouble(PesertaUjian::getNilaiAkhir).reversed());
        urut.sort(Comparator.comparing(PesertaUjian::getKelas));
        String kelas = "";
        int no = 0;
        for (PesertaUjian p : urut) {
            if (!p.getKelas().equalsIgnoreCase(kelas)) {
                kelas = p.getKelas();
                no = 0;
                System.out.println("Peringkat kelas " + kelas);
            }
            System.out.printf("%d. %s %.2f %s%n", ++no, p.getNama(), p.getNilaiAkhir(), predikat(p.getNilaiAkhir()));
        }
        if (urut.isEmpty()) System.out.println("Belum ada hasil.");
    }
}
