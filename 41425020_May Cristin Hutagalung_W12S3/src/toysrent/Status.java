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


import java.util.LinkedHashMap; // map yang menjaga urutan input
import java.util.Map;           // tipe map

public class Status { // master data status (nama + deskripsi)
    private static final Map<String, Status> statusPemesanan = new LinkedHashMap<>(); // status untuk pemesanan
    private static final Map<String, Status> statusBarang = new LinkedHashMap<>();    // status untuk barang pesanan

    private final String nama;      // nama status
    private final String deskripsi; // deskripsi status

    public Status(String nama, String deskripsi) { this.nama = nama; this.deskripsi = deskripsi; } // constructor

    public static void inisialisasi() { // isi master data status
        statusPemesanan.clear(); statusBarang.clear(); // kosongkan dulu
        String[][] sp = {{"Sedang Dikonfirmasi", "Menunggu cek admin"}, // 7 status pemesanan sesuai soal
            {"Menunggu Pembayaran", "Sudah dikonfirmasi"}, {"Sedang Disiapkan", "Barang disiapkan"},
            {"Sedang Dikirim", "Dalam pengiriman"}, {"Dalam Masa Sewa", "Barang di tangan penyewa"},
            {"Sudah Dikembalikan", "Semua barang kembali"}, {"Batal", "Pemesanan dibatalkan"}};
        for (String[] s : sp) statusPemesanan.put(s[0], new Status(s[0], s[1])); // masukkan ke map
        String[][] sb = {{"Sedang Dikonfirmasi", "Dicek admin"}, {"Sedang Disiapkan", "Disiapkan"}, // 6 status barang (tanpa "Menunggu Pembayaran")
            {"Sedang Dikirim", "Dikirim"}, {"Dalam Masa Sewa", "Sedang disewa"},
            {"Sudah Dikembalikan", "Sudah kembali"}, {"Batal", "Dibatalkan"}};
        for (String[] s : sb) statusBarang.put(s[0], new Status(s[0], s[1])); // masukkan ke map
    }

    public static Status getStatusPemesanan(String nama) { // ambil status pemesanan
        Status s = statusPemesanan.get(nama); // cari di map
        if (s == null) throw new IllegalArgumentException("Status pemesanan tidak dikenal: " + nama); // nama salah -> error
        return s; // kembalikan status
    }
    public static Status getStatusBarang(String nama) { // ambil status barang pesanan
        Status s = statusBarang.get(nama); // cari di map
        if (s == null) throw new IllegalArgumentException("Status barang tidak dikenal: " + nama); // nama salah -> error
        return s; // kembalikan status
    }

    public String getNama() { return nama; }           // getter nama
    public String getDeskripsi() { return deskripsi; } // getter deskripsi
    @Override
    public String toString() { return nama; }          // tampil sebagai nama
}