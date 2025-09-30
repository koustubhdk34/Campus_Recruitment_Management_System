package dao;

import db.DBConnection;
import models.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Register a student. On success, sets generated studentId inside Student object and returns true.
    public boolean registerStudent(Student s) {
        String sql = "INSERT INTO students (name, branch, cgpa, skills, contact, email, password) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getBranch());
            ps.setDouble(3, s.getCgpa());
            ps.setString(4, s.getSkills());
            ps.setString(5, s.getContact());
            ps.setString(6, s.getEmail());
            ps.setString(7, s.getPassword()); // plaintext for now

            int affected = ps.executeUpdate();
            if (affected == 1) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        s.setStudentId(keys.getInt(1));
                    }
                }
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error in registerStudent: " + e.getMessage());
            return false;
        }
    }

    // Login by email + password. Returns Student object if success, otherwise null.
    public Student loginStudent(String email, String password) {
        String sql = "SELECT * FROM students WHERE email = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setStudentId(rs.getInt("student_id"));
                    s.setName(rs.getString("name"));
                    s.setBranch(rs.getString("branch"));
                    s.setCgpa(rs.getDouble("cgpa"));
                    s.setSkills(rs.getString("skills"));
                    s.setContact(rs.getString("contact"));
                    s.setEmail(rs.getString("email"));
                    return s;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error in loginStudent: " + e.getMessage());
        }
        return null;
    }

    // Fetch all students (for admin dashboard)
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setBranch(rs.getString("branch"));
                s.setCgpa(rs.getDouble("cgpa"));
                s.setSkills(rs.getString("skills"));
                s.setContact(rs.getString("contact"));
                s.setEmail(rs.getString("email"));
                list.add(s);
            }

        } catch (SQLException e) {
            System.err.println("Error in getAllStudents: " + e.getMessage());
        }
        return list;
    }
    
}
