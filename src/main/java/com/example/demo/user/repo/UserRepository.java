package com.example.demo.user.repo;

import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    void deleteAllById(Iterable<? extends Long> ids);
    User findByEmail(String email);
}