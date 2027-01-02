/**
 * Proyek   : Praktikum PBO Kelompok 1 - Sistem Perpustakaan Fakultas
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Ahmad Nurrohman (7020250017)
 * Peran    : Transaksi & JOIN
 */

package model;

public class Pinjam {

    private int idPinjam;
    private String nim;
    private String namaPeminjam;
    private int idBuku;
    private String judulBuku;
    private java.sql.Date tanggalPinjam;
    private java.sql.Date tanggalKembali;
    private java.sql.Date tanggalDikembalikan;
    private String status;

    public Pinjam() {
    }

    // Constructor untuk data peminjaman
    public Pinjam(int idPinjam, String nim, String namaPeminjam,
            int idBuku,
            java.sql.Date tanggalPinjam,
            java.sql.Date tanggalKembali,
            java.sql.Date tanggalDikembalikan,
            String status) {

        this.idPinjam = idPinjam;
        this.nim = nim;
        this.namaPeminjam = namaPeminjam;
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

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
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
