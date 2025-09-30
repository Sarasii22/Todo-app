package com.example.todoapp.model;

import org.springframework.data.annotation.Id;
import lombok.Data;

@Data
public class Task {
    @Id
    private String id;
    private String title;
    private boolean completed;
    private String userId; // Links to User
}