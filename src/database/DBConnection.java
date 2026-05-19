package database;

import java.sql.*;

public class DBConnection {
    private static final String DBurl = "jdbc:mysql://localhost:3306/transportasi_db";
    private static final String DBusername = "root";
    private static final String DBpassword = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(DBurl, DBusername, DBpassword);
    }
}