public class Main {
    public static void main(String[] args) {
        Perpustakaan p = new Perpustakaan();
        p.tambahBuku(new BukuPelajaran("B1", "Matematika XI", "Sukino", 2));
        p.tambahBuku(new BukuNovel("B2", "Laskar Pelangi", "Andrea Hirata", 1));
        p.tambahBuku(new BukuReferensi("B3", "Kamus Besar", "Tim Bahasa", 1));
        p.tambahBuku(new BukuNovel("B4", "Bumi", "Tere Liye", 0));
        p.tambahAnggota(new Anggota("A1", "Ani", "XI-A"));
        p.tambahAnggota(new Anggota("A2", "Budi", "XI-B"));
        while (true) {
            System.out.println("\n1.Buku 2.Pinjam 3.Kembali 4.Laporan 0.Keluar");
            int m = Input.bulat("Pilih", 0, 4);
            if (m == 0) break;
            if (m == 1) p.daftarBuku();
            else if (m == 4) p.laporan();
            else {
                Anggota a = p.cariAnggota(Input.teks("ID anggota"));
                if (a == null) { System.out.println("Ditolak: anggota tidak ditemukan."); continue; }
                p.daftarBuku();
                Buku b = p.ambil(Input.bulat("Nomor buku", 1, p.jumlahBuku()));
                int hari = Input.bulat("Hari ke", 1, 100000);
                if (m == 2) p.pinjam(a, b, hari);
                else p.kembalikan(a, b, hari);
            }
        }
    }
}
