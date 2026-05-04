package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.User;

public interface userService {

    User createUser(User user);
    List<User> getAllUsers();
    User updateUser(User user);
    void deleteUser(long id);
    User register(User user);
    String login(String username, String password);
}
