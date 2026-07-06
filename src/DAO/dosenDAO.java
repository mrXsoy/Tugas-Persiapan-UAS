package DAO;
import config.koneksi;
import model.dosen;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class dosenDAO {

    private static final String INSERT =
            "INSERT INTO dosens (idCard, name, nidn, expertise, CreatedAt, UpdatedAt) " +
            "VALUES (?, ?, ?, ?, NOW(), NOW())";

    private static final String UPDATE =
            "UPDATE dosens SET idCard=?, name=?, nidn=?, expertise=?, UpdatedAt=NOW() " +
            "WHERE IDdosen=?";

    private static final String DELETE =
            "DELETE FROM dosens WHERE IDdosen=?";

    private static final String SELECT_PAGE =
            "SELECT * FROM dosens ORDER BY IDdosen ASC LIMIT ? OFFSET ?";
    
    private static final String SELECT_ALL =
        "SELECT * FROM dosens ORDER BY name ASC";

    private static final String SEARCH =
            "SELECT * FROM dosens " +
            "WHERE idCard LIKE ? " +
            "OR name LIKE ? " +
            "OR nidn LIKE ? " +
            "OR expertise LIKE ? " +
            "ORDER BY IDdosen ASC LIMIT ? OFFSET ?";

    private static final String COUNT =
            "SELECT COUNT(*) FROM dosens";

    private static final String COUNT_SEARCH =
            "SELECT COUNT(*) FROM dosens " +
            "WHERE idCard LIKE ? " +
            "OR name LIKE ? " +
            "OR nidn LIKE ? " +
            "OR expertise LIKE ?";

    private dosen map(ResultSet rs) throws SQLException {

        dosen d = new dosen(
                rs.getString("idCard"),
                rs.getString("name"),
                rs.getString("nidn"),
                rs.getString("expertise")
        );

        d.setIDdosen(rs.getInt("IDdosen"));

        return d;
    }

    public void tambah(dosen d) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, d.getIdCard());
            ps.setString(2, d.getName());
            ps.setString(3, d.getNidn());
            ps.setString(4, d.getExpertise());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(dosen d) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, d.getIdCard());
            ps.setString(2, d.getName());
            ps.setString(3, d.getNidn());
            ps.setString(4, d.getExpertise());
            ps.setInt(5, d.getIDdosen());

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

    public List<dosen> page(int limit, int offset) {

        List<dosen> list = new ArrayList<>();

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
    
    public List<dosen> getAll() {

        List<dosen> list = new ArrayList<>();

        try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(map(rs));
        }

        } 
        catch (SQLException e) {
        e.printStackTrace();
        }

        return list;
    }

    public List<dosen> cari(String keyword, int limit, int offset) {

        List<dosen> list = new ArrayList<>();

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