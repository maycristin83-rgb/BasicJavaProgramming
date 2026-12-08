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


import java.sql.*;

public class koneksiPostgres {
    // Alamat server, port, dan nama database yang dituju (127.0.0.1 = komputer sendiri)
    private static final String DB_CONNECTION = "jdbc:postgresql://127.0.0.1:5432/db_toko";
    // Akun dan password untuk login ke PostgreSQL
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "120507";

    // Method static agar bisa dipanggil langsung lewat nama class
    public static Connection getDBConnection() throws SQLException {
        try {
            // Mencoba membuka koneksi ke database
            Connection connection = DriverManager.getConnection(DB_CONNECTION, DB_USER, DB_PASSWORD);
            System.out.println("Koneksi Berhasil");
            return connection;
        } catch (SQLException exception) {
            // Mencetak pesan gagal, lalu lempar ulang supaya pemanggil tahu koneksi gagal
            System.out.println("Koneksi Gagal " + exception);
            throw exception;
        }
    }
}