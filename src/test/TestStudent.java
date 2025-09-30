 
package test;

import dao.StudentDAO;
import models.Student;

public class TestStudent {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // 1) Register a new student
        Student s = new Student("Rohit Kumar", "CSE", 7.85, "Java, SQL", "9876543210", "rohit@example.com", "pass123");
        boolean ok = dao.registerStudent(s);
        System.out.println("Register result: " + ok + " | New ID: " + s.getStudentId());

        // 2) Try login with same credentials
        var logged = dao.loginStudent("rohit@example.com", "pass123");
        if (logged != null) {
            System.out.println("Login success: " + logged);
        } else {
            System.out.println("Login failed");
        }
    }
}
