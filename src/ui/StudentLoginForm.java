package ui;

import dao.StudentDAO;
import models.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentLoginForm extends JFrame {
	private static final long serialVersionUID = 1L;


    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginBtn, registerBtn;

    public StudentLoginForm() {
        setTitle("Student Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titleLabel = new JLabel("Student Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(50, 10, 250, 30);
        add(titleLabel);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 60, 80, 25);
        add(emailLabel);
        emailField = new JTextField();
        emailField.setBounds(120, 60, 180, 25);
        add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30, 100, 80, 25);
        add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(120, 100, 180, 25);
        add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 150, 100, 30);
        add(loginBtn);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(180, 150, 120, 30);
        add(registerBtn);

        // Button actions
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginStudent();
            }
        });

        registerBtn.addActionListener(e -> {
            dispose(); // close login window
            new StudentRegistrationForm(); // open registration
        });

        setVisible(true);
    }

    private void loginStudent() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter both email and password!");
            return;
        }

        StudentDAO dao = new StudentDAO();
        Student student = dao.loginStudent(email, password);

        if (student != null) {
            JOptionPane.showMessageDialog(this, "Login Successful! Welcome, " + student.getName());
            dispose();
            new StudentDashboard(student); // open dashboard (next step)
        } else {
            JOptionPane.showMessageDialog(this, "Invalid email or password.");
        }
    }

    // Test main
    public static void main(String[] args) {
        new StudentLoginForm();
    }
}
