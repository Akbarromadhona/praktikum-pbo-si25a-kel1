/**
 * Proyek   : Praktikum PBO Kelompok 1 - Sistem Perpustakaan Fakultas
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Ahmad Nurrohman (7020250017) 
 * Peran    : Transaksi & JOIN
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
public class Pinjam {

    private int idPinjam;
    private String username;
    private String namaPeminjam;
    private int idBuku;
    private String judulBuku;
    private java.sql.Date tanggalPinjam;
    private java.sql.Date tanggalKembali;
    private java.sql.Date tanggalDikembalikan;
    private String status;

    public Pinjam() {
    }

    public Pinjam(int idPinjam, String username, int idBuku,
            java.sql.Date tanggalPinjam,
            java.sql.Date tanggalKembali,
            java.sql.Date tanggalDikembalikan,
            String status) {

        this.idPinjam = idPinjam;
        this.username = username;
        this.idBuku = idBuku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.tanggalDikembalikan = tanggalDikembalikan;
        this.status = status;
    }

    public int getIdPinjam() {
        return idPinjam;
    }

    public void setIdPinjam(int idPinjam) {
        this.idPinjam = idPinjam;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNamaPeminjam() {
        return namaPeminjam;
    }

    public void setNamaPeminjam(String namaPeminjam) {
        this.namaPeminjam = namaPeminjam;
    }

    public int getIdBuku() {
        return idBuku;
    }

    public void setIdBuku(int idBuku) {
        this.idBuku = idBuku;
    }

    public String getJudulBuku() {
        return judulBuku;
    }

    public void setJudulBuku(String judulBuku) {
        this.judulBuku = judulBuku;
    }

    public java.sql.Date getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(java.sql.Date tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public java.sql.Date getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(java.sql.Date tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public java.sql.Date getTanggalDikembalikan() {
        return tanggalDikembalikan;
    }

    public void setTanggalDikembalikan(java.sql.Date tanggalDikembalikan) {
        this.tanggalDikembalikan = tanggalDikembalikan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
