
package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/mahasiswa_db";
    private static final String USER = "root";
    private static final String PASSWORD = "0000";
    
    public static Connection getConnection(){
        Connection connection = null;
        
        try{
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi Berhasil!");
        }
        catch(SQLException e){
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
        return connection;
    }
}
