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
import java.util.List;      // tipe list

public class Pengiriman extends Logistik { // turunan Logistik (INHERITANCE)
    private static final long ONGKOS_ANTAR = 15000; // biaya antar ke alamat (angka bebas)

    public Pengiriman(Pemesanan p, String metode, LocalDate tanggal, List<BarangPesanan> isi) { // constructor
        super("KRM", p, metode, tanggal, isi); // teruskan ke induk, prefix resi "KRM"
        for (BarangPesanan bp : isi) bp.mulaiSewa(tanggal); // barang tiba -> masa sewa dimulai
        p.tambahLogistik(this); // daftarkan ke pemesanan (bisa lebih dari satu = bertahap)
    }

    @Override
    public long hitungOngkos() { return getMetode().equals(GUDANG) ? 0 : ONGKOS_ANTAR; } // gudang gratis, alamat berbiaya

    @Override
    public String getJenis() { return "Pengiriman"; } // nama jenis
}