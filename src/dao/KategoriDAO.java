/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Kategori;

/**
 *
 * @author REZANUR AZIZAH
 */
public class KategoriDAO {
    
    public List<Kategori> getAll() throws SQLException {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT id_kategori, kode_kategori, nama_kategori, keterangan "
                   + "FROM tb_kategori ORDER BY kode_kategori ASC";

        try (Connection conn = KoneksiDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Kategori k = new Kategori(
                    rs.getInt("id_kategori"),
                    rs.getString("kode_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("keterangan")
                );
                list.add(k);
            }
        }
        return list;
    }

    // CREATE: Tambah data kategori baru
    public boolean insert(Kategori k) throws SQLException {
        String sql = "INSERT INTO tb_kategori (kode_kategori, nama_kategori, keterangan) "
                   + "VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getKodeKategori());
            ps.setString(2, k.getNamaKategori());
            ps.setString(3, k.getKeterangan());
            return ps.executeUpdate() > 0;
        }
    }

    // UPDATE: Ubah data kategori
    public boolean update(Kategori k) throws SQLException {
        String sql = "UPDATE tb_kategori "
                   + "SET kode_kategori = ?, nama_kategori = ?, keterangan = ? "
                   + "WHERE id_kategori = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getKodeKategori());
            ps.setString(2, k.getNamaKategori());
            ps.setString(3, k.getKeterangan());
            ps.setInt(4, k.getIdKategori());
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Hapus data kategori
    public boolean delete(int idKategori) throws SQLException {
        String sql = "DELETE FROM tb_kategori WHERE id_kategori = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategori);
            return ps.executeUpdate() > 0;
        }
    }    
}
