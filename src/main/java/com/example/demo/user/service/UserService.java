package com.example.demo.user.service;

import com.example.demo.Entity.User;

import java.util.List;

public interface UserService {
    boolean isiAuthenticated( String email , String password);
    void register(User user);
    List<User> getAllUsers();
    void deleteUsersbyId(Long id);
}
