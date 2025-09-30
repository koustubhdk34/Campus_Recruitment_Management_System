package dao;

import db.DBConnection;
import models.Company;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO {

    // Fetch all companies
    public List<Company> getAllCompanies() {
        List<Company> list = new ArrayList<>();
        String sql = "SELECT * FROM companies";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Company c = new Company();
                c.setCompanyId(rs.getInt("company_id"));
                c.setCompanyName(rs.getString("company_name"));
                c.setRole(rs.getString("role"));
                c.setPackageAmount(rs.getDouble("package")); // ✅ fixed
                c.setEligibilityCgpa(rs.getDouble("eligibility_cgpa"));
                c.setEligibilityBranch(rs.getString("eligibility_branch"));
                c.setDeadline(rs.getDate("deadline"));
                list.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching companies: " + e.getMessage());
        }
        return list;
    }

    // Add new company to the database
    public boolean addCompany(Company c) {
        String sql = "INSERT INTO companies (company_name, role, package, eligibility_cgpa, eligibility_branch, deadline) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCompanyName());
            ps.setString(2, c.getRole());
            ps.setDouble(3, c.getPackageAmount()); // ✅ consistent
            ps.setDouble(4, c.getEligibilityCgpa());
            ps.setString(5, c.getEligibilityBranch());

            // Convert java.util.Date to java.sql.Date
            if (c.getDeadline() != null) {
                ps.setDate(6, new java.sql.Date(c.getDeadline().getTime()));
            } else {
                ps.setDate(6, null);
            }

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error adding company: " + e.getMessage());
            return false;
        }
    }
}
