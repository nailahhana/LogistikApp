package controller;

import database.DBConnection;
import model.Sopir;
import java.sql.*;
import java.util.*;

public class SopirController {

    public List<Sopir> getAll() {
        List<Sopir> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM sopir");
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Sopir> search(String keyword) {
        List<Sopir> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void tambah(String nama, String noSim, String noHp) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?,?,?)");
            ps.setString(1, nama);
            ps.setString(2, noSim);
            ps.setString(3, noHp);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void edit(int id, String nama, String noSim, String noHp) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?");
            ps.setString(1, nama);
            ps.setString(2, noSim);
            ps.setString(3, noHp);
            ps.setInt(4, id);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void hapus(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM sopir WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}