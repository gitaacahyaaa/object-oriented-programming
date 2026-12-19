public class Bangsal {
    private int kapasitas, terisi;
    public Bangsal(int kapasitas) { this.kapasitas = Math.max(0, kapasitas); }
    public boolean isi() {
        if (terisi >= kapasitas) return false;
        terisi++;
        return true;
    }
    public void kosongkan() { if (terisi > 0) terisi--; }
    public int getTerisi() { return terisi; }
    public int getKapasitas() { return kapasitas; }
}
