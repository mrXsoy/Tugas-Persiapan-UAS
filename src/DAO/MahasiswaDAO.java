package DAO;

import config.koneksi;
import model.Mahasiswa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {

    private static final String INSERT =
            "INSERT INTO mahasiswas (idCard, name, nim, studyProgram, CreatedAt, UpdatedAt) " +
            "VALUES (?, ?, ?, ?, NOW(), NOW())";

    private static final String UPDATE =
            "UPDATE mahasiswas SET idCard=?, name=?, nim=?, studyProgram=?, UpdatedAt=NOW() " +
            "WHERE IDMahasiswa=?";

    private static final String DELETE =
            "DELETE FROM mahasiswas WHERE IDMahasiswa=?";

    private static final String SELECT_PAGE =
            "SELECT * FROM mahasiswas ORDER BY IDMahasiswa ASC LIMIT ? OFFSET ?";
    
    private static final String SELECT_ALL =
        "SELECT * FROM mahasiswas ORDER BY name ASC";

    private static final String SEARCH =
            "SELECT * FROM mahasiswas " +
            "WHERE idCard LIKE ? " +
            "OR name LIKE ? " +
            "OR nim LIKE ? " +
            "OR studyProgram LIKE ? " +
            "ORDER BY IDMahasiswa ASC LIMIT ? OFFSET ?";

    private static final String COUNT =
            "SELECT COUNT(*) FROM mahasiswas";

    private static final String COUNT_SEARCH =
            "SELECT COUNT(*) FROM mahasiswas " +
            "WHERE idCard LIKE ? " +
            "OR name LIKE ? " +
            "OR nim LIKE ? " +
            "OR studyProgram LIKE ?";

    private Mahasiswa map(ResultSet rs) throws SQLException {

        Mahasiswa m = new Mahasiswa(
                rs.getString("idCard"),
                rs.getString("name"),
                rs.getString("nim"),
                rs.getString("studyProgram")
        );

        m.setIDMahasiswa(rs.getInt("IDMahasiswa"));

        return m;
    }

    public void tambah(Mahasiswa m) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, m.getIdCard());
            ps.setString(2, m.getName());
            ps.setString(3, m.getNim());
            ps.setString(4, m.getStudyProgram());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Mahasiswa m) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, m.getIdCard());
            ps.setString(2, m.getName());
            ps.setString(3, m.getNim());
            ps.setString(4, m.getStudyProgram());
            ps.setInt(5, m.getIDMahasiswa());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void hapus(int id) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Mahasiswa> page(int limit, int offset) {

        List<Mahasiswa> list = new ArrayList<>();

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_PAGE)) {

            ps.setInt(1, limit);
            ps.setInt(2, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(map(rs));
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<Mahasiswa> getAll() {

        List<Mahasiswa> list = new ArrayList<>();

        try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
         ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    return list;
    }

    public List<Mahasiswa> cari(String keyword, int limit, int offset) {

        List<Mahasiswa> list = new ArrayList<>();

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH)) {

            String cari = "%" + keyword + "%";

            for (int i = 1; i <= 4; i++) {
                ps.setString(i, cari);
            }

            ps.setInt(5, limit);
            ps.setInt(6, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(map(rs));
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public int count() {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(COUNT);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int countCari(String keyword) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(COUNT_SEARCH)) {

            String cari = "%" + keyword + "%";

            for (int i = 1; i <= 4; i++) {
                ps.setString(i, cari);
            }

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

            rs.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}