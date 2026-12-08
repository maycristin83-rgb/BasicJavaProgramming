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

    public Barang(Item item, Anggota pemilik, String warna, int lamaPenggunaanBulan,
                  String kondisi, String urlFoto) { // constructor
        this.id = ++counterId; // naikkan counter lalu pakai sebagai ID
        this.item = item; this.pemilik = pemilik; this.warna = warna; // simpan data
        this.lamaPenggunaanBulan = lamaPenggunaanBulan; this.kondisi = kondisi; this.urlFoto = urlFoto;
        item.tambahBarang(this); // daftarkan barang ke itemnya
    }

    public void setTarif(LevelKeanggotaan level, double persenRoyalti, long hargaSewaPerPekan) { // atur tarif satu level
        if (persenRoyalti < 0 || persenRoyalti > 100) throw new IllegalArgumentException("Royalti 0-100%"); // [AUDIT]
        if (hargaSewaPerPekan < 0) throw new IllegalArgumentException("Harga tidak boleh negatif");         // [AUDIT]
        royaltiPerLevel.put(level.getNama(), persenRoyalti); // simpan royalti
        hargaPerLevel.put(level.getNama(), hargaSewaPerPekan); // simpan harga
    }

    public double getPersenRoyalti(LevelKeanggotaan level) { // ambil royalti suatu level
        Double r = royaltiPerLevel.get(level.getNama()); // cari di map
        if (r == null) throw new IllegalStateException("Tarif level " + level + " belum diatur untuk barang #" + id); // [AUDIT] cegah NullPointer
        return r; // kembalikan nilai
    }

    public long getHargaSewaPerPekan(LevelKeanggotaan level) { // ambil harga suatu level
        Long h = hargaPerLevel.get(level.getNama()); // cari di map
        if (h == null) throw new IllegalStateException("Tarif level " + level + " belum diatur untuk barang #" + id); // [AUDIT]
        return h; // kembalikan nilai
    }

    public int getId() { return id; }                  // getter ID
    public Item getItem() { return item; }             // getter item
    public Anggota getPemilik() { return pemilik; }    // getter pemilik
    public boolean isTersedia() { return tersedia; }   // cek tersedia
    public void setTersedia(boolean t) { this.tersedia = t; } // ubah ketersediaan

    @Override
    public String toString() { // tampilan barang
        return "Barang#" + id + " " + item.getNama() + " (" + warna + ", " + kondisi + ")";
    }
}
