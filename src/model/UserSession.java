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
package model;

/**
 *
 * @author ACER
 */
public class UserSession {
    private final String username, namaLengkap, role;
    public UserSession(String u, String n, String r) {
      this.username = u; this.namaLengkap = n; this.role = r;  
    }
    public String getUsername() {return username;}
    public String getNamaLengkap() {return namaLengkap;}
    public String getRole() {return role;}
}
