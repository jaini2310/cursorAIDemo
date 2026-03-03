package com.example.demo.user.service.impl;

import com.example.demo.Entity.Admin;
import com.example.demo.admin.impl.DAO.AdminDAO;
import com.example.demo.user.repo.AdminRepository;
import com.example.demo.user.service.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.List;
import java.util.Optional;


@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminDAO adminDao;

    @Autowired
    private AdminRepository adminRepository;

    private  BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private static final Logger logger = LoggerFactory.getLogger(AdminServiceImpl.class);

    @Override
    public boolean authenticateAdmin(String email, String password) {
        Optional<Admin> admin = adminRepository.findByEmail(email);
        boolean isMatched = passwordEncoder.matches(password, admin.get().getPassword());
        return isMatched ;
    }

    @Override
    public List<Admin> listAllAdmins() {
        return adminDao.getAllAdmins();
    }

    @Override
    public Admin saveAdmin(Admin admin) {
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return adminDao.save(admin);
    }

}
