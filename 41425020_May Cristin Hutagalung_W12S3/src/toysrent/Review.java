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

public class Review { // review atas sebuah barang
    private final Anggota anggota;   // pemberi review
    private final Barang barang;     // barang yang direview
    private final String deskripsi;  // isi review
    private final LocalDate tanggal = LocalDate.now(); // tanggal review dicatat otomatis

    public Review(Anggota anggota, Barang barang, String deskripsi) { // constructor
        if (!anggota.pernahAtauSedangMenyewa(barang)) // aturan soal: hanya yang sedang/pernah menyewa
            throw new IllegalStateException(anggota.getNamaLengkap()
                    + " belum pernah menyewa Barang#" + barang.getId() + ", tidak boleh mereview");
        this.anggota = anggota; this.barang = barang; this.deskripsi = deskripsi; // simpan data
    }

    @Override
    public String toString() { // tampilan review
        return "Review Barang#" + barang.getId() + " oleh " + anggota.getNamaLengkap()
                + " (" + tanggal + "): " + deskripsi;
    }
}