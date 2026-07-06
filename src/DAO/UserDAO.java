package DAO;

import config.koneksi;
import java.sql.*;
import model.User;

public class UserDAO {

    private static final String LOGIN =
        "SELECT * FROM users WHERE username=? AND password=?";

    public User login(String username, String password) {

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(LOGIN)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setIdUsers(rs.getInt("idUsers"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}