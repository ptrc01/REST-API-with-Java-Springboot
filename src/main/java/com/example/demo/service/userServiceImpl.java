package com.example.demo.service;

import java.util.List;

import com.example.demo.security.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.demo.entity.User;
import com.example.demo.exception.badRequest;
import com.example.demo.exception.dataNotFound;
import com.example.demo.repo.userRepo;

@Service
@AllArgsConstructor
public class userServiceImpl implements userService {

    private final userRepo userRepo;
    private final JwtUtil jwtutil;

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

        if (user.getOccupation() != null && !user.getOccupation().isBlank()) {
            existingUser.setOccupation(user.getOccupation());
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

    @Override
    public User register(User user) {
        if(userRepo.findByEmail(user.getEmail()) != null ){
            throw new badRequest("Email already registered!");
        }

        if(userRepo.findByUsername(user.getUsername()) != null) {
            throw new badRequest("Username already taken");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    @Override
    public String login(String username, String password) {
        User user = userRepo.findByUsername(username);

        if (user == null){
            throw new dataNotFound("User not found!");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if (!encoder.matches( password, user.getPassword() ) ){
            throw new badRequest("Invalid username or password");
        }
        return jwtutil.generateToken(username);
    }

}
