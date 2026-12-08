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


// Class ini adalah custom exception yang mewarisi (inheritance) class Exception bawaan Java
// Tujuannya agar kita bisa melempar error spesifik khusus aplikasi ToysRent
public class ToysRentException extends Exception {
    
    // Constructor untuk menerima pesan error (message) saat exception dilempar
    public ToysRentException(String message) {
        super(message); // Memanggil constructor milik superclass (Exception) untuk menyimpan pesan error
    }
}
