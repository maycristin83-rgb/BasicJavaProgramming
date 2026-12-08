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

// Import library yang dibutuhkan
import java.time.LocalDate; // Digunakan untuk tipe data tanggal (LocalDate)
import java.util.ArrayList; // Digunakan untuk membuat objek List dinamis (ArrayList)
import java.util.List; // Digunakan untuk tipe data List

public class Main { // Class utama sebagai simulator jalannya program
    public static void main(String[] args) { // Method main, titik awal program dieksekusi
        
        // 1. Inisialisasi master data level dan status
        LevelKeanggotaan.inisialisasi(); // Mengisi data level keanggotaan (Bronze, Silver, Gold) ke sistem
        Status.inisialisasi(); // Mengisi data status pemesanan (Dikonfirmasi, Dikirim, dll) ke sistem

        // 2. Buat pengguna (Objek dari class Admin dan Anggota)
        Admin admin = new Admin("Sari Admin", "sari@toysrent.id", LocalDate.of(1995, 3, 1), "1271000001", "0811111"); // Membuat objek admin baru
        Anggota budi = new Anggota("Budi Santoso", "budi@mail.com", LocalDate.of(1998, 5, 10), "1271000002", "0822222"); // Membuat objek anggota bernama Budi
        Anggota ani = new Anggota("Ani Lestari", "ani@mail.com", LocalDate.of(1999, 8, 20), "1271000003", "0833333"); // Membuat objek anggota bernama Ani
        budi.tambahAlamat(new Alamat("rumah", "Jl. Merdeka", "12", "Medan", "20111"));   // Menambahkan alamat pertama untuk Budi
        budi.tambahAlamat(new Alamat("kosan", "Jl. Setia Budi", "7", "Medan", "20132")); // Menambahkan alamat kedua untuk Budi

        // 3. Kategori hierarki & item
        Kategori motorikKasar = new Kategori("Motorik Kasar");                  // Membuat kategori utama (level 1)
        Kategori rumahRumahan = new Kategori("Rumah-Rumahan", motorikKasar);    // Membuat subkategori (level 2) di bawah Motorik Kasar
        Kategori rumahKayu = new Kategori("Rumah Kayu", rumahRumahan);          // Membuat subkategori (level 3) di bawah Rumah-Rumahan
        Kategori stroller = new Kategori("Stroller");                           // Membuat kategori utama (level 1) lainnya
        System.out.println("Kategori: " + rumahKayu.getJalur() + " -> level " + rumahKayu.getLevel()); // Mencetak hierarki kategori ke console

        // Membuat objek Item
        Item itemRumah = new Item("Rumah Kayu Mini", "Kayu", 2, 6, "Rumah mainan dari kayu", rumahKayu); // Membuat item mainan rumah
        Item itemStroller = new Item("Stroller Lipat X", "Aluminium", 0, 3, "Stroller ringan", stroller); // Membuat item stroller

        // 4. Barang titipan Ani + tarif per level
        Barang b1 = new Barang(itemRumah, ani, "Cokelat", 6, "Baik", "http://foto/1.jpg"); // Membuat barang fisik pertama (milik Ani)
        Barang b2 = new Barang(itemStroller, ani, "Biru", 12, "Cukup", "http://foto/2.jpg"); // Membuat barang fisik kedua (milik Ani)
        
        // Perulangan untuk mengatur tarif sewa setiap barang
        for (Barang b : new Barang[]{b1, b2}) { 
            b.setTarif(LevelKeanggotaan.getLevel("Bronze"), 5, 20000);  // Mengatur tarif untuk level Bronze
            b.setTarif(LevelKeanggotaan.getLevel("Silver"), 10, 15000); // Mengatur tarif untuk level Silver
            b.setTarif(LevelKeanggotaan.getLevel("Gold"), 15, 10000);   // Mengatur tarif untuk level Gold
        }
        System.out.println("Item: " + itemRumah); // Mencetak info item ke console

        // 5. Pemesanan 2 barang dengan lama sewa berbeda
        Pemesanan p = new Pemesanan(budi, budi.getDaftarAlamat().get(0)); // Budi membuat pesanan baru, dikirim ke alamat "rumah"
        BarangPesanan bp1 = p.tambahBarang(b1, 4); // Memasukkan barang 1 ke pesanan, lama sewa 4 pekan
        BarangPesanan bp2 = p.tambahBarang(b2, 8); // Memasukkan barang 2 ke pesanan, lama sewa 8 pekan
        System.out.println("\nPemesanan #" + p.getId() + " status: " + p.getStatus() // Mencetak detail pesanan
                + ", kuantitas " + p.getKuantitas() + ", harga sewa Rp" + p.getTotalHargaSewa());

        // 6. Admin melakukan konfirmasi
        admin.konfirmasiPemesanan(p); // Admin mengecek ketersediaan dan mengubah status pesanan
        System.out.println("Setelah konfirmasi: " + p.getStatus()); // Mencetak status setelah dikonfirmasi
        p.ubahStatus("Sedang Disiapkan"); // Mengubah status pesanan menjadi "Sedang Disiapkan"

        // 7. Simulasi Pengiriman BERTAHAP
        List<BarangPesanan> tahap1 = new ArrayList<>(); tahap1.add(bp1); // Membuat list untuk pengiriman tahap pertama (barang 1)
        List<BarangPesanan> tahap2 = new ArrayList<>(); tahap2.add(bp2); // Membuat list untuk pengiriman tahap kedua (barang 2)
        Logistik krm1 = new Pengiriman(p, Logistik.ALAMAT, LocalDate.of(2026, 12, 1), tahap1); // Pengiriman tahap 1 (diantar ke alamat)
        Logistik krm2 = new Pengiriman(p, Logistik.GUDANG, LocalDate.of(2026, 12, 8), tahap2); // Pengiriman tahap 2 (ambil di gudang)
        p.ubahStatus("Dalam Masa Sewa"); // Mengubah status pesanan karena barang sudah sampai di tangan penyewa
        System.out.println("\nTanggal kembali barang1: " + bp1.getTanggalKembali() // Mencetak tanggal kembali barang 1
                + ", barang2: " + bp2.getTanggalKembali()); // Mencetak tanggal kembali barang 2

        // 8. Fitur Review
        System.out.println("\n" + new Review(budi, b1, "Kokoh dan anak saya suka!")); // Budi (sedang menyewa) memberikan review
        try { // Blok try untuk menguji penolakan review
            new Review(ani, b1, "Mencoba review tanpa menyewa"); // Ani mencoba review padahal tidak menyewa
        } catch (IllegalStateException e) { // Menangkap error yang sengaja dimunculkan sistem
            System.out.println("Review ditolak (benar): " + e.getMessage()); // Mencetak pesan penolakan
        }

        // 9. Simulasi Pengembalian bertahap
        Logistik kmb1 = new Pengembalian(p, Logistik.ALAMAT, tahap1); // Pengembalian tahap 1 (dijemput di alamat)
        Logistik kmb2 = new Pengembalian(p, Logistik.GUDANG, tahap2); // Pengembalian tahap 2 (diantar ke gudang)
        p.periksaSelesai(); // Memeriksa apakah semua barang sudah kembali, jika iya poin akan bertambah

        // 10. POLYMORPHISM pada Logistik
        System.out.println("\nDaftar logistik:"); // Mencetak header
        for (Logistik l : p.getDaftarLogistik()) System.out.println(" - " + l); // Mencetak semua logistik (Pengiriman & Pengembalian) dalam satu list
        System.out.println("Total ongkos: Rp" + p.getTotalOngkos()); // Mencetak total ongkos
        System.out.println("Status akhir: " + p.getStatus()); // Mencetak status akhir pesanan
        System.out.println("Poin Budi: " + budi.getPoin() + ", level: " + budi.getLevel()); // Mencetak poin dan level Budi
        System.out.println("Royalti pemilik (Ani) barang1: Rp" + bp1.getRoyalti()); // Mencetak total royalti yang didapat Ani

        // 11. Simulasi Chat (menggunakan interface)
        budi.kirimChat(admin, "Terima kasih, barangnya bagus."); // Budi mengirim pesan ke admin
        System.out.println("\nRiwayat chat Budi:"); // Mencetak header
        for (Chat c : budi.lihatRiwayat()) System.out.println(" " + c); // Menampilkan riwayat chat Budi
        
        // Menunjukkan polymorphism getPeran() pada array bertipe induk (Pengguna)
        Pengguna[] semua = {admin, budi, ani}; 
        System.out.println("\nPeran pengguna:"); // Mencetak header
        for (Pengguna u : semua) System.out.println(" - " + u.getNamaLengkap() + " = " + u.getPeran()); // Mencetak peran masing-masing

        // 12. Uji validasi nama item unik
        try { // Blok try untuk menguji nama item duplikat
            new Item("Rumah Kayu Mini", "Kayu", 1, 2, "dup", rumahKayu); // Membuat item dengan nama yang sudah ada
        } catch (IllegalArgumentException e) { // Menangkap error jika nama duplikat
            System.out.println("\nValidasi item unik OK: " + e.getMessage()); // Mencetak pesan bahwa validasi berhasil
        }
        
        // =====================================================================
        // BAGIAN TAMBAHAN SESI 3: EXCEPTION HANDLING, I/O STREAM, MULTITHREADING
        // =====================================================================
        System.out.println("\n=======================================================");
        System.out.println("=== PENGUJIAN FITUR TAMBAHAN (MINGGU 12 SESI 3)     ===");
        System.out.println("=======================================================");

        // A. SIMULASI EXCEPTION HANDLING (Custom Exception)
        System.out.println("\n[A] Menguji Exception Handling:");
        try { // Blok try mencoba menjalankan kode yang mungkin error
            // Melempar custom exception yang sudah kita buat (ToysRentException)
            throw new ToysRentException("Stok mainan 'Mahkota Princess' sedang kosong!"); 
        } catch (ToysRentException e) { // Blok catch menangkap custom exception
            // Mencetak pesan error ke console
            System.out.println("Error tertangkap: " + e.getMessage()); 
        }

        // B. SIMULASI MULTITHREADING (Proses Pengiriman berjalan di background)
        System.out.println("\n[B] Menguji Multithreading (Pengiriman Paralel):");
        // Membuat objek Runnable untuk pengiriman 1
        ProsesPengiriman kirim1 = new ProsesPengiriman("RESI-001", "Medan"); 
        // Membuat objek Runnable untuk pengiriman 2
        ProsesPengiriman kirim2 = new ProsesPengiriman("RESI-002", "Jakarta"); 
        
        // Membungkus objek Runnable ke dalam kelas Thread
        Thread t1 = new Thread(kirim1); 
        Thread t2 = new Thread(kirim2); 
        
        // Memulai jalannya thread (berjalan bersamaan/paralel)
        t1.start(); 
        t2.start(); 

        // C. SIMULASI I/O STREAM (Menyimpan data ke file dan membacanya)
        System.out.println("\n[C] Menguji I/O Stream (Simpan & Baca File):");
        
        // Menampung semua barang yang ada ke dalam list untuk disimpan
        List<Barang> listBarangSimpan = new ArrayList<>();
        listBarangSimpan.add(b1); // Menambahkan b1 ke list
        listBarangSimpan.add(b2); // Menambahkan b2 ke list
        
        // Memanggil method untuk menyimpan list ke file .txt
        FileHandler.simpanBarang(listBarangSimpan); 
        
        // Memanggil method untuk membaca file .txt dan mencetaknya ke console
        FileHandler.bacaBarang(); 
        
    }
}