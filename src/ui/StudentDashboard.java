package ui;

import dao.ApplicationDAO;
import dao.CompanyDAO;
import models.Application;
import models.Company;
import models.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class StudentDashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    private Student student;
    private JTable companyTable;
    private JButton applyBtn, refreshBtn, viewStatusBtn;

    public StudentDashboard(Student student) {
        this.student = student;

        setTitle("Student Dashboard - " + student.getName());
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome, " + student.getName(), JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(welcomeLabel, BorderLayout.NORTH);

        // Table for companies
        companyTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(companyTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons panel
        JPanel panel = new JPanel();
        applyBtn = new JButton("Apply");
        refreshBtn = new JButton("Refresh Companies");
        viewStatusBtn = new JButton("View My Applications");

        panel.add(applyBtn);
        panel.add(refreshBtn);
        panel.add(viewStatusBtn);

        add(panel, BorderLayout.SOUTH);

        // Load companies initially
        loadCompanies();

        // Button Actions
        refreshBtn.addActionListener(e -> loadCompanies());

        applyBtn.addActionListener(e -> applyToSelectedCompany());

        viewStatusBtn.addActionListener(e -> viewMyApplications());

        setVisible(true);
    }

    private void loadCompanies() {
        CompanyDAO companyDAO = new CompanyDAO();
        List<Company> companies = companyDAO.getAllCompanies();

        String[] columns = {"Company ID", "Name", "Role", "Package", "CGPA Req", "Branch Req", "Deadline"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Company c : companies) {
            if (student.getCgpa() >= c.getEligibilityCgpa() &&
                (c.getEligibilityBranch().equalsIgnoreCase(student.getBranch()) || c.getEligibilityBranch().equalsIgnoreCase("ALL"))) {
                Object[] row = {c.getCompanyId(), c.getCompanyName(), c.getRole(),
                                c.getPackageAmount(), // <-- FIXED HERE
                                c.getEligibilityCgpa(), c.getEligibilityBranch(), c.getDeadline()};
                model.addRow(row);
            }
        }

        companyTable.setModel(model);
    }

    private void applyToSelectedCompany() {
        int row = companyTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a company to apply.");
            return;
        }

        int companyId = (int) companyTable.getValueAt(row, 0);
        ApplicationDAO appDAO = new ApplicationDAO();
        boolean applied = appDAO.apply(student.getStudentId(), companyId);

        if (applied) {
            JOptionPane.showMessageDialog(this, "Applied successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "You have already applied to this company.");
        }
    }

    private void viewMyApplications() {
        ApplicationDAO appDAO = new ApplicationDAO();
        List<Application> applications = appDAO.getApplicationsByStudent(student.getStudentId());

        StringBuilder sb = new StringBuilder("Your Applications:\n");
        for (Application a : applications) {
            sb.append("Company ID: ").append(a.getCompanyId())
              .append(" | Status: ").append(a.getStatus()).append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
