# 📚 KUMPULAN-SOAL-OOP

Repository ini berisi kumpulan program penyelesaian studi kasus **Object-Oriented Programming (OOP)** menggunakan bahasa pemrograman **Java**.

Terdapat dua kelompok latihan, yaitu **SOAL 1** dan **SOAL 2**, dengan total 20 studi kasus. Setiap studi kasus dibuat dalam folder terpisah dan memiliki class `Main` sebagai titik awal program.

> **Catatan:** Deskripsi soal di bawah merupakan ringkasan kebutuhan dan fitur yang dikenali dari implementasi source code Java, bukan kutipan soal asli dari dosen.

---

## 📌 Daftar Isi

- [Tentang Repository](#-tentang-repository)
- [Teknologi](#-teknologi)
- [Konsep OOP](#-konsep-oop-yang-dilatih)
- [SOAL 1](#-soal-1)
- [SOAL 2](#-soal-2)
- [Struktur Folder](#-struktur-folder)
- [Cara Menjalankan Program](#-cara-menjalankan-program)

## 🎯 Tentang Repository

Repository ini dibuat sebagai dokumentasi pengerjaan latihan OOP. Setiap program mengangkat simulasi sistem sederhana, seperti pengelolaan akademik, pembayaran, perpustakaan, transaksi, penyewaan, layanan, hingga manajemen inventaris.

Program-program menggunakan class, object, inheritance, encapsulation, polymorphism, abstract class, dan interface sesuai kebutuhan masing-masing studi kasus.

## 🛠️ Teknologi

- **Java** — Bahasa pemrograman.
- **JDK (Java Development Kit)** — Untuk mengompilasi dan menjalankan program.
- **Visual Studio Code** — Editor kode yang digunakan.

## 🧩 Konsep OOP yang Dilatih

| Konsep | Keterangan |
|---|---|
| Class & Object | Membuat cetak biru dan objek dari suatu entitas. |
| Encapsulation | Mengatur akses atribut dan method pada class. |
| Inheritance | Mewariskan atribut dan perilaku dari class induk ke class turunan. |
| Polymorphism | Memungkinkan objek turunan diperlakukan melalui tipe induknya. |
| Abstraction | Menyusun class abstrak untuk mendefinisikan perilaku umum. |
| Interface | Menentukan kemampuan atau kontrak yang harus diterapkan class. |
| Method Overriding | Menyesuaikan implementasi method dari class induk. |

---

# 📘 SOAL 1

Berisi 10 studi kasus yang berfokus pada pengelolaan sistem sederhana di lingkungan sekolah.

## 1. Studi01 — Akademik

**Folder:** `SOAL 1/Studi01_Akademik/`

**Gambaran Soal:**

Buat program pengelolaan data akademik siswa yang dapat membedakan siswa reguler dan siswa unggulan. Sistem menyimpan identitas siswa dan nilai, kemudian menyediakan laporan akademik.

**Kebutuhan Program:**
- Menyimpan NIS, nama, kelas, nilai tugas, UTS, dan UAS.
- Membedakan jenis siswa reguler dan unggulan.
- Siswa unggulan memiliki nilai proyek tambahan.
- Menambahkan data siswa dan menolak NIS yang sudah digunakan.
- Menampilkan laporan nilai siswa.

**Konsep OOP:** Abstract class `Siswa`, inheritance, interface `DapatDinilai`, dan polymorphism.

## 2. Studi02 — Pembayaran SPP

**Folder:** `SOAL 1/Studi02_PembayaranSPP/`

**Gambaran Soal:**

Buat sistem keuangan sekolah untuk mengelola berbagai jenis tagihan siswa dan mencatat pembayaran.

**Kebutuhan Program:**
- Mengelola tagihan SPP, praktikum, dan kegiatan.
- Menampilkan daftar tagihan dan laporan pembayaran.
- Mencari tagihan yang belum lunas berdasarkan nama siswa.
- Membayar satu tagihan berdasarkan kode atau melunasi seluruh tagihan.
- Memperhitungkan bulan dan tanggal pembayaran.

**Konsep OOP:** Abstract class `Tagihan`, inheritance, interface `DapatDibayar`, dan pengelolaan transaksi.

## 3. Studi03 — Perpustakaan

**Folder:** `SOAL 1/Studi03_Perpustakaan/`

**Gambaran Soal:**

Buat program perpustakaan untuk mengelola koleksi buku, anggota, serta transaksi peminjaman dan pengembalian.

**Kebutuhan Program:**
- Mengelola buku pelajaran, novel, dan buku referensi.
- Menyimpan data anggota perpustakaan.
- Menampilkan daftar buku.
- Melakukan peminjaman dan pengembalian buku.
- Memeriksa data anggota dan ketersediaan buku.
- Menampilkan laporan transaksi.

**Konsep OOP:** Abstract class `Buku`, inheritance, interface `DapatDipinjam`, dan class transaksi.

## 4. Studi04 — Ekstrakurikuler

**Folder:** `SOAL 1/Studi04_Ekstrakurikuler/`

**Gambaran Soal:**

Buat sistem pengelolaan kegiatan ekstrakurikuler sekolah yang memungkinkan siswa mendaftar dan membatalkan pendaftaran kegiatan.

**Kebutuhan Program:**
- Mengelola ekstrakurikuler olahraga, seni, dan akademik.
- Menyimpan data siswa.
- Menampilkan informasi ekstrakurikuler.
- Mendaftarkan siswa ke kegiatan tertentu.
- Membatalkan pendaftaran.
- Mengelola kapasitas peserta dan menampilkan laporan.

**Konsep OOP:** Abstract class `Ekstrakurikuler`, inheritance, interface `DapatMendaftar`, dan relasi antarkelas.

## 5. Studi05 — Kantin

**Folder:** `SOAL 1/Studi05_Kantin/`

**Gambaran Soal:**

Buat program transaksi kantin sekolah untuk mengelola produk makanan dan minuman, stok, serta pembelian.

**Kebutuhan Program:**
- Mengelola produk makanan dan minuman.
- Menampilkan daftar produk dan harga.
- Melakukan transaksi pembelian berdasarkan kode produk.
- Memeriksa ketersediaan stok.
- Menghitung total pembayaran dan diskon.
- Menambah stok produk.
- Menampilkan produk terlaris dan omzet.

**Konsep OOP:** Abstract class `Produk`, inheritance, interface `DapatDidiskon`, dan pengelolaan transaksi.

## 6. Studi06 — Laboratorium

**Folder:** `SOAL 1/Studi06_Laboratorium/`

**Gambaran Soal:**

Buat sistem penjadwalan penggunaan laboratorium sekolah untuk kegiatan praktikum dan pembelajaran.

**Kebutuhan Program:**
- Mengelola data laboratorium dan guru.
- Menampilkan informasi laboratorium dan guru.
- Mengajukan jadwal penggunaan laboratorium.
- Membedakan jadwal praktikum dan pembelajaran.
- Memeriksa kapasitas peserta dan jumlah komputer.
- Memeriksa bentrokan jadwal.
- Menghitung total biaya penggunaan.

**Konsep OOP:** Abstract class `JadwalPenggunaan`, inheritance, interface `DapatDijadwalkan`, dan validasi data.

## 7. Studi07 — Ujian Online

**Folder:** `SOAL 1/Studi07_UjianOnline/`

**Gambaran Soal:**

Buat sistem ujian online sederhana yang mengelola peserta, soal pilihan ganda, soal esai, penilaian, dan peringkat.

**Kebutuhan Program:**
- Mengelola soal pilihan ganda dan esai.
- Menyimpan data peserta ujian.
- Menambahkan peserta dan memeriksa NIS ganda.
- Melaksanakan ujian untuk peserta.
- Mencegah peserta mengikuti ujian lebih dari satu kali.
- Menilai jawaban dan menampilkan peringkat.

**Konsep OOP:** Abstract class `Soal`, inheritance, interface `DapatDinilai`, dan polymorphism.

## 8. Studi08 — Inventaris

**Folder:** `SOAL 1/Studi08_Inventaris/`

**Gambaran Soal:**

Buat sistem inventaris sekolah untuk mengelola peralatan elektronik dan peralatan praktikum yang dapat dipinjam oleh guru atau siswa.

**Kebutuhan Program:**
- Mengelola data peralatan elektronik dan praktikum.
- Menyimpan data peminjam.
- Melakukan peminjaman dan pengembalian barang.
- Memeriksa identitas peminjam dan kode barang.
- Memperhatikan kondisi dan ketersediaan barang.
- Menampilkan laporan inventaris dan peminjaman.

**Konsep OOP:** Abstract class `Peralatan`, inheritance, interface `DapatDipinjam`, dan class `Pinjaman`.

## 9. Studi09 — Antar Jemput

**Folder:** `SOAL 1/Studi09_AntarJemput/`

**Gambaran Soal:**

Buat sistem transportasi antar jemput siswa yang mengelola kendaraan dan pendaftaran penumpang.

**Kebutuhan Program:**
- Mengelola kendaraan mobil antar jemput dan bus sekolah.
- Menyimpan data siswa.
- Menampilkan informasi kendaraan.
- Mendaftarkan siswa ke kendaraan.
- Menghapus siswa dari daftar penumpang.
- Memeriksa kapasitas dan kesesuaian data.
- Menampilkan laporan transportasi.

**Konsep OOP:** Abstract class `Kendaraan`, inheritance, interface `DapatMengangkut`, dan polymorphism.

## 10. Studi10 — Beasiswa

**Folder:** `SOAL 1/Studi10_Beasiswa/`

**Gambaran Soal:**

Buat program seleksi calon penerima beasiswa berdasarkan kategori akademik, nonakademik, dan ekonomi.

**Kebutuhan Program:**
- Mengelola data calon penerima beasiswa.
- Membedakan beasiswa akademik, nonakademik, dan ekonomi.
- Menyimpan penghasilan orang tua dan data pendukung.
- Memasukkan nilai rapor, prestasi, atau jumlah tanggungan sesuai kategori.
- Menambahkan calon penerima dan memeriksa NIS ganda.
- Melakukan seleksi berdasarkan kuota.

**Konsep OOP:** Abstract class `CalonPenerima`, inheritance, interface `DapatDiseleksi`, dan polymorphism.

---

# 📗 SOAL 2

Berisi 10 studi kasus lanjutan dengan tema layanan dan pengelolaan bisnis.

## 1. Penyewaan Kendaraan

**Folder:** `SOAL 2/Soal01_PenyewaanKendaraan/`

**Gambaran Soal:**

Buat sistem penyewaan kendaraan yang mengelola mobil dan motor, status ketersediaan, biaya sewa, serta transaksi penyewaan.

**Kebutuhan Program:**
- Menambahkan kendaraan mobil dan motor.
- Menyimpan nomor plat dan tarif harian.
- Menambahkan jumlah kursi untuk mobil dan kapasitas CC untuk motor.
- Menampilkan kendaraan yang tersedia.
- Melakukan penyewaan berdasarkan lama sewa.
- Menghitung biaya sewa dan premi asuransi untuk kendaraan yang memiliki fitur asuransi.
- Memproses pengembalian kendaraan.
- Menampilkan jumlah transaksi dan pendapatan.

**Konsep OOP:** Abstract class `Kendaraan`, inheritance, interface `Asuransi`, dan polymorphism.

## 2. Percetakan

**Folder:** `SOAL 2/Soal02_Percetakan/`

**Gambaran Soal:**

Buat sistem pemesanan jasa percetakan untuk dokumen dan spanduk dengan pengelolaan antrean, stok bahan, dan biaya pesanan.

**Kebutuhan Program:**
- Mengelola stok kertas dan bahan spanduk.
- Menerima pesanan dokumen dan spanduk.
- Menyimpan kode pesanan dan nama pelanggan.
- Mengatur jumlah halaman, salinan, warna, cetak bolak-balik, dan layanan ekspres untuk dokumen.
- Mengatur ukuran dan jumlah spanduk.
- Memproses pesanan dengan prioritas pesanan ekspres.
- Memeriksa ketersediaan stok sebelum pesanan diproses.
- Menghitung omzet dan menampilkan sisa stok.

**Konsep OOP:** Abstract class `Pesanan`, inheritance, interface `Ekspres`, dan polymorphism.

## 3. Hotel

**Folder:** `SOAL 2/Soal03_Hotel/`

**Gambaran Soal:**

Buat sistem pengelolaan hotel yang menangani kamar standar dan suite, proses check-in, layanan tambahan, serta check-out.

**Kebutuhan Program:**
- Menambahkan kamar standar dan suite.
- Menentukan tarif per malam.
- Mengelola data tamu.
- Melakukan check-in dan menentukan lama menginap.
- Mencatat layanan tambahan untuk kamar suite.
- Menghitung biaya kamar, layanan tambahan, pajak, dan total pembayaran.
- Melakukan check-out.
- Menampilkan laporan kamar terisi dan pendapatan.

**Konsep OOP:** Abstract class `Kamar`, inheritance, interface `LayananTambahan`, dan polymorphism.

## 4. Rumah Sakit

**Folder:** `SOAL 2/Soal04_RumahSakit/`

**Gambaran Soal:**

Buat sistem administrasi rumah sakit untuk mengelola pasien rawat jalan dan rawat inap, antrean pelayanan, kapasitas bangsal, serta pembayaran.

**Kebutuhan Program:**
- Mengelola data pasien menggunakan nomor rekam medis.
- Membedakan pasien rawat jalan dan rawat inap.
- Menyimpan usia, tingkat kegawatan, dan biaya obat.
- Mengelola kelas dan lama rawat inap.
- Menggunakan penjamin BPJS atau pembayaran pasien.
- Mengatur antrean berdasarkan tingkat kegawatan dan usia.
- Memeriksa kapasitas bangsal.
- Memproses pasien, pemulangan, dan laporan pembayaran.

**Konsep OOP:** Abstract class `Pasien`, inheritance, interface `Penjamin`, serta polymorphism.

## 5. Perpustakaan

**Folder:** `SOAL 2/Soal05_Perpustakaan/`

**Gambaran Soal:**

Buat sistem perpustakaan yang mengelola koleksi buku dan DVD, anggota mahasiswa dan dosen, serta reservasi koleksi.

**Kebutuhan Program:**
- Mengelola koleksi buku dan DVD.
- Membedakan anggota mahasiswa dan dosen.
- Menyimpan data anggota dan koleksi.
- Melakukan peminjaman atau reservasi buku.
- Memeriksa ketersediaan koleksi dan aturan peminjaman.
- Mengelola pengembalian serta informasi koleksi.

**Konsep OOP:** Abstract class `Koleksi` dan `Anggota`, inheritance, interface `Reservable`, dan polymorphism.

## 6. Ekspedisi

**Folder:** `SOAL 2/Soal06_Ekspedisi/`

**Gambaran Soal:**

Buat sistem pengiriman paket yang membedakan layanan reguler dan kilat serta mengelola kurir dan biaya pengiriman.

**Kebutuhan Program:**
- Mengelola data paket dan kurir.
- Membedakan pengiriman reguler dan kilat.
- Menghitung biaya pengiriman berdasarkan ketentuan layanan.
- Menerapkan fitur asuransi pada layanan tertentu.
- Mengelola proses pengiriman dan status paket.

**Konsep OOP:** Abstract class `Paket`, inheritance, interface `Diasuransikan`, dan polymorphism.

## 7. Bengkel

**Folder:** `SOAL 2/Soal07_Bengkel/`

**Gambaran Soal:**

Buat sistem manajemen bengkel untuk mengelola layanan servis ringan dan berat, mekanik, serta penggunaan suku cadang.

**Kebutuhan Program:**
- Mengelola data mekanik dan sparepart.
- Membedakan servis ringan dan servis berat.
- Mencatat pekerjaan servis.
- Menghitung biaya layanan dan suku cadang.
- Menerapkan garansi pada jenis servis tertentu.
- Mengelola transaksi dan informasi servis.

**Konsep OOP:** Abstract class `Servis`, inheritance, interface `Bergaransi`, dan polymorphism.

## 8. Reservasi Konser

**Folder:** `SOAL 2/Soal08_ReservasiKonser/`

**Gambaran Soal:**

Buat sistem reservasi tiket konser dengan kategori VIP, Regular, dan Promo, termasuk pemilihan kursi dan pembatalan tiket.

**Kebutuhan Program:**
- Mengelola venue dan status kursi.
- Membedakan tiket VIP, Regular, dan Promo.
- Memilih sejumlah kursi yang bersebelahan.
- Mengelola data pembeli.
- Membatasi jumlah tiket yang dapat dibeli.
- Menghitung harga tiket dan diskon early bird.
- Memproses pembatalan dan refund untuk jenis tiket yang memenuhi ketentuan.
- Menampilkan jumlah tiket aktif dan pendapatan bersih.

**Konsep OOP:** Abstract class `Tiket`, inheritance, interface `Refundable`, dan polymorphism.

## 9. Lembaga Kursus

**Folder:** `SOAL 2/Soal09_LembagaKursus/`

**Gambaran Soal:**

Buat sistem lembaga kursus yang mengelola kelas teori dan praktik, pendaftaran peserta, saldo, antrean kelas, serta hasil pembelajaran.

**Kebutuhan Program:**
- Mengelola kelas teori dan kelas praktik.
- Menyimpan data peserta dan saldo.
- Melakukan pendaftaran dan pembatalan kelas.
- Memeriksa saldo dan kapasitas kelas.
- Mengatur antrean ketika kelas penuh.
- Memeriksa prasyarat kelas.
- Mencatat nilai, nilai praktikum, dan kehadiran.
- Menentukan kelulusan dan mempromosikan peserta dari antrean.

**Konsep OOP:** Abstract class `Kelas`, inheritance, interface `Bersertifikat`, dan relasi antarkelas.

## 10. Gudang Pendingin

**Folder:** `SOAL 2/Soal10_GudangPendingin/`

**Gambaran Soal:**

Buat sistem pengelolaan gudang pendingin untuk menyimpan barang beku dan barang segar, memantau kapasitas rak, masa kedaluwarsa, serta biaya penyimpanan.

**Kebutuhan Program:**
- Mengelola rak penyimpanan beku dan segar.
- Menyimpan data barang, berat, dan tanggal kedaluwarsa.
- Memeriksa kapasitas rak sebelum barang masuk.
- Memeriksa barang yang sudah kedaluwarsa.
- Mengeluarkan barang berdasarkan kebutuhan jumlah berat.
- Memprioritaskan barang dengan tanggal kedaluwarsa lebih awal.
- Menghitung biaya penyimpanan dan pendapatan.
- Menampilkan laporan kapasitas rak.

**Konsep OOP:** Abstract class `Barang`, inheritance, interface `Diperiksa`, dan polymorphism.

---

## 📂 Struktur Folder Repository

```text
KUMPULAN-SOAL-OOP/
│
├── SOAL 1/
│   ├── Studi01_Akademik/
│   ├── Studi02_PembayaranSPP/
│   ├── Studi03_Perpustakaan/
│   ├── Studi04_Ekstrakurikuler/
│   ├── Studi05_Kantin/
│   ├── Studi06_Laboratorium/
│   ├── Studi07_UjianOnline/
│   ├── Studi08_Inventaris/
│   ├── Studi09_AntarJemput/
│   └── Studi10_Beasiswa/
│
├── SOAL 2/
│   ├── Soal01_PenyewaanKendaraan/
│   ├── Soal02_Percetakan/
│   ├── Soal03_Hotel/
│   ├── Soal04_RumahSakit/
│   ├── Soal05_Perpustakaan/
│   ├── Soal06_Ekspedisi/
│   ├── Soal07_Bengkel/
│   ├── Soal08_ReservasiKonser/
│   ├── Soal09_LembagaKursus/
│   └── Soal10_GudangPendingin/
│
└── README.md
```

## ▶️ Cara Menjalankan Program

### 1. Persiapan

Pastikan Java JDK sudah terpasang. Periksa melalui terminal:

```bash
java -version
javac -version
```

### 2. Buka Folder Studi Kasus

Pilih salah satu folder, misalnya:

```text
SOAL 1/Studi01_Akademik/
```

### 3. Kompilasi File Java

Buka terminal pada folder tersebut, kemudian jalankan:

```bash
javac *.java
```

### 4. Jalankan Program

```bash
java Main
```

Setiap studi kasus dijalankan secara terpisah melalui class `Main` masing-masing.

## 📝 Catatan

- Program dibuat menggunakan Java dan berbasis terminal/console.
- Setiap studi kasus merupakan program terpisah.
- Data awal pada beberapa program sudah disediakan langsung di dalam kode untuk keperluan simulasi.
- Deskripsi studi kasus pada README ini disusun berdasarkan fitur yang ditemukan pada source code.
- Untuk melihat detail implementasi, buka folder studi kasus dan pelajari file `.java` di dalamnya.

---

**Language:** Java  
**Subject:** Object-Oriented Programming (OOP)  
**Total Projects:** 20 Study Cases

*Learn the concepts, understand the logic, and practice through code.*
