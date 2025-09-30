package models;

public class Student {
    private int studentId;   // matches AUTO_INCREMENT student_id
    private String name;
    private String branch;
    private double cgpa;
    private String skills;
    private String contact;
    private String email;
    private String password; // simple for now; we'll improve later

    public Student() {}

    // constructor without ID (for registration)
    public Student(String name, String branch, double cgpa, String skills, String contact, String email, String password) {
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
        this.skills = skills;
        this.contact = contact;
        this.email = email;
        this.password = password;
    }

    // getters & setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", cgpa=" + cgpa +
                ", skills='" + skills + '\'' +
                ", contact='" + contact + '\'' +
                ", email='" + email + '\'' +
                
                '}';
        
    }
}
