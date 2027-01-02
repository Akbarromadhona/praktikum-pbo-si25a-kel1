
/**
 * Proyek   : Praktikum PBO Kelompok 1 - Sistem Perpustakaan Fakultas
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Ahmad Nurrohman (7020250017)
 * Peran    : Transaksi & JOIN
 */

package dao;

import config.KoneksiDB;
import model.Pinjam;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PinjamDao {

    // Menampilkan data peminjaman menggunakan INNER JOIN
    public List<Pinjam> findAll() throws SQLException {

        List<Pinjam> daftarPinjam = new ArrayList<>();

        String sql = "SELECT p.*, b.judul "
                + "FROM tb_pinjam p "
                + "INNER JOIN tb_buku b ON p.id_buku = b.id_buku "
                + "ORDER BY p.id_pinjam DESC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Pinjam pinjam = new Pinjam(
                        rs.getInt("id_pinjam"),
                        rs.getString("nim"),
                        rs.getString("nama_peminjam"),
                        rs.getInt("id_buku"),
                        rs.getDate("tanggal_pinjam"),
                        rs.getDate("tanggal_kembali"),
                        rs.getDate("tanggal_dikembalikan"),
                        rs.getString("status")
                );

                pinjam.setJudulBuku(rs.getString("judul"));

                daftarPinjam.add(pinjam);
            }
        }

        return daftarPinjam;
    }

    // Menyimpan transaksi peminjaman dan mengurangi stok buku
    public boolean insert(Pinjam pinjam) throws SQLException {

        String sqlStok = "UPDATE tb_buku "
                + "SET stok = stok - 1 "
                + "WHERE id_buku = ? AND stok > 0";

        String sqlPinjam = "INSERT INTO tb_pinjam "
                + "(nim, nama_peminjam, id_buku, tanggal_pinjam, "
                + "tanggal_kembali, tanggal_dikembalikan, status) "
                + "VALUES (?, ?, ?, ?, ?, NULL, ?)";

        try (Connection conn = KoneksiDB.getConnection()) {

            conn.setAutoCommit(false);

            try {

                // Mengurangi stok buku
                try (PreparedStatement psStok
                        = conn.prepareStatement(sqlStok)) {

                    psStok.setInt(1, pinjam.getIdBuku());

                    int hasilStok = psStok.executeUpdate();

                    if (hasilStok == 0) {
                        conn.rollback();
                        return false;
                    }
                }

                // Menyimpan data peminjaman
                try (PreparedStatement psPinjam
                        = conn.prepareStatement(sqlPinjam)) {

                    psPinjam.setString(1, pinjam.getNim());
                    psPinjam.setString(2, pinjam.getNamaPeminjam());
                    psPinjam.setInt(3, pinjam.getIdBuku());
                    psPinjam.setDate(4, pinjam.getTanggalPinjam());
                    psPinjam.setDate(5, pinjam.getTanggalKembali());
                    psPinjam.setString(6, "Dipinjam");

                    psPinjam.executeUpdate();
                }

                // Menyimpan transaksi secara permanen
                conn.commit();

                return true;

            } catch (SQLException e) {

                // Membatalkan transaksi jika terjadi kesalahan
                conn.rollback();

                throw e;

            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
