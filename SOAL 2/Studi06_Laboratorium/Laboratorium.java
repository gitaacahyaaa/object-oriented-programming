public class Laboratorium {
    private String kodeLab, namaLab;
    private int kapasitas, jumlahKomputer;
    public Laboratorium(String kode, String nama, int kapasitas, int komputer) {
        kodeLab = kode; namaLab = nama; this.kapasitas = kapasitas; jumlahKomputer = komputer;
    }
    public String getKodeLab() { return kodeLab; }
    public String getNamaLab() { return namaLab; }
    public int getKapasitas() { return kapasitas; }
    public int getJumlahKomputer() { return jumlahKomputer; }
    public boolean cukup(int peserta) { return peserta > 0 && peserta <= kapasitas; }
    public void tampilkanInformasi() {
        System.out.println(kodeLab + " | " + namaLab + " | kapasitas " + kapasitas + " | komputer " + jumlahKomputer);
    }
}
