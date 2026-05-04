package com.example.demo.serviceTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.entity.User;
import com.example.demo.exception.badRequest;
import com.example.demo.exception.dataNotFound;
import com.example.demo.repo.userRepo;
import com.example.demo.service.userServiceImpl;

@ExtendWith(MockitoExtension.class)
public class userServiceTest {

    @Mock
    private userRepo userRepo;

    @InjectMocks
    private userServiceImpl userService;

    @Test
    public void successCreateUser() {
        User user = new User();
        user.setName("John Doe");
        user.setAge(30);
        user.setOccupation("Developer");
        
        when(userRepo.save(user)).thenReturn(user);
        User createdUser = userService.createUser(user);

        assertEquals("John Doe", createdUser.getName());
        assertEquals(30, createdUser.getAge());
        assertEquals("Developer", createdUser.getOccupation());
    }

    @Test
    public void badRequestCreateUser() {
        User user = new User();

        Exception result = assertThrows(badRequest.class, () -> userService.createUser(user));
        assertEquals("Name is required", result.getMessage());
    }

    @Test
    public void successUpdateUser() {
        User existingUser = new User();
        existingUser.setName("John Doe");
        existingUser.setAge(30);
        existingUser.setOccupation("Developer");

        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("Jane Doe");
        updatedUser.setAge(28);
        updatedUser.setOccupation("Designer");

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.of(existingUser));
        when(userRepo.save(existingUser)).thenReturn(updatedUser);

        User result = userService.updateUser(updatedUser);

        assertEquals("Jane Doe", result.getName());
        assertEquals(28, result.getAge());
        assertEquals("Designer", result.getOccupation());
    }

    @Test
    public void dataNotFoundUpdateUser() {
        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("Jane Doe");
        updatedUser.setAge(28);
        updatedUser.setOccupation("Designer");

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.empty());
        
        Exception result = assertThrows(dataNotFound.class, () -> userService.updateUser(updatedUser));
        assertEquals("User not found with ID: 1", result.getMessage());
    }

    @Test
    public void badRequestUpdateUser() {
        User existingUser = new User();
        existingUser.setName("John Doe");
        existingUser.setAge(30);
        existingUser.setOccupation("Developer");

        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setAge(28);
        updatedUser.setOccupation("Designer");

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.of(existingUser));

        Exception result = assertThrows(badRequest.class, () -> userService.updateUser(updatedUser));
        assertEquals("Name is required", result.getMessage());
    }

    @Test
    public void successDeleteUser() {
        User existingUser = new User();
        existingUser.setId(1L);
        existingUser.setName("John Doe");
        existingUser.setAge(30);
        existingUser.setOccupation("Developer");

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.of(existingUser));
        
        userService.deleteUser(1L);
        verify(userRepo).delete(existingUser);
    }

}
