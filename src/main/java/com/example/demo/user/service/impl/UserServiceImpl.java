package com.example.demo.user.service.impl;

import com.example.demo.Entity.User;
import com.example.demo.config.PasswordEncryptionUtil;
import com.example.demo.user.dao.UserDAO;
import com.example.demo.user.repo.UserRepository;
import com.example.demo.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserDAO userDAO;

    @Autowired
    UserRepository userRepository;

    @Value("${secretKey}")
    private String secretKey;



    @Override
    public void register(User user) {
        user.setPassword(PasswordEncryptionUtil.encryptPassword(user.getPassword(), secretKey));
        userDAO.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }


    @Override
    public void deleteUsersbyId(Long id) {
        userRepository.deleteById(id);
    }
}