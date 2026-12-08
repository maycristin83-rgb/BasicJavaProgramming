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

public class JavaToPostgreSQL {

    public static void main(String[] args) {
        try {
            tampil_barang();
        } catch (Exception ex) {
            System.out.print(ex);
        }
    }

    static void tampil_barang() throws SQLException {
        // try-with-resources: Connection, PreparedStatement, ResultSet ditutup otomatis
        String query = "SELECT * FROM barang";
        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet resultSet = stmt.executeQuery()) {

            int i = 0; // penghitung jumlah barang
            System.out.println("========================================");
            System.out.println("DAFTAR BARANG");
            System.out.println("========================================");

            // next() pindah ke baris berikutnya, false jika data habis
            while (resultSet.next()) {
                // angka di getString = urutan kolom (mulai dari 1)
                System.out.println("Kode barang: " + resultSet.getString(1));
                System.out.println("Nama barang: " + resultSet.getString(2));
                System.out.println("Kategori   : " + resultSet.getString(3));
                System.out.println("Harga beli : " + resultSet.getString(4));
                System.out.println("Harga jual : " + resultSet.getString(5));
                System.out.println("Stok       : " + resultSet.getString(6));
                System.out.println("----------------------------------------");
                i++;
            }
            System.out.println("Jumlah barang: " + i);
            System.out.println("========================================");
        } catch (SQLException exception) {
            System.out.println(exception);
        }
    }
}