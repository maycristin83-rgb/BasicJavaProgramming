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
import java.util.ArrayList; // implementasi list
import java.util.List;      // tipe list

// ABSTRACT CLASS: induk Pengiriman & Pengembalian (sama-sama punya resi, metode, tanggal)
public abstract class Logistik {
    public static final String GUDANG = "GUDANG"; // metode: ambil/antar di gudang
    public static final String ALAMAT = "ALAMAT"; // metode: dikirim/dijemput ke alamat

    private static int counterResi = 0;   // counter agar nomor resi unik
    private final String noResi;          // nomor resi unik
    private final String metode;          // GUDANG atau ALAMAT
    private final LocalDate tanggal;      // tanggal pengiriman/pengembalian
    private final Pemesanan pemesanan;    // satu logistik hanya milik SATU pemesanan (soal)
    private final List<BarangPesanan> isi = new ArrayList<>(); // barang yang ikut

    protected Logistik(String prefix, Pemesanan pemesanan, String metode,
                       LocalDate tanggal, List<BarangPesanan> isi) { // constructor untuk subclass
        if (isi.isEmpty()) throw new IllegalArgumentException("Logistik harus berisi minimal 1 barang"); // validasi
        for (BarangPesanan bp : isi) // [AUDIT] barang harus bagian dari pemesanan ini
            if (!pemesanan.getDaftarBarang().contains(bp))
                throw new IllegalArgumentException("Barang bukan bagian dari pemesanan ini");
        if (!metode.equals(GUDANG) && !metode.equals(ALAMAT)) // [AUDIT] metode hanya dua pilihan
            throw new IllegalArgumentException("Metode tidak valid");
        this.noResi = prefix + "-" + String.format("%04d", ++counterResi); // contoh KRM-0001
        this.pemesanan = pemesanan; this.metode = metode; this.tanggal = tanggal; // simpan data
        this.isi.addAll(isi); // salin daftar barang
    }

    public abstract long hitungOngkos(); // POLYMORPHISM: tiap jenis menghitung ongkos berbeda
    public abstract String getJenis();   // nama jenis untuk ditampilkan

    public String getNoResi() { return noResi; }        // getter resi
    public String getMetode() { return metode; }        // getter metode
    public LocalDate getTanggal() { return tanggal; }   // getter tanggal
    public Pemesanan getPemesanan() { return pemesanan; } // getter pemesanan
    public List<BarangPesanan> getIsi() { return new ArrayList<>(isi); } // salinan isi

    @Override
    public String toString() { // tampilan logistik
        return getJenis() + " " + noResi + " | " + metode + " | " + tanggal
                + " | " + isi.size() + " barang | ongkos Rp" + hitungOngkos(); // hitungOngkos() dipilih sesuai subclass
    }
}