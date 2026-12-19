import java.util.*;

public class SoalEsai extends Soal {
    private String[] kataKunci;
    private String jawabanPeserta = "";
    public SoalEsai(String k, String p, double b, String... kunci) { super(k, p, b); kataKunci = kunci; }
    @Override public void setJawabanPeserta(String j) { jawabanPeserta = j.toLowerCase(); }
    @Override public double hitungNilai() {
        List<String> kata = Arrays.asList(jawabanPeserta.split("\\W+"));
        int cocok = 0;
        for (String k : kataKunci) if (kata.contains(k.toLowerCase())) cocok++;
        return getBobotNilai() * cocok / kataKunci.length;
    }
}
