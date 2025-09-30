package dao;

import db.DBConnection;
import models.Application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    // Apply to a company
    public boolean apply(int studentId, int companyId) {
        String checkSql = "SELECT * FROM applications WHERE student_id=? AND company_id=?";
        String insertSql = "INSERT INTO applications (student_id, company_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement psCheck = conn.prepareStatement(checkSql);
            psCheck.setInt(1, studentId);
            psCheck.setInt(2, companyId);
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) return false; // already applied

            PreparedStatement psInsert = conn.prepareStatement(insertSql);
            psInsert.setInt(1, studentId);
            psInsert.setInt(2, companyId);
            psInsert.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error applying to company: " + e.getMessage());
            return false;
        }
    }

    // Get all applications of a student
    public List<Application> getApplicationsByStudent(int studentId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT * FROM applications WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Application a = new Application();
                a.setApplicationId(rs.getInt("application_id"));
                a.setStudentId(rs.getInt("student_id"));
                a.setCompanyId(rs.getInt("company_id"));
                a.setStatus(rs.getString("status"));
                list.add(a);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching applications: " + e.getMessage());
        }
        return list;
    }
}
