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

import java.time.LocalDateTime; // tipe tanggal & waktu
import java.util.ArrayList;     // implementasi list
import java.util.List;          // tipe list

public class Pemesanan { // pemesanan sewa
    private static int counterId = 0; // counter ID otomatis
    private final int id;             // ID khusus (otomatis)
    private final LocalDateTime waktu = LocalDateTime.now(); // tanggal & waktu pemesanan
    private final Anggota pemesan;    // anggota yang memesan
    private final Alamat alamatTujuan; // alamat yang dipilih untuk pengiriman
    private Status status = Status.getStatusPemesanan("Sedang Dikonfirmasi"); // status awal
    private final List<BarangPesanan> daftarBarang = new ArrayList<>(); // banyak barang sekaligus
    private final List<Logistik> daftarLogistik = new ArrayList<>();    // pengiriman & pengembalian (banyak)

    public Pemesanan(Anggota pemesan, Alamat alamatTujuan) { // constructor
        if (!pemesan.getDaftarAlamat().contains(alamatTujuan)) // [AUDIT] alamat harus milik pemesan
            throw new IllegalArgumentException("Alamat bukan milik anggota ini");
        this.id = ++counterId;           // ID otomatis
        this.pemesan = pemesan;          // simpan pemesan
        this.alamatTujuan = alamatTujuan; // simpan alamat
        pemesan.catatPemesanan(this);    // masukkan ke riwayat anggota (dipakai validasi review)
    }

    public BarangPesanan tambahBarang(Barang b, int lamaSewaPekan) { // tambah barang ke pesanan
        BarangPesanan bp = new BarangPesanan(b, lamaSewaPekan, pemesan.getLevel()); // harga memakai level pemesan
        daftarBarang.add(bp); // simpan
        return bp;            // kembalikan agar bisa dipakai pemanggil
    }

    void tambahLogistik(Logistik l) { daftarLogistik.add(l); } // dipanggil Pengiriman/Pengembalian

    public void ubahStatus(String nama) { this.status = Status.getStatusPemesanan(nama); } // ubah status pemesanan

    public long getTotalHargaSewa() { // nominal harga sewa = jumlah harga tiap barang
        long total = 0; // penampung total
        for (BarangPesanan bp : daftarBarang) total += bp.getHargaSewa(); // jumlahkan
        return total;
    }

    public long getTotalOngkos() { // nominal ongkos = jumlah ongkos semua pengiriman & pengembalian
        long total = 0; // penampung total
        for (Logistik l : daftarLogistik) total += l.hitungOngkos(); // POLYMORPHISM: tiap objek hitung ongkosnya sendiri
        return total;
    }

    public void periksaSelesai() { // jika semua barang kembali -> pemesanan selesai
        int poinDidapat = 0; // penampung poin
        for (BarangPesanan bp : daftarBarang) { // cek tiap barang
            if (!bp.getStatus().getNama().equals("Sudah Dikembalikan")) return; // masih ada yang belum kembali
            poinDidapat += bp.getLamaSewaPekan() * 10; // asumsi saya: 10 poin per pekan sewa
        }
        ubahStatus("Sudah Dikembalikan"); // status pemesanan selesai
        pemesan.tambahPoin(poinDidapat);  // anggota dapat poin (level bisa naik)
    }

    public int getId() { return id; }                          // getter ID
    public Anggota getPemesan() { return pemesan; }            // getter pemesan
    public Alamat getAlamatTujuan() { return alamatTujuan; }   // getter alamat
    public Status getStatus() { return status; }               // getter status
    public int getKuantitas() { return daftarBarang.size(); }  // kuantitas = jumlah barang
    public LocalDateTime getWaktu() { return waktu; }          // getter waktu
    public List<BarangPesanan> getDaftarBarang() { return new ArrayList<>(daftarBarang); } // salinan
    public List<Logistik> getDaftarLogistik() { return new ArrayList<>(daftarLogistik); }   // salinan
}
