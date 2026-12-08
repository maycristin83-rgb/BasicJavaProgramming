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

public class Kategori { // kategori berhierarki (induk -> sub)
    private final String nama;       // nama kategori
    private final int level;         // level kategori (1, 2, 3, ...)
    private final Kategori induk;    // kategori induk; null jika puncak
    private final List<Kategori> subKategori = new ArrayList<>(); // daftar anak

    public Kategori(String nama) { this(nama, null); } // kategori puncak: tanpa induk

    public Kategori(String nama, Kategori induk) { // subkategori
        this.nama = nama;   // simpan nama
        this.induk = induk; // simpan induk
        this.level = (induk == null) ? 1 : induk.level + 1; // level otomatis: puncak=1, anak = induk+1
        if (induk != null) induk.subKategori.add(this);     // daftarkan diri ke induk
    }

    public String getNama() { return nama; }       // getter nama
    public int getLevel() { return level; }        // getter level
    public Kategori getInduk() { return induk; }   // getter induk
    public List<Kategori> getSubKategori() { return new ArrayList<>(subKategori); } // salinan list anak

    public String getJalur() { // jalur lengkap dari puncak
        return (induk == null ? "" : induk.getJalur() + " > ") + nama; // rekursif ke induk
    }

    @Override
    public String toString() { return nama + " (level " + level + ")"; } // tampilan singkat
}