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

import java.time.LocalDate; // tipe tanggal lahir

public class Admin extends Pengguna { // Admin adalah turunan Pengguna (INHERITANCE)
    public Admin(String nama, String email, LocalDate lahir, String ktp, String telp) { // constructor
        super(nama, email, lahir, ktp, telp); // teruskan data ke constructor induk
    }

    @Override
    public String getPeran() { return "Admin"; } // override method abstract (POLYMORPHISM)

    public void konfirmasiPemesanan(Pemesanan p) { // admin mengecek ketersediaan barang
        for (BarangPesanan bp : p.getDaftarBarang()) { // periksa setiap barang dalam pesanan
            if (!bp.getBarang().isTersedia()) {        // jika ada barang tidak tersedia
                kirimChat(p.getPemesan(), "Barang #" + bp.getBarang().getId() // admin info lewat chat (sesuai soal)
                        + " (" + bp.getBarang().getItem().getNama() + ") sedang tidak tersedia.");
                return; // hentikan konfirmasi; anggota memutuskan batal/menunggu
            }
        }
        p.ubahStatus("Menunggu Pembayaran"); // semua tersedia -> status lanjut
        kirimChat(p.getPemesan(), "Pemesanan #" + p.getId() + " dikonfirmasi, silakan bayar."); // beri tahu anggota
    }
}