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


import java.time.LocalDate;  // tipe tanggal lahir
import java.util.ArrayList;  // implementasi list
import java.util.List;       // tipe list

// ABSTRACT CLASS: induk Anggota & Admin (INHERITANCE). Tidak bisa di-new langsung.
public abstract class Pengguna implements Chattable { // implements interface -> wajib punya kirimChat & lihatRiwayat
    private final String namaLengkap;   // data pengguna sesuai soal (private = ENCAPSULATION)
    private final String email;         // alamat email
    private final LocalDate tanggalLahir; // tanggal lahir
    private final String noKtp;         // nomor KTP
    private final String noTelepon;     // nomor telepon
    private final List<Chat> riwayatChat = new ArrayList<>(); // semua chat milik pengguna ini

    protected Pengguna(String namaLengkap, String email, LocalDate tanggalLahir,
                       String noKtp, String noTelepon) { // constructor hanya untuk subclass (protected)
        if (namaLengkap == null || namaLengkap.isBlank()) // [AUDIT] nama wajib
            throw new IllegalArgumentException("Nama lengkap wajib diisi");
        if (email == null || !email.contains("@"))        // [AUDIT] validasi email sederhana
            throw new IllegalArgumentException("Email tidak valid");
        this.namaLengkap = namaLengkap;     // simpan nama
        this.email = email;                 // simpan email
        this.tanggalLahir = tanggalLahir;   // simpan tanggal lahir
        this.noKtp = noKtp;                 // simpan KTP
        this.noTelepon = noTelepon;         // simpan telepon
    }

    public abstract String getPeran(); // POLYMORPHISM: tiap subclass wajib menjawab peran berbeda

    @Override
    public Chat kirimChat(Pengguna tujuan, String isi) { // implementasi method interface
        Chat c = new Chat(this, tujuan, isi); // buat objek chat (pengirim = objek ini)
        this.riwayatChat.add(c);              // simpan di riwayat pengirim
        tujuan.riwayatChat.add(c);            // simpan juga di riwayat penerima
        return c;                             // kembalikan chat yang dibuat
    }

    @Override
    public List<Chat> lihatRiwayat() {        // implementasi method interface
        return new ArrayList<>(riwayatChat);  // kirim salinan agar list asli tidak bisa diubah dari luar
    }

    public String getNamaLengkap() { return namaLengkap; } // getter nama
    public String getEmail() { return email; }             // getter email
    public LocalDate getTanggalLahir() { return tanggalLahir; } // getter tgl lahir
    public String getNoKtp() { return noKtp; }             // getter KTP
    public String getNoTelepon() { return noTelepon; }     // getter telepon

    @Override
    public String toString() { return getPeran() + " " + namaLengkap; } // contoh polymorphism: peran bergantung subclass
}