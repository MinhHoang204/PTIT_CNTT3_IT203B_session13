package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataConnect {
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jbdc:mysql://localhost:3307/";
    private final static String USER = "root";
    private final static String PASSWORD = "123456";

    public static Connection openConnect() {
        Connection con;
        try {
            // Khai bao driver
            Class.forName(DRIVER);
            // Mo ket
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}