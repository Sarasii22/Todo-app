package com.example.todoapp.model;

import org.springframework.data.annotation.Id;
import lombok.Data;

@Data
public class User {
    @Id
    private String id;
    private String username;
    private String password; // Will be encrypted later with security
}