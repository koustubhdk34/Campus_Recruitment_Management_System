package ui;

import dao.StudentDAO;
import models.Student;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginBtn;

    public LoginFrame() {
        setTitle("CRMS Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel emailLabel = new JLabel("Email:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(emailLabel, gbc);

        emailField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(emailField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(passwordField, gbc);

        loginBtn = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(loginBtn, gbc);

        // Login action
        loginBtn.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        // Admin login
        if (email.equals("admin") && password.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Admin login successful!");
            new AdminDashboard();
            dispose();
            return;
        }

        // Student login
        StudentDAO studentDAO = new StudentDAO();
        Student student = studentDAO.loginStudent(email, password);

        if (student != null) {
            JOptionPane.showMessageDialog(this, "Student login successful!");
            new StudentDashboard(student);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials!");
        }
    }

    // Test main
    public static void main(String[] args) {
        new LoginFrame();
    }
}
