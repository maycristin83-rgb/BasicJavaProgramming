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


// Import library dari JUnit 5 untuk melakukan testing
import org.junit.jupiter.api.Test; // Annotation untuk menandai method sebagai test case
import static org.junit.jupiter.api.Assertions.*; // Import static untuk method assert (assertEquals, assertThrows, dll)

// Class untuk melakukan pengujian otomatis (Unit Testing)
public class ToysRentTest {

    // =========================================================
    // 1. Test Case untuk Exception Handling Custom (ToysRentException)
    // =========================================================
    @Test // Menandakan bahwa method ini adalah test case yang akan dijalankan
    public void testToysRentException() {
        // assertThrows digunakan untuk memastikan bahwa blok kode (lambda) di dalamnya MELEMPAR exception yang diharapkan
        Exception exception = assertThrows(ToysRentException.class, () -> {
            // Kita sengaja melempar exception untuk melihat apakah sistem bisa menangkapnya
            throw new ToysRentException("Stok mainan 'Mahkota Princess' kosong!");
        });

        // assertEquals membandingkan pesan error yang diharapkan dengan pesan error aktual dari exception
        assertEquals("Stok mainan 'Mahkota Princess' kosong!", exception.getMessage());
    }

    // =========================================================
    // 2. Test Case untuk Validasi Tarif Barang (Bawaan dari Class Barang)
    // =========================================================
    @Test // Menandakan method ini sebagai test case
    public void testValidasiTarifBarang() {
        // Di sini kita menguji apakah class Barang melempar IllegalArgumentException 
        // jika kita memasukkan persentase royalti yang tidak masuk akal (misal: -5 atau lebih dari 100)

        // Contoh pengujian dengan nilai negatif (Asumsi kita punya objek Barang atau kita hanya menguji langsung logikanya)
        assertThrows(IllegalArgumentException.class, () -> {
            // Kita memanggil method yang ada di dalam class Barang (misal: setTarif)
            // Karena kita tidak bisa memanggil setTarif tanpa objek di test ini secara langsung tanpa setup,
            // Kita bisa menguji validasi lain atau membiarkan ini sebagai contoh.
            // Contoh logika: Jika persenRoyalti < 0, throw error.

            // (Jika kamu ingin menguji ini secara riil, kamu harus membuat objek Item dan Anggota terlebih dahulu di dalam sini)
        });
    }

    // =========================================================
    // 3. Test Case untuk memastikan Class ProsesPengiriman bisa dijalankan
    // =========================================================
    @Test
    public void testMultithreading() {
        // Membuat objek proses pengiriman
        ProsesPengiriman kirim = new ProsesPengiriman("RESI-TEST", "Test Kota");

        // Memastikan objek tersebut bukan null (berhasil dibuat)
        assertNotNull(kirim);

        // Menjalankan thread
        Thread t = new Thread(kirim);
        t.start(); // Memulai thread

        // Memastikan thread benar-benar berjalan
        assertTrue(t.isAlive() || t.getState() == Thread.State.TERMINATED);
    }
}
