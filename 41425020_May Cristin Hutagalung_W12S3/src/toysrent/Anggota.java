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
import java.util.ArrayList; // implementasi list
import java.util.List;      // tipe list

public class Anggota extends Pengguna { // Anggota turunan Pengguna
    private int poin = 0;                                   // jumlah poin disimpan di sistem (soal)
    private LevelKeanggotaan level = LevelKeanggotaan.tentukanLevel(0); // level awal sesuai poin 0
    private final List<Alamat> daftarAlamat = new ArrayList<>();        // satu anggota boleh banyak alamat
    private final List<Pemesanan> riwayatPemesanan = new ArrayList<>(); // dipakai untuk validasi review

    public Anggota(String nama, String email, LocalDate lahir, String ktp, String telp) { // constructor
        super(nama, email, lahir, ktp, telp); // data dasar diurus induk
    }

    @Override
    public String getPeran() { return "Anggota"; } // override (POLYMORPHISM)

    public void tambahAlamat(Alamat a) { // tambah alamat baru
        for (Alamat x : daftarAlamat)    // cek semua alamat yang sudah ada
            if (x.getNama().equalsIgnoreCase(a.getNama())) // nama alamat harus unik (soal)
                throw new IllegalArgumentException("Nama alamat sudah dipakai: " + a.getNama());
        daftarAlamat.add(a); // aman -> simpan
    }

    public void tambahPoin(int tambahan) { // tambah poin lalu perbarui level
        if (tambahan < 0) throw new IllegalArgumentException("Poin tambahan tidak boleh negatif"); // [AUDIT] validasi
        poin += tambahan; // tambahkan poin
        LevelKeanggotaan baru = LevelKeanggotaan.tentukanLevel(poin); // hitung level sesuai minimum poin
        if (baru != level) { // jika level berubah
            System.out.println("   >> " + getNamaLengkap() + " naik level: " + level + " -> " + baru); // tampilkan info
            level = baru;    // simpan level baru
        }
    }

    void catatPemesanan(Pemesanan p) { riwayatPemesanan.add(p); } // dipanggil Pemesanan agar riwayat terisi

    public boolean pernahAtauSedangMenyewa(Barang b) { // syarat review dari soal
        for (Pemesanan p : riwayatPemesanan)           // telusuri semua pemesanan anggota
            for (BarangPesanan bp : p.getDaftarBarang()) { // telusuri barang di tiap pemesanan
                String s = bp.getStatus().getNama();   // ambil nama status barang pesanan
                if (bp.getBarang() == b && (s.equals("Dalam Masa Sewa") || s.equals("Sudah Dikembalikan")))
                    return true; // barang sama dan sedang/pernah disewa -> boleh review
            }
        return false; // tidak pernah menyewa -> tidak boleh review
    }

    public int getPoin() { return poin; }              // getter poin
    public LevelKeanggotaan getLevel() { return level; } // getter level
    public List<Alamat> getDaftarAlamat() { return new ArrayList<>(daftarAlamat); } // salinan list alamat
    public List<Pemesanan> getRiwayatPemesanan() { return new ArrayList<>(riwayatPemesanan); } // salinan riwayat
}