public class Mekanik {
    private String nama;
    private int sisaJam = 8;
    public Mekanik(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public int getSisaJam() { return sisaJam; }
    public boolean pakaiJam(int jam) {
        if (jam <= 0 || jam > sisaJam) return false;
        sisaJam -= jam;
        return true;
    }
}
