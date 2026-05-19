package controller;

import database.DBConnection;
import model.Kendaraan;
import java.sql.*;
import java.util.*;

public class KendaraanController {

    public List<Kendaraan> getAll() {
        List<Kendaraan> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM kendaraan");
            while (rs.next()) {
                list.add(new Kendaraan(
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                ));
            }
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Kendaraan> search(String keyword) {
        List<Kendaraan> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Kendaraan(
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                ));
            }
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void tambah(String plat, String jenis, String merk) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO kendaraan (plat_nomor, jenis, merk) VALUES (?,?,?)");
            ps.setString(1, plat);
            ps.setString(2, jenis);
            ps.setString(3, merk);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void edit(int id, String plat, String jenis, String merk) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?");
            ps.setString(1, plat);
            ps.setString(2, jenis);
            ps.setString(3, merk);
            ps.setInt(4, id);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void hapus(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM kendaraan WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}