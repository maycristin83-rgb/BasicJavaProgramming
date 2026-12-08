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


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileHandler {
    // Konstanta statis untuk nama file
    private static final String FILE_BARANG = "data_barang.txt";

    // Method untuk menyimpan list barang ke file teks
    public static void simpanBarang(List<Barang> listBarang) {
        // try-with-resources agar file otomatis ditutup
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_BARANG))) {
            
            // Perulangan untuk setiap barang di dalam list
            for (Barang b : listBarang) {
                // Menulis data ke file. 
                // b.getId() menghasilkan int (otomatis diubah jadi string saat digabung dengan "+")
                // b.getNama() memanggil method baru yang sudah kita buat
                // b.getKondisi() memanggil method baru yang sudah kita buat
                // b.getHargaSewa() memanggil method baru yang sudah kita buat
                writer.write(b.getId() + ";" + b.getNama() + ";" + b.getKondisi() + ";" + b.getHargaSewa());
                writer.newLine(); // Pindah ke baris baru
            }
            System.out.println("Data barang berhasil disimpan ke file: " + FILE_BARANG);
            
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Method untuk membaca data barang dari file teks
    public static void bacaBarang() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_BARANG))) {
            String line;
            System.out.println("\n--- Membaca Data Barang dari File ---");
            
            // Membaca file baris per baris
            while ((line = reader.readLine()) != null) {
                // Memisahkan teks berdasarkan tanda titik koma (;)
                String[] data = line.split(";");
                // Mencetak ke console
                System.out.println("ID: " + data[0] + " | Nama: " + data[1] + " | Kondisi: " + data[2] + " | Harga: Rp" + data[3]);
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("File data belum ada, silakan jalankan simpan data terlebih dahulu.");
        } catch (IOException e) {
            System.out.println("Gagal membaca data: " + e.getMessage());
        }
    }
}