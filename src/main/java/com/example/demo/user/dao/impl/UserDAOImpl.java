package com.example.demo.user.dao.impl;
import com.example.demo.Entity.User;
import com.example.demo.user.dao.UserDAO;
import com.example.demo.user.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Component
@Repository
public class UserDAOImpl implements UserDAO {

@Autowired
private UserRepository userRepository;

    @Override
    public User save(User user) {
        user = userRepository.save(user);
        return user;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUsersById(List<Long> ids) {
        userRepository.deleteAllById(ids);
    }


}


