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

import java.util.HashMap; // implementasi map
import java.util.Map;     // tipe map

public class Barang { // satu unit fisik dari sebuah Item
    private static int counterId = 0; // static: dipakai bersama -> ID urut otomatis
    private final int id;             // ID barang (otomatis)
    private final String warna;       // warna
    private final int lamaPenggunaanBulan; // lama penggunaan
    private final String kondisi;     // kondisi
    private final String urlFoto;     // URL foto
    private final Item item;          // item induk
    private final Anggota pemilik;    // anggota yang menitipkan (penerima royalti)
    private boolean tersedia = true;  // status ketersediaan
    private final Map<String, Double> royaltiPerLevel = new HashMap<>(); // % royalti per level (kunci: nama level)
    private final Map<String, Long> hargaPerLevel = new HashMap<>();     // harga sewa/pekan per level

    // Constructor
    public Barang(Item item, Anggota pemilik, String warna, int lamaPenggunaanBulan,
                  String kondisi, String urlFoto) { 
        this.id = ++counterId; // naikkan counter lalu pakai sebagai ID
        this.item = item; this.pemilik = pemilik; this.warna = warna; // simpan data
        this.lamaPenggunaanBulan = lamaPenggunaanBulan; this.kondisi = kondisi; this.urlFoto = urlFoto;
        item.tambahBarang(this); // daftarkan barang ke itemnya
    }

    // Method untuk mengatur tarif
    public void setTarif(LevelKeanggotaan level, double persenRoyalti, long hargaSewaPerPekan) { 
        if (persenRoyalti < 0 || persenRoyalti > 100) throw new IllegalArgumentException("Royalti 0-100%"); 
        if (hargaSewaPerPekan < 0) throw new IllegalArgumentException("Harga tidak boleh negatif");         
        royaltiPerLevel.put(level.getNama(), persenRoyalti); // simpan royalti
        hargaPerLevel.put(level.getNama(), hargaSewaPerPekan); // simpan harga
    }

    // Mengambil persentase royalti
    public double getPersenRoyalti(LevelKeanggotaan level) { 
        Double r = royaltiPerLevel.get(level.getNama()); // cari di map
        if (r == null) throw new IllegalStateException("Tarif level " + level + " belum diatur untuk barang #" + id); 
        return r; // kembalikan nilai
    }

    // Mengambil harga sewa per pekan
    public long getHargaSewaPerPekan(LevelKeanggotaan level) { 
        Long h = hargaPerLevel.get(level.getNama()); // cari di map
        if (h == null) throw new IllegalStateException("Tarif level " + level + " belum diatur untuk barang #" + id); 
        return h; // kembalikan nilai
    }

    // --- METHOD GETTER BAWAAN ---
    public int getId() { return id; }                  // getter ID
    public Item getItem() { return item; }             // getter item
    public Anggota getPemilik() { return pemilik; }    // getter pemilik
    public boolean isTersedia() { return tersedia; }   // cek tersedia
    public void setTersedia(boolean t) { this.tersedia = t; } // ubah ketersediaan

    // --- METHOD TAMBAHAN UNTUK KEBUTUHAN I/O STREAM (FILE HANDLER) ---
    
    // Menambahkan getter untuk kondisi
    public String getKondisi() {
        return this.kondisi; // Mengembalikan nilai kondisi barang
    }

    // Menambahkan getter untuk nama barang (diambil dari objek Item)
    public String getNama() {
        return this.item.getNama(); // Mengambil nama dari class Item
    }

    // Menambahkan getter untuk harga sewa (diambil dari level pertama sebagai default untuk cetak file)
    public long getHargaSewa() {
        // Karena harga berbeda tiap level, kita ambil harga pertama yang tersedia di map sebagai sampel
        if (hargaPerLevel.isEmpty()) return 0; // Jika belum di set, kembalikan 0
        return hargaPerLevel.values().iterator().next(); // Mengambil nilai harga pertama
    }

    @Override
    public String toString() { // tampilan barang
        return "Barang#" + id + " " + item.getNama() + " (" + warna + ", " + kondisi + ")";
    }
}