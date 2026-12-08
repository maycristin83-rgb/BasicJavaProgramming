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

public class Alamat { // alamat milik anggota
    private final String nama;       // nama alamat (rumah/kosan/kantor), unik per anggota
    private final String jalan;      // jalan
    private final String nomorRumah; // nomor rumah
    private final String kota;       // kota
    private final String kodePos;    // kode pos

    public Alamat(String nama, String jalan, String nomorRumah, String kota, String kodePos) { // constructor
        this.nama = nama; this.jalan = jalan; this.nomorRumah = nomorRumah; // simpan data
        this.kota = kota; this.kodePos = kodePos;                           // simpan data
    }
    public String getNama() { return nama; } // getter nama (dipakai cek keunikan)

    @Override
    public String toString() { // tampilan alamat
        return nama + " (" + jalan + " No." + nomorRumah + ", " + kota + " " + kodePos + ")";
    }
}