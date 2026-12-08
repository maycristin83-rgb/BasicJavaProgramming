/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author MyBook Hype AMD
 */


/*
Nim	: 41425020
Nama	: May Cristin Hutagalung
Prodi	: DIV-Teknologi Rekayasa Perangkat Lunak
*/


import java.time.LocalDate; // tipe tanggal

public class BarangPesanan { // satu barang di dalam pemesanan
    private final Barang barang;        // barang yang dipesan
    private final int lamaSewaPekan;    // lama sewa (boleh beda tiap barang)
    private final long hargaSewa;       // harga total barang ini
    private final double royalti;       // bagian untuk pemilik barang
    private LocalDate tanggalSewa;      // diisi saat barang sampai ke penyewa
    private LocalDate tanggalKembali;   // tanggal kembali (dicatat di sistem)
    private Status status = Status.getStatusBarang("Sedang Dikonfirmasi"); // status awal

    public BarangPesanan(Barang barang, int lamaSewaPekan, LevelKeanggotaan levelPenyewa) { // constructor
        if (lamaSewaPekan <= 0) throw new IllegalArgumentException("Lama sewa harus > 0 pekan"); // validasi
        this.barang = barang;                 // simpan barang
        this.lamaSewaPekan = lamaSewaPekan;   // simpan lama sewa
        this.hargaSewa = barang.getHargaSewaPerPekan(levelPenyewa) * lamaSewaPekan; // harga = tarif level penyewa x pekan
        double persen = barang.getPersenRoyalti(barang.getPemilik().getLevel());    // royalti pakai level pemilik
        this.royalti = hargaSewa * persen / 100.0; // hitung nominal royalti
    }

    void mulaiSewa(LocalDate tanggal) { // dipanggil saat barang tiba di penyewa
        this.tanggalSewa = tanggal;                             // catat tanggal sewa
        this.tanggalKembali = tanggal.plusWeeks(lamaSewaPekan); // tanggal kembali = sewa + lama sewa
        this.status = Status.getStatusBarang("Dalam Masa Sewa"); // ubah status
        barang.setTersedia(false);                              // barang tidak tersedia selama disewa
    }

    void selesaiSewa() { // dipanggil saat barang dikembalikan (asumsi: tepat waktu)
        this.status = Status.getStatusBarang("Sudah Dikembalikan"); // ubah status
        barang.setTersedia(true); // barang tersedia lagi
    }

    void ubahStatus(String nama) { this.status = Status.getStatusBarang(nama); } // ubah status manual

    public Barang getBarang() { return barang; }                    // getter barang
    public int getLamaSewaPekan() { return lamaSewaPekan; }         // getter lama sewa
    public long getHargaSewa() { return hargaSewa; }                // getter harga
    public double getRoyalti() { return royalti; }                  // getter royalti
    public LocalDate getTanggalSewa() { return tanggalSewa; }       // getter tgl sewa
    public LocalDate getTanggalKembali() { return tanggalKembali; } // getter tgl kembali
    public Status getStatus() { return status; }                    // getter status
}