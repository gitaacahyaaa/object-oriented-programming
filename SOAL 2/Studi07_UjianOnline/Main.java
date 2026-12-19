public class Main {
    public static void main(String[] args) {
        SistemUjian u = new SistemUjian();
        u.tambah(new SoalPilihanGanda("S1", "Kata kunci pewarisan di Java? A.implements B.extends C.super", 30, "B"));
        u.tambah(new SoalPilihanGanda("S2", "Access modifier paling tertutup? A.private B.public C.protected", 30, "A"));
        u.tambah(new SoalEsai("S3", "Jelaskan encapsulation.", 40, "private", "getter", "setter", "data"));
        u.tambah(new PesertaUjian("001", "Ani", "XI-A"));
        u.tambah(new PesertaUjian("002", "Budi", "XI-A"));
        while (true) {
            System.out.println("\n1.TambahPeserta 2.Ujian 3.Peringkat 0.Keluar");
            int m = Input.bulat("Pilih", 0, 3);
            if (m == 0) break;
            if (m == 1) {
                boolean ok = u.tambah(new PesertaUjian(Input.teks("NIS"), Input.teks("Nama"), Input.teks("Kelas")));
                System.out.println(ok ? "Berhasil." : "Ditolak: NIS sudah ada.");
            } else if (m == 2) {
                PesertaUjian p = u.cari(Input.teks("NIS"));
                if (p == null) System.out.println("Ditolak: peserta tidak ditemukan.");
                else if (p.sudahUjian()) System.out.println("Ditolak: sudah ujian.");
                else u.ujian(p);
            } else u.peringkat();
        }
    }
}
