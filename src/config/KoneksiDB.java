/**
 * Proyek   : Praktikum PBO Kelompok [1] - [Sistem Perpustakaan Fakultas]
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : [Akbar Romadhona] [7020250010]
 * Peran    : [Arsitek DB & Auth]
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.*;

/**
 *
 * @author ACER
 */
public class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_perpus_si";
    private static final String USER = "root";
    private static final String PASS = "";
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASS);
    }
}
