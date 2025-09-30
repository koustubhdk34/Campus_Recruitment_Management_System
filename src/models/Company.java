package models;

import java.util.Date;

public class Company {
    private int companyId;
    private String companyName;
    private String role;
    private double packageAmount; // “package” is a reserved word, renamed
    private double eligibilityCgpa;
    private String eligibilityBranch;
    private Date deadline;

    // Getters and Setters
    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getPackageAmount() {
        return packageAmount;
    }

    public void setPackageAmount(double packageAmount) {
        this.packageAmount = packageAmount;
    }

    public double getEligibilityCgpa() {
        return eligibilityCgpa;
    }

    public void setEligibilityCgpa(double eligibilityCgpa) {
        this.eligibilityCgpa = eligibilityCgpa;
    }

    public String getEligibilityBranch() {
        return eligibilityBranch;
    }

    public void setEligibilityBranch(String eligibilityBranch) {
        this.eligibilityBranch = eligibilityBranch;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return "Company{" +
                "companyId=" + companyId +
                ", companyName='" + companyName + '\'' +
                ", role='" + role + '\'' +
                ", packageAmount=" + packageAmount +
                ", eligibilityCgpa=" + eligibilityCgpa +
                ", eligibilityBranch='" + eligibilityBranch + '\'' +
                ", deadline=" + deadline +
                '}';
    }
}
