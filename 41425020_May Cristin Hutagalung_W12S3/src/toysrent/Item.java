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


import java.util.ArrayList; // implementasi list
import java.util.HashSet;   // implementasi set
import java.util.List;      // tipe list
import java.util.Set;       // tipe set

public class Item { // jenis mainan/aksesoris
    private static final Set<String> namaTerpakai = new HashSet<>(); // menyimpan nama item agar unik
    private final String nama;       // nama item (unik)
    private final String bahan;      // nama bahan
    private final int usiaMin;       // usia terkecil anak
    private final int usiaMax;       // usia terbesar anak
    private final String deskripsi;  // deskripsi item
    private final Kategori kategori; // tepat satu kategori
    private final List<Barang> daftarBarang = new ArrayList<>(); // barang-barang dari item ini

    public Item(String nama, String bahan, int usiaMin, int usiaMax, String deskripsi, Kategori kategori) { // constructor
        if (!namaTerpakai.add(nama.toLowerCase())) // add() false jika sudah ada -> nama tidak unik
            throw new IllegalArgumentException("Nama item harus unik: " + nama);
        if (usiaMin > usiaMax) throw new IllegalArgumentException("Rentang usia tidak valid"); // [AUDIT] logika usia
        if (kategori == null) throw new IllegalArgumentException("Item wajib punya kategori"); // wajib 1 kategori
        this.nama = nama; this.bahan = bahan; this.usiaMin = usiaMin; this.usiaMax = usiaMax; // simpan data
        this.deskripsi = deskripsi; this.kategori = kategori; // simpan data
    }

    void tambahBarang(Barang b) { daftarBarang.add(b); } // dipanggil constructor Barang

    public String getNama() { return nama; }           // getter nama
    public Kategori getKategori() { return kategori; } // getter kategori
    public List<Barang> getDaftarBarang() { return new ArrayList<>(daftarBarang); } // salinan list

    @Override
    public String toString() { // tampilan item
        return nama + " [" + bahan + ", usia " + usiaMin + "-" + usiaMax + " th, " + kategori.getJalur() + "]";
    }
}
