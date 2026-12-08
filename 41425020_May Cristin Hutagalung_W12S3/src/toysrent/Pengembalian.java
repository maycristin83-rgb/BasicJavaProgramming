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

public class Pengembalian extends Logistik { // turunan Logistik
    private static final long ONGKOS_JEMPUT = 20000; // biaya jemput di alamat (angka bebas)

    public Pengembalian(Pemesanan p, String metode, List<BarangPesanan> isi) { // constructor
        super("KMB", p, metode, tanggalSama(isi), isi); // tanggal diambil dari tanggal kembali barang
        for (BarangPesanan bp : isi) bp.selesaiSewa();  // barang kembali -> masa sewa selesai
        p.tambahLogistik(this); // daftarkan ke pemesanan
    }

    private static LocalDate tanggalSama(List<BarangPesanan> isi) { // [AUDIT] semua barang harus jatuh tempo sama
        LocalDate t = isi.get(0).getTanggalKembali(); // tanggal barang pertama
        if (t == null) throw new IllegalStateException("Barang belum pernah dikirim"); // belum pernah disewa
        for (BarangPesanan bp : isi) // cek barang lain
            if (!t.equals(bp.getTanggalKembali()))
                throw new IllegalArgumentException("Tanggal kembali barang berbeda, pisahkan pengembalian");
        return t; // tanggal pengembalian
    }

    @Override
    public long hitungOngkos() { return getMetode().equals(GUDANG) ? 0 : ONGKOS_JEMPUT; } // beda dengan Pengiriman

    @Override
    public String getJenis() { return "Pengembalian"; } // nama jenis
}