package ui;

import dao.CompanyDAO;
import dao.StudentDAO;
import models.Company;
import models.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminDashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable studentTable;
    private JTable companyTable;
    private JButton addCompanyBtn, refreshStudentsBtn, refreshCompaniesBtn;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Admin Dashboard", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        // Tables
        studentTable = new JTable();
        companyTable = new JTable();

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Students", new JScrollPane(studentTable));
        tabbedPane.addTab("Companies", new JScrollPane(companyTable));

        add(tabbedPane, BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel();
        addCompanyBtn = new JButton("Add Company");
        refreshStudentsBtn = new JButton("Refresh Students");
        refreshCompaniesBtn = new JButton("Refresh Companies");

        panel.add(addCompanyBtn);
        panel.add(refreshStudentsBtn);
        panel.add(refreshCompaniesBtn);

        add(panel, BorderLayout.SOUTH);

        // Load data initially
        loadStudents();
        loadCompanies();

        // Button actions
        refreshStudentsBtn.addActionListener(e -> loadStudents());
        refreshCompaniesBtn.addActionListener(e -> loadCompanies());

        addCompanyBtn.addActionListener(e -> addCompany());

        setVisible(true);
    }

    private void loadStudents() {
        StudentDAO studentDAO = new StudentDAO();
        List<Student> students = studentDAO.getAllStudents();

        String[] columns = {"ID", "Name", "Branch", "CGPA", "Skills", "Contact", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Student s : students) {
            Object[] row = {s.getStudentId(), s.getName(), s.getBranch(), s.getCgpa(),
                    s.getSkills(), s.getContact(), s.getEmail()};
            model.addRow(row);
        }

        studentTable.setModel(model);
    }

    private void loadCompanies() {
        CompanyDAO companyDAO = new CompanyDAO();
        List<Company> companies = companyDAO.getAllCompanies();

        String[] columns = {"ID", "Name", "Role", "PackageAmount", "CGPA Req", "Branch Req", "Deadline"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Company c : companies) {
            Object[] row = {c.getCompanyId(), c.getCompanyName(), c.getRole(),
                    c.getPackageAmount(), c.getEligibilityCgpa(), c.getEligibilityBranch(), c.getDeadline()};
            model.addRow(row);
        }

        companyTable.setModel(model);
    }

    private void addCompany() {
        JTextField nameField = new JTextField();
        JTextField roleField = new JTextField();
        JTextField packageField = new JTextField();
        JTextField cgpaField = new JTextField();
        JTextField branchField = new JTextField();
        JTextField deadlineField = new JTextField(); // yyyy-mm-dd

        Object[] fields = {
                "Company Name:", nameField,
                "Role:", roleField,
                "PackageAmount:", packageField,
                "Eligibility CGPA:", cgpaField,
                "Eligibility Branch:", branchField,
                "Deadline (yyyy-mm-dd):", deadlineField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Company", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String role = roleField.getText();
                double pkg = Double.parseDouble(packageField.getText());
                double cgpa = Double.parseDouble(cgpaField.getText());
                String branch = branchField.getText();
                java.sql.Date deadline = java.sql.Date.valueOf(deadlineField.getText());

                Company c = new Company();
                c.setCompanyName(name);
                c.setRole(role);
                c.setPackageAmount(pkg);
                c.setEligibilityCgpa(cgpa);
                c.setEligibilityBranch(branch);
                c.setDeadline(deadline);

                CompanyDAO dao = new CompanyDAO();
                boolean added = dao.addCompany(c);

                if (added) {
                    JOptionPane.showMessageDialog(this, "Company added successfully!");
                    loadCompanies();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add company.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! " + ex.getMessage());
            }
        }
    }

    // Test main
    public static void main(String[] args) {
        new AdminDashboard();
    }
}
