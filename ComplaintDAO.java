package com.project.dao;
import java.sql.*;

public class ComplaintDAO {

    public void addComplaint(String t, String d, boolean a, int c, int u) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO complaints (title, description, is_anonymous, category_id, user_id) VALUES (?, ?, ?, ?, ?)"
        );
        ps.setString(1, t);
        ps.setString(2, d);
        ps.setBoolean(3, a);
        ps.setInt(4, c);
        ps.setInt(5, u);
        ps.executeUpdate();
    }

    public ResultSet getAllComplaints() throws Exception {
        Connection con = DBConnection.getConnection();
        return con.createStatement().executeQuery(
        		"SELECT c.id, c.title, c.status, cat.category_name FROM complaints c LEFT JOIN categories cat ON c.category_id = cat.category_id"
        );
    }

    public void updateStatus(int id, String s) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE complaints SET status=? WHERE id=?");
        ps.setString(1, s);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    public void deleteComplaint(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM complaints WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}