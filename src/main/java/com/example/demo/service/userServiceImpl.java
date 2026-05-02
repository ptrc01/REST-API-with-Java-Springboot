package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.exception.badRequest;
import com.example.demo.exception.dataNotFound;
import com.example.demo.repo.userRepo;

// import lombok.AllArgsConstructor;

@Service
// @AllArgsConstructor
public class userServiceImpl implements userService {

    private final userRepo userRepo;
    public userServiceImpl(userRepo userRepo) {
        this.userRepo = userRepo;
    }
    
    @Override
    public User createUser(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new badRequest("Name is required");
        }

        if (user.getAge() <= 0) {
            throw new badRequest("Age must be greater than 0");
        }

        return userRepo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User updateUser(User user) {
        User existingUser = userRepo.findById(user.getId())
                .orElseThrow(() -> new dataNotFound("User not found with ID: " + user.getId()));

        if (user.getName() == null || user.getName().isBlank()) {
            throw new badRequest("Name is required");
        }

        // Update fields
        existingUser.setName(user.getName());

        if (user.getAge() <= 0) {
            throw new badRequest("Age must be greater than 0");
        }
        existingUser.setAge(user.getAge());

        if (user.getOcupation() != null && !user.getOcupation().isBlank()) {
            existingUser.setOcupation(user.getOcupation());
        }
        
        return userRepo.save(existingUser);
    }

    @Override
    public void deleteUser(long id) {
        User user = userRepo.findById(id)
            .orElseThrow(() ->
                new dataNotFound("User not found with ID: " + id));
        userRepo.delete(user);
    }

}
