public class Main {
    public static void main(String[] args) {
        SeleksiBeasiswa s = new SeleksiBeasiswa();
        s.tambah(new BeasiswaAkademik("001", "Ani", "XI", 4000000, 90, 88, 92));
        s.tambah(new BeasiswaAkademik("002", "Budi", "XI", 5000000, 75, 78, 76));
        s.tambah(new BeasiswaNonAkademik("003", "Citra", "X", 3000000, 4));
        s.tambah(new BeasiswaNonAkademik("004", "Dodi", "X", 3500000, 2));
        s.tambah(new BeasiswaEkonomi("005", "Eka", "XII", 1500000, 4));
        while (true) {
            System.out.println("\n1.Seleksi 2.Tambah 0.Keluar");
            int m = Input.bulat("Pilih", 0, 2);
            if (m == 0) break;
            if (m == 1) { s.seleksi(Input.bulat("Kuota", 1, 1000)); continue; }
            int jenis = Input.bulat("Jenis (1=Akademik, 2=NonAkademik, 3=Ekonomi)", 1, 3);
            String nis = Input.teks("NIS"), nama = Input.teks("Nama"), kelas = Input.teks("Kelas");
            double p = Input.desimal("Penghasilan orang tua", 0, 1e12);
            double nilai = Input.desimal("Rata-rata rapor", 0, 100);
            String prestasi = Input.teks("Prestasi (- jika tidak ada)");
            CalonPenerima c;
            if (jenis == 1) c = new BeasiswaAkademik(nis, nama, kelas, p, nilai);
            else if (jenis == 2) c = new BeasiswaNonAkademik(nis, nama, kelas, p, Input.bulat("Tingkat (1-4)", 1, 4));
            else c = new BeasiswaEkonomi(nis, nama, kelas, p, Input.bulat("Jumlah tanggungan", 0, 20));
            c.inputNilai(nilai, prestasi);
            System.out.println(s.tambah(c) ? "Berhasil." : "Ditolak: NIS sudah ada.");
        }
    }
}
