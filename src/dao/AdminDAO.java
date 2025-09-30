package dao;

import models.Admin;

public class AdminDAO {

    // Simple hardcoded login for demo
    public Admin login(String username, String password) {
        // In real apps, query DB
        if ("admin".equals(username) && "admin123".equals(password)) {
            Admin a = new Admin();
            a.setAdminId(1);
            a.setUsername(username);
            return a;
        }
        return null;
    }
}
