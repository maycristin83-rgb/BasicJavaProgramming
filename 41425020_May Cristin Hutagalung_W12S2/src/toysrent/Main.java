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
import java.util.ArrayList; // implementasi list
import java.util.List;      // tipe list

public class Main { // class simulator
    public static void main(String[] args) { // titik awal program
        LevelKeanggotaan.inisialisasi(); Status.inisialisasi(); // 1. isi master data level & status

        // 2. Buat pengguna
        Admin admin = new Admin("Sari Admin", "sari@toysrent.id", LocalDate.of(1995, 3, 1), "1271000001", "0811111");
        Anggota budi = new Anggota("Budi Santoso", "budi@mail.com", LocalDate.of(1998, 5, 10), "1271000002", "0822222");
        Anggota ani = new Anggota("Ani Lestari", "ani@mail.com", LocalDate.of(1999, 8, 20), "1271000003", "0833333");
        budi.tambahAlamat(new Alamat("rumah", "Jl. Merdeka", "12", "Medan", "20111"));   // alamat 1 Budi
        budi.tambahAlamat(new Alamat("kosan", "Jl. Setia Budi", "7", "Medan", "20132")); // alamat 2 Budi

        // 3. Kategori hierarki & item
        Kategori motorikKasar = new Kategori("Motorik Kasar");                  // level 1
        Kategori rumahRumahan = new Kategori("Rumah-Rumahan", motorikKasar);    // level 2
        Kategori rumahKayu = new Kategori("Rumah Kayu", rumahRumahan);          // level 3
        Kategori stroller = new Kategori("Stroller");                           // level 1
        System.out.println("Kategori: " + rumahKayu.getJalur() + " -> level " + rumahKayu.getLevel()); // cetak hierarki

        Item itemRumah = new Item("Rumah Kayu Mini", "Kayu", 2, 6, "Rumah mainan dari kayu", rumahKayu);
        Item itemStroller = new Item("Stroller Lipat X", "Aluminium", 0, 3, "Stroller ringan", stroller);

        // 4. Barang titipan Ani + tarif per level (contoh soal: 5%/20rb, 10%/15rb, 15%/10rb)
        Barang b1 = new Barang(itemRumah, ani, "Cokelat", 6, "Baik", "http://foto/1.jpg");
        Barang b2 = new Barang(itemStroller, ani, "Biru", 12, "Cukup", "http://foto/2.jpg");
        for (Barang b : new Barang[]{b1, b2}) { // atur tarif untuk kedua barang
            b.setTarif(LevelKeanggotaan.getLevel("Bronze"), 5, 20000);  // Bronze
            b.setTarif(LevelKeanggotaan.getLevel("Silver"), 10, 15000); // Silver
            b.setTarif(LevelKeanggotaan.getLevel("Gold"), 15, 10000);   // Gold
        }
        System.out.println("Item: " + itemRumah); // cetak item

        // 5. Pemesanan 2 barang, lama sewa berbeda (4 dan 8 pekan)
        Pemesanan p = new Pemesanan(budi, budi.getDaftarAlamat().get(0)); // tujuan: alamat "rumah"
        BarangPesanan bp1 = p.tambahBarang(b1, 4); // barang 1, 4 pekan
        BarangPesanan bp2 = p.tambahBarang(b2, 8); // barang 2, 8 pekan
        System.out.println("\nPemesanan #" + p.getId() + " status: " + p.getStatus()
                + ", kuantitas " + p.getKuantitas() + ", harga sewa Rp" + p.getTotalHargaSewa());

        // 6. Admin konfirmasi
        admin.konfirmasiPemesanan(p); // cek ketersediaan lalu ubah status
        System.out.println("Setelah konfirmasi: " + p.getStatus());
        p.ubahStatus("Sedang Disiapkan"); // barang disiapkan

        // 7. Pengiriman BERTAHAP
        List<BarangPesanan> tahap1 = new ArrayList<>(); tahap1.add(bp1); // kiriman pertama: barang 1
        List<BarangPesanan> tahap2 = new ArrayList<>(); tahap2.add(bp2); // kiriman kedua: barang 2
        Logistik krm1 = new Pengiriman(p, Logistik.ALAMAT, LocalDate.of(2026, 12, 1), tahap1); // diantar ke alamat
        Logistik krm2 = new Pengiriman(p, Logistik.GUDANG, LocalDate.of(2026, 12, 8), tahap2); // ambil di gudang
        p.ubahStatus("Dalam Masa Sewa"); // semua barang sudah di tangan penyewa
        System.out.println("\nTanggal kembali barang1: " + bp1.getTanggalKembali()
                + ", barang2: " + bp2.getTanggalKembali()); // tanggal kembali beda tiap barang

        // 8. Review
        System.out.println("\n" + new Review(budi, b1, "Kokoh dan anak saya suka!")); // Budi sedang menyewa -> boleh
        try {
            new Review(ani, b1, "Mencoba review tanpa menyewa"); // Ani tidak menyewa -> harus ditolak
        } catch (IllegalStateException e) { // tangkap penolakan
            System.out.println("Review ditolak (benar): " + e.getMessage());
        }

        // 9. Pengembalian bertahap
        Logistik kmb1 = new Pengembalian(p, Logistik.ALAMAT, tahap1); // dijemput di alamat
        Logistik kmb2 = new Pengembalian(p, Logistik.GUDANG, tahap2); // diantar ke gudang
        p.periksaSelesai(); // semua kembali -> selesai, poin bertambah

        // 10. POLYMORPHISM pada Logistik
        System.out.println("\nDaftar logistik:");
        for (Logistik l : p.getDaftarLogistik()) System.out.println(" - " + l); // satu list, ongkos beda tiap jenis
        System.out.println("Total ongkos: Rp" + p.getTotalOngkos());
        System.out.println("Status akhir: " + p.getStatus());
        System.out.println("Poin Budi: " + budi.getPoin() + ", level: " + budi.getLevel());
        System.out.println("Royalti pemilik (Ani) barang1: Rp" + bp1.getRoyalti());

        // 11. Chat (interface) + polymorphism getPeran()
        budi.kirimChat(admin, "Terima kasih, barangnya bagus."); // kirim chat ke admin
        System.out.println("\nRiwayat chat Budi:");
        for (Chat c : budi.lihatRiwayat()) System.out.println(" " + c); // tampilkan riwayat
        Pengguna[] semua = {admin, budi, ani}; // array bertipe induk berisi subclass berbeda
        System.out.println("\nPeran pengguna:");
        for (Pengguna u : semua) System.out.println(" - " + u.getNamaLengkap() + " = " + u.getPeran()); // peran beda tiap objek

        // 12. Uji validasi nama item unik
        try { new Item("Rumah Kayu Mini", "Kayu", 1, 2, "dup", rumahKayu); } // nama sama -> harus gagal
        catch (IllegalArgumentException e) { System.out.println("\nValidasi item unik OK: " + e.getMessage()); }
    }
}
