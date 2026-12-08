/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toko_jdbc;

/**
 *
 * @author MyBook Hype AMD
 */

/*
Nim	: 41425020
Nama	: May Cristin Hutagalung
Prodi	: DIV-Teknologi Rekayasa Perangkat Lunak
*/

import java.sql.*;                                  // mengambil class JDBC: Connection, PreparedStatement, ResultSet, SQLException
import java.util.Scanner;                           // mengambil class Scanner untuk membaca ketikan dari keyboard

public class JavaToPostgreSQL {                     // class utama, berisi program soal 1 sampai 5

    // Scanner dibuat sekali saja di level class. Jika tiap method membuat Scanner sendiri,
    // input yang diketik bisa terbaca oleh Scanner yang salah dan terlewat.
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {        // method pertama yang dijalankan saat program dimulai
        String pilihan;                             // tempat menyimpan menu yang diketik pengguna

        do {                                        // do-while: isi blok dijalankan dulu, lalu cek syarat di bawah
            System.out.println("\n========== MENU TOKO ==========");   // \n membuat satu baris kosong sebelum judul
            System.out.println("1. Cari barang berdasarkan kode");       // pilihan untuk soal no 1
            System.out.println("2. Cari barang berdasarkan nama");       // pilihan untuk soal no 2
            System.out.println("3. Tambah barang");                      // pilihan untuk soal no 3
            System.out.println("4. Ubah barang");                        // pilihan untuk soal no 4
            System.out.println("5. Hapus barang");                       // pilihan untuk soal no 5
            System.out.println("6. Tampilkan semua barang");             // tambahan, untuk melihat isi tabel setelah tambah/ubah/hapus
            System.out.println("0. Keluar");                             // pilihan untuk menghentikan program
            System.out.print("Pilih menu : ");                           // print (tanpa ln) agar kursor tetap satu baris dengan teks
            pilihan = input.nextLine();                                  // membaca satu baris ketikan sebagai teks

            try {                                   // semua error di dalam blok ini ditangkap oleh catch di bawah
                switch (pilihan) {                  // mencocokkan isi pilihan dengan setiap case
                    case "1":
                        cari_barang_kode();         // jika pilihan 1, jalankan soal no 1
                        break;                      // break supaya tidak lanjut ke case berikutnya
                    case "2":
                        cari_barang_nama();         // jika pilihan 2, jalankan soal no 2
                        break;
                    case "3":
                        tambah_barang();            // jika pilihan 3, jalankan soal no 3
                        break;
                    case "4":
                        ubah_barang();              // jika pilihan 4, jalankan soal no 4
                        break;
                    case "5":
                        hapus_barang();             // jika pilihan 5, jalankan soal no 5
                        break;
                    case "6":
                        tampil_semua();             // jika pilihan 6, tampilkan seluruh isi tabel
                        break;
                    case "0":
                        System.out.println("Program selesai.");   // pesan penutup saat pengguna keluar
                        break;
                    default:
                        System.out.println("Menu tidak valid.");  // dijalankan jika pilihan tidak cocok dengan case mana pun
                }
            } catch (Exception ex) {                // menangkap error database dan error salah ketik angka
                System.out.println("Terjadi kesalahan: " + ex.getMessage());   // menampilkan penyebab error, program tidak berhenti
            }
        } while (!pilihan.equals("0"));             // menu diulang terus selama pilihan bukan "0"
    }

    // ===== Method praktikum sebelumnya (tetap dipertahankan) =====
    static void tampil_barang() throws SQLException {   // throws SQLException: error SQL diteruskan ke yang memanggil
        String query = "SELECT * FROM barang";      // perintah SQL untuk mengambil semua kolom dan semua baris
        // Objek di dalam kurung try akan ditutup otomatis setelah selesai (try-with-resources)
        try (Connection conn = koneksiPostgres.getDBConnection();       // membuka koneksi ke database
             PreparedStatement stmt = conn.prepareStatement(query);     // menyiapkan perintah SQL
             ResultSet resultSet = stmt.executeQuery()) {               // menjalankan SELECT, hasilnya ditampung di resultSet

            int i = 0;                              // penghitung berapa barang yang ditampilkan
            System.out.println("========================================");
            System.out.println("DAFTAR BARANG");
            System.out.println("========================================");

            while (resultSet.next()) {              // next() pindah ke baris data berikutnya, bernilai false jika sudah habis
                System.out.println("Kode barang: " + resultSet.getString(1));   // angka 1 = kolom pertama (kode)
                System.out.println("Nama barang: " + resultSet.getString(2));   // kolom kedua (nama)
                System.out.println("Kategori   : " + resultSet.getString(3));   // kolom ketiga (kategori)
                System.out.println("Harga beli : " + resultSet.getString(4));   // kolom keempat (hargabeli)
                System.out.println("Harga jual : " + resultSet.getString(5));   // kolom kelima (hargajual)
                System.out.println("Stok       : " + resultSet.getString(6));   // kolom keenam (stok)
                System.out.println("----------------------------------------");
                i++;                                // setiap satu baris selesai dicetak, hitungan naik satu
            }
            System.out.println("Jumlah barang: " + i);   // total barang yang tampil
            System.out.println("========================================");
        } catch (SQLException exception) {
            System.out.println(exception);          // jika ada error database, tampilkan pesannya
        }
    }

    // ===== SOAL NO 1: cari barang berdasarkan kode =====
    static void cari_barang_kode() throws SQLException {
        System.out.print("Input Kode barang : ");   // meminta pengguna mengetik kode
        String kode = input.nextLine();             // menyimpan kode yang diketik, misalnya B001

        // Tanda ? adalah tempat kosong yang nanti diisi dengan kode dari pengguna
        String query = "SELECT * FROM barang WHERE kode = ?";
        tampil_hasil(query, kode);                  // method tampil_hasil menjalankan query dan mencetak hasilnya
    }

    // ===== SOAL NO 2: cari barang berdasarkan nama =====
    static void cari_barang_nama() throws SQLException {
        System.out.print("Input Nama barang : ");   // meminta pengguna mengetik nama atau sebagian nama
        String nama = input.nextLine();             // menyimpan kata yang diketik, misalnya Pintu

        // ILIKE mencari tanpa membedakan huruf besar dan kecil (fitur PostgreSQL)
        String query = "SELECT * FROM barang WHERE nama ILIKE ?";

        // Tanda % di depan dan belakang artinya "boleh ada teks lain di sini",
        // sehingga kata "Pintu" tetap menemukan "Kulkas 2 Pintu Samsung"
        tampil_hasil(query, "%" + nama + "%");
    }

    // ===== SOAL NO 3: tambah data =====
    static void tambah_barang() throws SQLException {
        System.out.print("Kode barang : ");                          // meminta kode barang baru
        String kode = input.nextLine();                              // menyimpan kode
        System.out.print("Nama barang : ");                          // meminta nama barang
        String nama = input.nextLine();                              // menyimpan nama
        System.out.print("Kategori    : ");                          // meminta kategori
        String kategori = input.nextLine();                          // menyimpan kategori
        System.out.print("Harga beli  : ");                          // meminta harga beli
        double hargaBeli = Double.parseDouble(input.nextLine());     // nextLine menghasilkan teks, parseDouble mengubahnya jadi angka desimal
        System.out.print("Harga jual  : ");                          // meminta harga jual
        double hargaJual = Double.parseDouble(input.nextLine());     // diubah jadi angka desimal juga
        System.out.print("Stok        : ");                          // meminta stok
        int stok = Integer.parseInt(input.nextLine());               // parseInt mengubah teks jadi bilangan bulat

        // Ada 6 tanda ?, urutannya sama dengan urutan nama kolom yang ditulis di atasnya
        String query = "INSERT INTO barang (kode, nama, kategori, hargabeli, hargajual, stok) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        // Koneksi dan statement akan ditutup otomatis setelah blok ini selesai
        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, kode);                // mengisi ? pertama dengan kode
            stmt.setString(2, nama);                // mengisi ? kedua dengan nama
            stmt.setString(3, kategori);            // mengisi ? ketiga dengan kategori
            stmt.setDouble(4, hargaBeli);           // mengisi ? keempat dengan harga beli (angka desimal)
            stmt.setDouble(5, hargaJual);           // mengisi ? kelima dengan harga jual
            stmt.setInt(6, stok);                   // mengisi ? keenam dengan stok (bilangan bulat)

            int baris = stmt.executeUpdate();       // executeUpdate dipakai untuk INSERT, hasilnya jumlah baris yang berubah
            System.out.println(baris + " data berhasil ditambahkan.");   // memberi tahu bahwa data masuk
        }
    }

    // ===== SOAL NO 4: ubah data =====
    static void ubah_barang() throws SQLException {
        System.out.print("Kode barang yang diubah : ");              // kode dipakai untuk menentukan barang mana yang diubah
        String kode = input.nextLine();                              // menyimpan kode
        System.out.print("Nama baru       : ");                      // meminta nama baru
        String nama = input.nextLine();                              // menyimpan nama baru
        System.out.print("Kategori baru   : ");                      // meminta kategori baru
        String kategori = input.nextLine();                          // menyimpan kategori baru
        System.out.print("Harga beli baru : ");                      // meminta harga beli baru
        double hargaBeli = Double.parseDouble(input.nextLine());     // teks diubah jadi angka desimal
        System.out.print("Harga jual baru : ");                      // meminta harga jual baru
        double hargaJual = Double.parseDouble(input.nextLine());     // teks diubah jadi angka desimal
        System.out.print("Stok baru       : ");                      // meminta stok baru
        int stok = Integer.parseInt(input.nextLine());               // teks diubah jadi bilangan bulat

        // WHERE kode = ? penting: tanpa itu semua baris di tabel akan ikut berubah
        String query = "UPDATE barang SET nama = ?, kategori = ?, hargabeli = ?, "
                     + "hargajual = ?, stok = ? WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();    // membuka koneksi ke database
             PreparedStatement stmt = conn.prepareStatement(query)) {   // menyiapkan perintah UPDATE

            stmt.setString(1, nama);                // ? pertama: nama baru
            stmt.setString(2, kategori);            // ? kedua: kategori baru
            stmt.setDouble(3, hargaBeli);           // ? ketiga: harga beli baru
            stmt.setDouble(4, hargaJual);           // ? keempat: harga jual baru
            stmt.setInt(5, stok);                   // ? kelima: stok baru
            stmt.setString(6, kode);                // ? keenam: kode, dipakai di bagian WHERE

            int baris = stmt.executeUpdate();       // menjalankan UPDATE, hasilnya jumlah baris yang berubah
            if (baris > 0) {                        // lebih dari 0 berarti ada data yang berubah
                System.out.println("Data berhasil diubah.");
            } else {                                // 0 berarti tidak ada baris dengan kode tersebut
                System.out.println("Kode barang tidak ditemukan.");
            }
        }
    }

    // ===== SOAL NO 5: hapus data =====
    static void hapus_barang() throws SQLException {
        System.out.print("Kode barang yang dihapus : ");              // meminta kode barang yang mau dihapus
        String kode = input.nextLine();                              // menyimpan kode

        // WHERE kode = ? membuat hanya satu barang yang terhapus, bukan seluruh tabel
        String query = "DELETE FROM barang WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();    // membuka koneksi ke database
             PreparedStatement stmt = conn.prepareStatement(query)) {   // menyiapkan perintah DELETE

            stmt.setString(1, kode);                // mengisi ? dengan kode yang akan dihapus

            int baris = stmt.executeUpdate();       // menjalankan DELETE, hasilnya jumlah baris yang terhapus
            if (baris > 0) {                        // lebih dari 0 berarti ada data yang terhapus
                System.out.println("Data berhasil dihapus.");
            } else {                                // 0 berarti kode tidak ada di tabel
                System.out.println("Kode barang tidak ditemukan.");
            }
        }
    }

    // ===== Menampilkan seluruh isi tabel (untuk pengecekan) =====
    static void tampil_semua() throws SQLException {
        // ORDER BY kode mengurutkan hasil; null berarti query ini tidak memakai tanda ?
        tampil_hasil("SELECT * FROM barang ORDER BY kode", null);
    }

    // ===== Method bersama: menjalankan SELECT lalu mencetak hasilnya =====
    // Dipakai oleh soal 1, soal 2, dan menu 6 agar kode cetak tidak ditulis berulang
    static void tampil_hasil(String query, String parameter) throws SQLException {
        try (Connection conn = koneksiPostgres.getDBConnection();    // membuka koneksi ke database
             PreparedStatement stmt = conn.prepareStatement(query)) {   // menyiapkan query yang dikirim dari pemanggil

            if (parameter != null) {                // isi ? hanya jika ada parameter, karena menu 6 tidak punya ?
                stmt.setString(1, parameter);       // mengisi ? dengan parameter; cara ini mencegah SQL Injection
            }

            try (ResultSet rs = stmt.executeQuery()) {   // menjalankan SELECT, hasilnya ditampung di rs

                int jumlah = 0;                     // penghitung jumlah barang yang ditemukan

                System.out.println("============================================================");
                System.out.println("DAFTAR BARANG");                 // judul tabel
                System.out.println("============================================================");

                while (rs.next()) {                 // mengulang selama masih ada baris data
                    System.out.println("Kode barang : " + rs.getString("kode"));        // mengambil kolom kode berdasarkan nama kolom
                    System.out.println("Nama barang : " + rs.getString("nama"));        // kolom nama
                    System.out.println("Kategori    : " + rs.getString("kategori"));    // kolom kategori
                    System.out.println("Harga beli  : " + rs.getDouble("hargabeli"));   // getDouble untuk angka desimal, tampil seperti 800000.0
                    System.out.println("Harga jual  : " + rs.getDouble("hargajual"));   // kolom hargajual
                    System.out.println("Stok        : " + rs.getInt("stok"));           // getInt untuk bilangan bulat
                    jumlah++;                       // hitungan naik satu untuk setiap barang
                }

                System.out.println("============================================================");
                System.out.println("Jumlah barang: " + jumlah);      // menampilkan total barang yang ditemukan
                System.out.println("============================================================");
            }
        }
    }
}