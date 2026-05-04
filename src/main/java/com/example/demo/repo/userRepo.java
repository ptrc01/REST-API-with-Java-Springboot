package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface userRepo extends JpaRepository<User, Long> {
    User findByEmail(String email);
    User findByUsername(String username);
}
