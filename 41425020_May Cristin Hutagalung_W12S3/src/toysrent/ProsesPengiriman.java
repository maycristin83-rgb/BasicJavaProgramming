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


// Class ini mengimplementasikan interface Runnable agar bisa dijalankan sebagai Thread terpisah
public class ProsesPengiriman implements Runnable {
    
    private String noResi; // Atribut untuk menyimpan nomor resi pengiriman (Encapsulation)
    private String tujuan; // Atribut untuk menyimpan tujuan pengiriman (Encapsulation)

    // Constructor untuk menginisialisasi nilai noResi dan tujuan saat objek dibuat
    public ProsesPengiriman(String noResi, String tujuan) {
        this.noResi = noResi; // Menyimpan parameter noResi ke atribut class
        this.tujuan = tujuan; // Menyimpan parameter tujuan ke atribut class
    }

    @Override // Menandakan bahwa method ini menimpa (override) method run() dari interface Runnable
    public void run() {
        // Blok try-catch untuk menangani kemungkinan error saat thread berjalan
        try {
            // Mencetak log bahwa pengiriman dimulai, beserta ID thread yang sedang berjalan
            System.out.println("[Thread-" + Thread.currentThread().getId() + "] Memulai pengiriman resi " + noResi + " ke " + tujuan);
            
            // Perulangan sebanyak 3 kali untuk mensimulasikan proses perjalanan pengiriman
            for (int i = 1; i <= 3; i++) {
                Thread.sleep(1000); // Menghentikan thread selama 1000 milidetik (1 detik) per iterasi
                // Mencetak status perjalanan pengiriman
                System.out.println("Resi " + noResi + " sedang dalam perjalanan... (" + i + "/3)");
            }
            
            // Mencetak log bahwa pengiriman telah sampai setelah perulangan selesai
            System.out.println("[Thread-" + Thread.currentThread().getId() + "] Resi " + noResi + " TELAH SAMPAI di tujuan.");
            
        } catch (InterruptedException e) { // Menangkap exception jika thread terganggu (misal dihentikan paksa)
            // Mencetak pesan error jika pengiriman terganggu
            System.out.println("Pengiriman resi " + noResi + " terganggu: " + e.getMessage());
        }
    }
}