package controller;

import database.DBConnection;
import java.sql.*;

public class LoginController {
    public String login(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT username FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("username");
            }
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}