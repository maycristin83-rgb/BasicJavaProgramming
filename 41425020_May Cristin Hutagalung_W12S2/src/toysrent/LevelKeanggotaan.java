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
import java.util.List;      // tipe list

public class LevelKeanggotaan { // Bronze / Silver / Gold
    private static final List<LevelKeanggotaan> daftar = new ArrayList<>(); // master data level (disimpan di sistem)

    private final String nama;      // nama level
    private int minimumPoin;        // minimum poin; tidak final karena bisa diubah manajemen
    private final String deskripsi; // deskripsi level

    public LevelKeanggotaan(String nama, int minimumPoin, String deskripsi) { // constructor
        this.nama = nama; this.minimumPoin = minimumPoin; this.deskripsi = deskripsi; // simpan data
    }

    public static void inisialisasi() { // isi data level awal
        daftar.clear(); // kosongkan dulu agar tidak dobel
        daftar.add(new LevelKeanggotaan("Bronze", 0, "Level awal"));      // poin 0
        daftar.add(new LevelKeanggotaan("Silver", 100, "Anggota aktif")); // poin 100 (bebas, sesuai soal)
        daftar.add(new LevelKeanggotaan("Gold", 300, "Anggota setia"));   // poin 300
    }

    public static LevelKeanggotaan getLevel(String nama) { // cari level berdasarkan nama
        for (LevelKeanggotaan l : daftar) if (l.nama.equalsIgnoreCase(nama)) return l; // ketemu -> kembalikan
        throw new IllegalArgumentException("Level tidak ada: " + nama); // tidak ada -> error jelas
    }

    public static LevelKeanggotaan tentukanLevel(int poin) { // tentukan level dari jumlah poin
        LevelKeanggotaan hasil = daftar.get(0); // mulai dari level terendah
        for (LevelKeanggotaan l : daftar) if (poin >= l.minimumPoin) hasil = l; // naik jika poin cukup
        return hasil; // level tertinggi yang terpenuhi
    }

    public String getNama() { return nama; }                     // getter nama
    public int getMinimumPoin() { return minimumPoin; }          // getter minimum poin
    public void setMinimumPoin(int m) { this.minimumPoin = m; }  // manajemen boleh memperbarui
    public String getDeskripsi() { return deskripsi; }           // getter deskripsi

    @Override
    public String toString() { return nama; } // tampil sebagai nama level
}