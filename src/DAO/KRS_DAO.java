package DAO;

import config.koneksi;
import model.Course;
import model.KRS;
import model.Mahasiswa;
import model.dosen;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KRS_DAO {

    private static final String INSERT =
            "INSERT INTO krs (Code, nim, nidn, semester, score, grade, CreatedAt, UpdatedAt) " +
            "VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW())";

    private static final String UPDATE =
            "UPDATE krs SET Code=?, nim=?, nidn=?, semester=?, score=?, grade=?, UpdatedAt=NOW() " +
            "WHERE IDKrs=?";

    private static final String DELETE =
            "DELETE FROM krs WHERE IDKrs=?";

    private static final String SELECT_PAGE =
            "SELECT " +
            "k.IDKrs, k.Code, k.nim, k.nidn, k.semester, k.score, k.grade," +
            "m.idCard, m.name AS mahasiswaName, m.studyProgram," +
            "c.courseName, c.SKS," +
            "d.idCard AS dosenIdCard, d.name AS dosenName, d.expertise " +
            "FROM krs k " +
            "JOIN mahasiswas m ON k.nim = m.nim " +
            "JOIN courses c ON k.Code = c.code " +
            "JOIN dosens d ON k.nidn = d.nidn " +
            "ORDER BY k.IDKrs ASC LIMIT ? OFFSET ?";

    private static final String SEARCH =
            "SELECT " +
            "k.IDKrs, k.Code, k.nim, k.nidn, k.semester, k.score, k.grade," +
            "m.idCard, m.name AS mahasiswaName, m.studyProgram," +
            "c.courseName, c.SKS," +
            "d.idCard AS dosenIdCard, d.name AS dosenName, d.expertise " +
            "FROM krs k " +
            "JOIN mahasiswas m ON k.nim = m.nim " +
            "JOIN courses c ON k.Code = c.code " +
            "JOIN dosens d ON k.nidn = d.nidn " +
            "WHERE " +
            "m.name LIKE ? OR " +
            "m.nim LIKE ? OR " +
            "c.courseName LIKE ? OR " +
            "c.code LIKE ? OR " +
            "d.name LIKE ? OR " +
            "d.nidn LIKE ? " +
            "ORDER BY k.IDKrs ASC LIMIT ? OFFSET ?";

    private static final String COUNT =
            "SELECT COUNT(*) FROM krs";

    private static final String COUNT_SEARCH =
            "SELECT COUNT(*) " +
            "FROM krs k " +
            "JOIN mahasiswas m ON k.nim = m.nim " +
            "JOIN courses c ON k.Code = c.code " +
            "JOIN dosens d ON k.nidn = d.nidn " +
            "WHERE m.name LIKE ? " +
            "OR c.courseName LIKE ? " +
            "OR d.name LIKE ?";

    private KRS map(ResultSet rs) throws SQLException {

        Mahasiswa mahasiswa = new Mahasiswa(
                rs.getString("idCard"),
                rs.getString("mahasiswaName"),
                rs.getString("nim"),
                rs.getString("studyProgram")
        );

        Course course = new Course(
                rs.getString("courseName"),
                rs.getString("Code"),
                rs.getInt("SKS"),
                rs.getInt("semester")
        );

        dosen dosen = new dosen(
                rs.getString("dosenIdCard"),
                rs.getString("dosenName"),
                rs.getString("nidn"),
                rs.getString("expertise")
        );

        KRS krs = new KRS(
                mahasiswa,
                course,
                dosen,
                rs.getInt("semester"),
                rs.getDouble("score")
        );

        krs.setKrsID(rs.getInt("IDKrs"));

        return krs;
    }

    public void tambah(KRS krs) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, krs.getCourse().getCode());
            ps.setString(2, krs.getMahasiswa().getNim());
            ps.setString(3, krs.getDosen().getNidn());
            ps.setInt(4, krs.getSemester());
            ps.setDouble(5, krs.getScore());
            ps.setString(6, krs.getGrade());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(KRS krs) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, krs.getCourse().getCode());
            ps.setString(2, krs.getMahasiswa().getNim());
            ps.setString(3, krs.getDosen().getNidn());
            ps.setInt(4, krs.getSemester());
            ps.setDouble(5, krs.getScore());
            ps.setString(6, krs.getGrade());
            ps.setInt(7, krs.getKrsID());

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

    public List<KRS> page(int limit, int offset) {

        List<KRS> list = new ArrayList<>();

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

    public List<KRS> cari(String keyword, int limit, int offset) {

        List<KRS> list = new ArrayList<>();

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SEARCH)) {

            String cari = "%" + keyword + "%";

            ps.setString(1, cari);
            ps.setString(2, cari);
            ps.setString(3, cari);
            ps.setString(4, cari);
            ps.setString(5, cari);
            ps.setString(6, cari);
            ps.setInt(7, limit);
            ps.setInt(8, offset);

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

            ps.setString(1, cari);
            ps.setString(2, cari);
            ps.setString(3, cari);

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