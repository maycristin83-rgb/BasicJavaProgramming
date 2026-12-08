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


import java.time.LocalDateTime; // untuk menyimpan tanggal & waktu chat

public class Chat { // satu pesan chat
    private final Pengguna pengirim;      // nama pengirim chat (soal)
    private final Pengguna penerima;      // tujuan pesan
    private final String konten;          // isi chat (soal)
    private final LocalDateTime waktu;    // tanggal & waktu chat (soal)

    public Chat(Pengguna pengirim, Pengguna penerima, String konten) { // constructor
        if (konten == null || konten.isBlank()) // [AUDIT] tolak isi kosong
            throw new IllegalArgumentException("Isi chat tidak boleh kosong"); // lempar error jelas
        this.pengirim = pengirim;         // simpan pengirim
        this.penerima = penerima;         // simpan penerima
        this.konten = konten;             // simpan isi
        this.waktu = LocalDateTime.now(); // waktu dicatat otomatis saat chat dibuat
    }

    public Pengguna getPengirim() { return pengirim; } // getter pengirim
    public Pengguna getPenerima() { return penerima; } // getter penerima
    public String getKonten() { return konten; }       // getter isi
    public LocalDateTime getWaktu() { return waktu; }  // getter waktu

    @Override
    public String toString() { // format tampilan chat
        return "[" + waktu.toLocalDate() + " " + waktu.toLocalTime().withNano(0) + "] " // tanggal + jam (tanpa nano)
                + pengirim.getNamaLengkap() + ": " + konten; // nama pengirim + isi
    }
}
