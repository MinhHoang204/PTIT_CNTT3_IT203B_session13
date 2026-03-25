package bai5;
import java.sql.*;

public class DatabaseHelper {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospital";
        String user = "root";
        String password = "123456";
        return DriverManager.getConnection(url, user, password);
    }
}