package ui;

import dao.StudentDAO;
import models.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentRegistrationForm extends JFrame {
	private static final long serialVersionUID = 1L;

    // UI components
    private JTextField nameField, branchField, cgpaField, skillsField, contactField, emailField;
    private JPasswordField passwordField;
    private JButton registerBtn, clearBtn;

    public StudentRegistrationForm() {
        setTitle("Student Registration");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titleLabel = new JLabel("Student Registration", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(50, 10, 300, 30);
        add(titleLabel);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 60, 100, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(150, 60, 180, 25);
        add(nameField);

        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(50, 100, 100, 25);
        add(branchLabel);
        branchField = new JTextField();
        branchField.setBounds(150, 100, 180, 25);
        add(branchField);

        JLabel cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setBounds(50, 140, 100, 25);
        add(cgpaLabel);
        cgpaField = new JTextField();
        cgpaField.setBounds(150, 140, 180, 25);
        add(cgpaField);

        JLabel skillsLabel = new JLabel("Skills:");
        skillsLabel.setBounds(50, 180, 100, 25);
        add(skillsLabel);
        skillsField = new JTextField();
        skillsField.setBounds(150, 180, 180, 25);
        add(skillsField);

        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setBounds(50, 220, 100, 25);
        add(contactLabel);
        contactField = new JTextField();
        contactField.setBounds(150, 220, 180, 25);
        add(contactField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 260, 100, 25);
        add(emailLabel);
        emailField = new JTextField();
        emailField.setBounds(150, 260, 180, 25);
        add(emailField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 300, 100, 25);
        add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 300, 180, 25);
        add(passwordField);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(80, 350, 100, 30);
        add(registerBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(220, 350, 100, 30);
        add(clearBtn);

        // Button actions
        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerStudent();
            }
        });

        clearBtn.addActionListener(e -> clearFields());

        setVisible(true);
    }

    // Registration logic
    private void registerStudent() {
        String name = nameField.getText();
        String branch = branchField.getText();
        double cgpa;
        try {
            cgpa = Double.parseDouble(cgpaField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid CGPA");
            return;
        }
        String skills = skillsField.getText();
        String contact = contactField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || branch.isEmpty() || skills.isEmpty() || contact.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        Student s = new Student(name, branch, cgpa, skills, contact, email, password);
        StudentDAO dao = new StudentDAO();
        boolean result = dao.registerStudent(s);

        if (result) {
            JOptionPane.showMessageDialog(this, "Registration Successful! Your ID: " + s.getStudentId());
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Registration Failed! Maybe email already exists.");
        }
    }

    private void clearFields() {
        nameField.setText("");
        branchField.setText("");
        cgpaField.setText("");
        skillsField.setText("");
        contactField.setText("");
        emailField.setText("");
        passwordField.setText("");
    }

    // Test main
    public static void main(String[] args) {
        new StudentRegistrationForm();
    }
}
