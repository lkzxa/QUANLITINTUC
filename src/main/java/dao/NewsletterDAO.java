package dao;

import entity.Newsletter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewsletterDAO {

    public List<Newsletter> getAll() {
        List<Newsletter> list = new ArrayList<>();
        String sql = "SELECT * FROM Newsletters ORDER BY Email";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<String> getActiveEmails() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT Email FROM Newsletters WHERE Enabled = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(rs.getString("Email"));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean exists(String email) {
        String sql = "SELECT Email FROM Newsletters WHERE Email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean insert(String email) {
        String sql = "INSERT INTO Newsletters (Email, Enabled) VALUES (?, 1)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean updateEnabled(String email, boolean enabled) {
        String sql = "UPDATE Newsletters SET Enabled = ? WHERE Email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, enabled);
            ps.setString(2, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public boolean delete(String email) {
        String sql = "DELETE FROM Newsletters WHERE Email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    private Newsletter map(ResultSet rs) throws SQLException {
        return new Newsletter(rs.getString("Email"), rs.getBoolean("Enabled"));
    }
}
