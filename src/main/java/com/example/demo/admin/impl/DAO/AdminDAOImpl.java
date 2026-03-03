package com.example.demo.admin.impl.DAO;

import com.example.demo.Entity.Admin;
import com.example.demo.user.repo.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class AdminDAOImpl implements AdminDAO {

    @Autowired
    AdminRepository adminRepository;

    @Override
    public Admin save(Admin admin) {
        admin = adminRepository.save(admin);
        return admin;
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }


}