package com.example.demo.user.service;
import com.example.demo.Entity.Admin;
import java.util.List;

public interface AdminService {
        boolean authenticateAdmin(String email, String password);
        List<Admin> listAllAdmins();
       Admin saveAdmin(Admin admin);
}
