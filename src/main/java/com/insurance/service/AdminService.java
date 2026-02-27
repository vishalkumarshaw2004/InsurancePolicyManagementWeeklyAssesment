package com.insurance.service;

import com.insurance.dao.AdminDAO;
import com.insurance.entity.Admin;

public class AdminService {

    private AdminDAO adminDAO = new AdminDAO();

    public void registerAdmin(Admin admin) {
        adminDAO.saveAdmin(admin);
    }

    public Admin login(String username, String password) {
        return adminDAO.validateAdmin(username, password);
    }
    
}