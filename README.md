<div align="center">

# 📚 KUMPULAN SOAL OOP

### *Learn the concepts, understand the logic, and practice through code.*

Kumpulan penyelesaian **20 studi kasus Object-Oriented Programming (OOP)** menggunakan **Java**, mulai dari sistem akademik sampai manajemen gudang pendingin.

<br />

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-9B59B6?style=for-the-badge)
![Studi Kasus](https://img.shields.io/badge/Studi_Kasus-20-2ECC71?style=for-the-badge)
![VS Code](https://img.shields.io/badge/VS_Code-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)

</div>

---

## 📌 Daftar Isi

- [Tentang Repository](#-tentang-repository)
- [Konsep OOP yang Dilatih](#-konsep-oop-yang-dilatih)
- [SOAL 1: Sistem Sekolah](#-soal-1--sistem-sekolah)
- [SOAL 2: Layanan & Bisnis](#-soal-2--layanan--bisnis)
- [Struktur Folder](#-struktur-folder)
- [Cara Menjalankan](#️-cara-menjalankan)
- [Catatan](#-catatan)

## 🎯 Tentang Repository

Repository ini mendokumentasikan pengerjaan latihan OOP. Setiap studi kasus mensimulasikan sistem sederhana, seperti akademik, pembayaran, perpustakaan, penyewaan, hingga inventaris. Setiap program ada di folder sendiri dan dijalankan lewat class `Main` sebagai titik awal.

| | |
|---|---|
| **Bahasa** | Java |
| **Tools** | JDK, Visual Studio Code |
| **Jenis Program** | Berbasis terminal / console |
| **Total** | 2 kelompok soal × 10 studi kasus = **20 program** |

## 🧩 Konsep OOP yang Dilatih

| Konsep | Keterangan |
|---|---|
| 🏗️ **Class & Object** | Membuat cetak biru dan objek dari suatu entitas |
| 🔒 **Encapsulation** | Mengatur akses atribut dan method pada class |
| 🧬 **Inheritance** | Mewariskan atribut dan perilaku dari class induk ke turunan |
| 🎭 **Polymorphism** | Memperlakukan objek turunan melalui tipe induknya |
| 🎨 **Abstraction** | Menyusun abstract class untuk perilaku umum |
| 📜 **Interface** | Menentukan kontrak kemampuan yang harus diterapkan class |
| ♻️ **Method Overriding** | Menyesuaikan implementasi method dari class induk |

---

## 📘 SOAL 1 — Sistem Sekolah

10 studi kasus yang berfokus pada pengelolaan sistem sederhana di lingkungan sekolah.

| # | Studi Kasus | Gambaran Singkat | Abstract Class | Interface |
|:-:|---|---|---|---|
| 01 | 🎓 **Akademik** | Data siswa reguler dan unggulan, nilai tugas, UTS, UAS, serta laporan akademik | `Siswa` | `DapatDinilai` |
| 02 | 💰 **Pembayaran SPP** | Tagihan SPP, praktikum, dan kegiatan, pembayaran satuan atau pelunasan | `Tagihan` | `DapatDibayar` |
| 03 | 📖 **Perpustakaan** | Buku pelajaran, novel, dan referensi, peminjaman, pengembalian, dan laporan | `Buku` | `DapatDipinjam` |
| 04 | ⚽ **Ekstrakurikuler** | Pendaftaran dan pembatalan kegiatan olahraga, seni, dan akademik dengan kapasitas | `Ekstrakurikuler` | `DapatMendaftar` |
| 05 | 🍱 **Kantin** | Produk makanan dan minuman, stok, transaksi, diskon, serta produk terlaris | `Produk` | `DapatDidiskon` |
| 06 | 🧪 **Laboratorium** | Jadwal penggunaan lab, cek bentrok, kapasitas, dan biaya | `JadwalPenggunaan` | `DapatDijadwalkan` |
| 07 | 📝 **Ujian Online** | Soal pilihan ganda dan esai, penilaian, dan peringkat peserta | `Soal` | `DapatDinilai` |
| 08 | 🔧 **Inventaris** | Peminjaman dan pengembalian peralatan elektronik dan praktikum | `Peralatan` | `DapatDipinjam` |
| 09 | 🚌 **Antar Jemput** | Pendaftaran siswa ke mobil antar jemput dan bus sekolah | `Kendaraan` | `DapatMengangkut` |
| 10 | 🏅 **Beasiswa** | Seleksi beasiswa akademik, nonakademik, dan ekonomi berdasarkan kuota | `CalonPenerima` | `DapatDiseleksi` |

<details>
<summary><b>📋 Lihat kebutuhan program SOAL 1</b></summary>

<br />

- **Studi01 Akademik:** NIS, nama, kelas, nilai tugas/UTS/UAS. Siswa unggulan punya nilai proyek tambahan. NIS ganda ditolak.
- **Studi02 Pembayaran SPP:** Cari tagihan belum lunas berdasarkan nama siswa, bayar per kode atau lunasi semua, hitung bulan dan tanggal pembayaran.
- **Studi03 Perpustakaan:** Cek data anggota dan ketersediaan buku, tampilkan laporan transaksi.
- **Studi04 Ekstrakurikuler:** Kelola kapasitas peserta, daftar dan batalkan pendaftaran, tampilkan laporan.
- **Studi05 Kantin:** Beli berdasarkan kode produk, cek stok, hitung total dan diskon, tambah stok, tampilkan omzet.
- **Studi06 Laboratorium:** Bedakan jadwal praktikum dan pembelajaran, cek kapasitas peserta dan jumlah komputer, cek bentrok, hitung total biaya.
- **Studi07 Ujian Online:** Cek NIS ganda, cegah peserta ujian lebih dari sekali, nilai jawaban, tampilkan peringkat.
- **Studi08 Inventaris:** Cek identitas peminjam dan kode barang, perhatikan kondisi dan ketersediaan, tampilkan laporan.
- **Studi09 Antar Jemput:** Cek kapasitas dan kesesuaian data, hapus siswa dari daftar penumpang, tampilkan laporan.
- **Studi10 Beasiswa:** Input nilai rapor, prestasi, atau jumlah tanggungan sesuai kategori, cek NIS ganda, seleksi berdasarkan kuota.

</details>

---

## 📗 SOAL 2 — Layanan & Bisnis

10 studi kasus lanjutan dengan tema layanan dan pengelolaan bisnis.

| # | Studi Kasus | Gambaran Singkat | Abstract Class | Interface |
|:-:|---|---|---|---|
| 01 | 🚗 **Penyewaan Kendaraan** | Sewa mobil dan motor, biaya sewa, premi asuransi, pengembalian, dan pendapatan | `Kendaraan` | `Asuransi` |
| 02 | 🖨️ **Percetakan** | Pesanan dokumen dan spanduk, antrean prioritas ekspres, stok bahan, dan omzet | `Pesanan` | `Ekspres` |
| 03 | 🏨 **Hotel** | Kamar standar dan suite, check-in dan check-out, layanan tambahan, pajak | `Kamar` | `LayananTambahan` |
| 04 | 🏥 **Rumah Sakit** | Pasien rawat jalan dan inap, antrean sesuai kegawatan, kapasitas bangsal, penjamin | `Pasien` | `Penjamin` |
| 05 | 🎬 **Perpustakaan** | Koleksi buku dan DVD, anggota mahasiswa dan dosen, peminjaman dan reservasi | `Koleksi`, `Anggota` | `Reservable` |
| 06 | 📦 **Ekspedisi** | Pengiriman reguler dan kilat, kurir, biaya, asuransi, dan status paket | `Paket` | `Diasuransikan` |
| 07 | 🛠️ **Bengkel** | Servis ringan dan berat, mekanik, sparepart, biaya, dan garansi | `Servis` | `Bergaransi` |
| 08 | 🎤 **Reservasi Konser** | Tiket VIP, Regular, Promo, kursi bersebelahan, early bird, pembatalan dan refund | `Tiket` | `Refundable` |
| 09 | 🎒 **Lembaga Kursus** | Kelas teori dan praktik, saldo peserta, antrean kelas, nilai, dan kelulusan | `Kelas` | `Bersertifikat` |
| 10 | ❄️ **Gudang Pendingin** | Rak beku dan segar, kapasitas, kedaluwarsa, barang keluar, dan biaya penyimpanan | `Barang` | `Diperiksa` |

<details>
<summary><b>📋 Lihat kebutuhan program SOAL 2</b></summary>

<br />

- **Soal01 Penyewaan Kendaraan:** Nomor plat, tarif harian, jumlah kursi (mobil) dan kapasitas CC (motor), tampilkan kendaraan tersedia, hitung biaya sewa dan premi, tampilkan jumlah transaksi dan pendapatan.
- **Soal02 Percetakan:** Stok kertas dan bahan spanduk, atur halaman, salinan, warna, bolak-balik, dan ekspres, cek stok sebelum proses, tampilkan sisa stok dan omzet.
- **Soal03 Hotel:** Tarif per malam, data tamu, lama menginap, layanan tambahan untuk suite, hitung kamar, layanan, pajak, dan total, laporan kamar terisi dan pendapatan.
- **Soal04 Rumah Sakit:** Nomor rekam medis, usia, tingkat kegawatan, biaya obat, kelas dan lama rawat inap, BPJS atau bayar mandiri, pemulangan, laporan pembayaran.
- **Soal05 Perpustakaan:** Cek ketersediaan dan aturan peminjaman, pengembalian, informasi koleksi.
- **Soal06 Ekspedisi:** Data paket dan kurir, biaya sesuai ketentuan layanan, asuransi pada layanan tertentu, status paket.
- **Soal07 Bengkel:** Data mekanik dan sparepart, catat pekerjaan servis, biaya layanan dan suku cadang, garansi pada servis tertentu.
- **Soal08 Reservasi Konser:** Venue dan status kursi, batas jumlah tiket, diskon early bird, refund sesuai ketentuan, tampilkan tiket aktif dan pendapatan bersih.
- **Soal09 Lembaga Kursus:** Cek saldo, kapasitas, dan prasyarat, antrean saat kelas penuh, nilai praktikum dan kehadiran, promosi peserta dari antrean.
- **Soal10 Gudang Pendingin:** Berat dan tanggal kedaluwarsa, cek kapasitas rak, prioritaskan kedaluwarsa lebih awal, tampilkan laporan kapasitas rak.

</details>

---

## 📂 Struktur Folder

<details>
<summary><b>Klik untuk melihat struktur</b></summary>

<br />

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

</details>

## ▶️ Cara Menjalankan

**1. Pastikan JDK sudah terpasang**

```bash
java -version
javac -version
```

**2. Masuk ke folder studi kasus**

```bash
cd "SOAL 1/Studi01_Akademik"
```

**3. Kompilasi dan jalankan**

```bash
javac *.java
java Main
```

> [!TIP]
> Setiap studi kasus adalah program terpisah. Ulangi langkah 2 dan 3 di folder lain untuk menjalankan studi kasus lainnya.

## 📝 Catatan

- Program berbasis terminal dan dibuat dengan Java.
- Beberapa program sudah menyediakan data awal di dalam kode untuk keperluan simulasi.
- Deskripsi studi kasus disusun berdasarkan fitur yang ada pada source code.
- Untuk detail implementasi, buka folder studi kasus dan pelajari file `.java` di dalamnya.

---

<div align="center">

**Subject:** Object-Oriented Programming &nbsp;|&nbsp; **Language:** Java &nbsp;|&nbsp; **Total:** 20 Study Cases

☕ *Made with Java and a lot of practice.*

</div>
