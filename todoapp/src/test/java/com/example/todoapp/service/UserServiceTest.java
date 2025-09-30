package com.example.todoapp.service;

import com.example.todoapp.model.User; // Add this import
import com.example.todoapp.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.mockito.ArgumentMatchers.any; // Explicit import for any()
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void registerUser_EncodesPassword() {
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        userService.registerUser("user", "password");
        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode("password");
    }
}