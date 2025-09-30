package ui;

import javax.swing.*;
import java.awt.*;

public class MainLogin extends JFrame {

    private JButton adminLoginBtn, studentLoginBtn, studentRegisterBtn;

    public MainLogin() {
        setTitle("Placement Portal - Main Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titleLabel = new JLabel("Welcome to Placement Portal", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(30, 20, 340, 30);
        add(titleLabel);

        adminLoginBtn = new JButton("Admin Login");
        adminLoginBtn.setBounds(120, 70, 150, 30);
        add(adminLoginBtn);

        studentLoginBtn = new JButton("Student Login");
        studentLoginBtn.setBounds(120, 110, 150, 30);
        add(studentLoginBtn);

        studentRegisterBtn = new JButton("Student Registration");
        studentRegisterBtn.setBounds(120, 150, 150, 30);
        add(studentRegisterBtn);

        // Button actions
        adminLoginBtn.addActionListener(e -> {
            dispose(); // close main login
            new AdminLoginForm(); // open admin login
        });

        studentLoginBtn.addActionListener(e -> {
            dispose();
            new StudentLoginForm(); // open student login
        });

        studentRegisterBtn.addActionListener(e -> {
            dispose();
            new StudentRegistrationForm(); // open registration directly
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainLogin();
    }
}
