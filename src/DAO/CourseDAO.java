package DAO;

import config.koneksi;
import model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    private static final String INSERT =
            "INSERT INTO courses (courseName, code, SKS, semester, CreatedAt, UpdatedAt) " +
            "VALUES (?, ?, ?, ?, NOW(), NOW())";

    private static final String UPDATE =
            "UPDATE courses SET courseName=?, code=?, SKS=?, semester=?, UpdatedAt=NOW() " +
            "WHERE courseID=?";

    private static final String DELETE =
            "DELETE FROM courses WHERE courseID=?";

    private static final String SELECT_PAGE =
            "SELECT * FROM courses ORDER BY courseID ASC LIMIT ? OFFSET ?";
    
    private static final String SELECT_ALL =
    "SELECT * FROM courses ORDER BY courseName ASC";

    private static final String SEARCH =
            "SELECT * FROM courses " +
            "WHERE courseName LIKE ? " +
            "OR code LIKE ? " +
            "OR SKS LIKE ? " +
            "OR semester LIKE ? " +
            "ORDER BY courseID ASC LIMIT ? OFFSET ?";

    private static final String COUNT =
            "SELECT COUNT(*) FROM courses";

    private static final String COUNT_SEARCH =
            "SELECT COUNT(*) FROM courses " +
            "WHERE courseName LIKE ? " +
            "OR code LIKE ? " +
            "OR SKS LIKE ? " +
            "OR semester LIKE ?";

    private Course map(ResultSet rs) throws SQLException {

        Course c = new Course(
                rs.getString("courseName"),
                rs.getString("code"),
                rs.getInt("SKS"),
                rs.getInt("semester")
        );

        c.setCourseID(rs.getInt("courseID"));

        return c;
    }

    public void tambah(Course c) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, c.getCourseName());
            ps.setString(2, c.getCode());
            ps.setInt(3, c.getSKS());
            ps.setInt(4, c.getSemester());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Course c) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, c.getCourseName());
            ps.setString(2, c.getCode());
            ps.setInt(3, c.getSKS());
            ps.setInt(4, c.getSemester());
            ps.setInt(5, c.getCourseID());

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

    public List<Course> page(int limit, int offset) {

        List<Course> list = new ArrayList<>();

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
    
   public List<Course> getAll() {
       List<Course> list = new ArrayList<>();
       try (Connection conn = koneksi.getConnection();
               PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
               ResultSet rs = ps.executeQuery()) {
           while (rs.next()) {
               Course c = map(rs);
               System.out.println(c.getCourseName()); 
               list.add(c);
            }

        } 
       catch (SQLException e) {
           e.printStackTrace();
        }

        return list;
    }

    public List<Course> cari(String keyword, int limit, int offset) {

        List<Course> list = new ArrayList<>();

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