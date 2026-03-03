package com.example.demo.user.dao;

import com.example.demo.Entity.User;

import java.util.List;

public interface UserDAO  {
    User save(User user);
    List<User> findAll();
    void deleteUsersById(List<Long> ids);

}
