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

import java.util.List; // import List untuk tipe daftar chat

// INTERFACE: kontrak untuk objek yang bisa chat (syarat soal: abstract class/interface)
public interface Chattable {
    Chat kirimChat(Pengguna tujuan, String isi); // method wajib: kirim pesan ke pengguna lain
    List<Chat> lihatRiwayat();                   // method wajib: lihat history pesan
}
