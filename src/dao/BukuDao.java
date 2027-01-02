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
package dao;

import config.KoneksiDB;
import model.Buku;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ACER
 */
public class BukuDao {
    // Menampilkan semua data buku dengan JOIN kategori

    public List<Buku> findAll() {
        List<Buku> daftarBuku = new ArrayList<>();

        String sql = "SELECT b.*, k.nama_kategori "
                + "FROM tb_buku b "
                + "INNER JOIN tb_kategori k "
                + "ON b.id_kategori = k.id_kategori "
                + "ORDER BY b.id_buku DESC";

        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Buku buku = new Buku(
                        rs.getInt("id_buku"),
                        rs.getString("kode_buku"),
                        rs.getString("judul"),
                        rs.getString("penulis"),
                        rs.getString("penerbit"),
                        rs.getInt("tahun_terbit"),
                        rs.getInt("id_kategori"),
                        rs.getInt("stok")
                );

                buku.setNamaKategori(rs.getString("nama_kategori"));

                daftarBuku.add(buku);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan buku: " + e.getMessage());
        }

        return daftarBuku;
    }

    // Menambahkan buku
    public boolean insert(Buku buku) {
        String sql = "INSERT INTO tb_buku "
                + "(kode_buku, judul, penulis, penerbit, "
                + "tahun_terbit, id_kategori, stok) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.getKodeBuku());
            ps.setString(2, buku.getJudul());
            ps.setString(3, buku.getPenulis());
            ps.setString(4, buku.getPenerbit());
            ps.setInt(5, buku.getTahunTerbit());
            ps.setInt(6, buku.getIdKategori());
            ps.setInt(7, buku.getStok());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah buku: " + e.getMessage());
            return false;
        }
    }

    // Mengubah buku
    public boolean update(Buku buku) {
        String sql = "UPDATE tb_buku SET kode_buku=?, judul=?, "
                + "penulis=?, penerbit=?, tahun_terbit=?, "
                + "id_kategori=?, stok=? WHERE id_buku=?";

        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.getKodeBuku());
            ps.setString(2, buku.getJudul());
            ps.setString(3, buku.getPenulis());
            ps.setString(4, buku.getPenerbit());
            ps.setInt(5, buku.getTahunTerbit());
            ps.setInt(6, buku.getIdKategori());
            ps.setInt(7, buku.getStok());
            ps.setInt(8, buku.getIdBuku());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah buku: " + e.getMessage());
            return false;
        }
    }

    // Menghapus buku
    public boolean delete(int idBuku) {
        String sql = "DELETE FROM tb_buku WHERE id_buku=?";

        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idBuku);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus buku: " + e.getMessage());
            return false;
        }
    }

}
