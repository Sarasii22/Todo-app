package com.example.todoapp.service;

import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void addTask_WithEmptyTitle_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> taskService.addTask("", "userId"));
    }

    @Test
    void addTask_WithValidTitle_ReturnsSavedTask() {
        Task expectedTask = new Task();
        expectedTask.setTitle("Test Task");
        expectedTask.setCompleted(false);
        expectedTask.setUserId("userId");
        when(taskRepository.save(any(Task.class))).thenReturn(expectedTask);

        Task result = taskService.addTask("Test Task", "userId");

        assertEquals("Test Task", result.getTitle());
        assertEquals(false, result.isCompleted());
        assertEquals("userId", result.getUserId());
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void addTask_WithValidTitle_SavesToRepository() {
        Task expectedTask = new Task();
        expectedTask.setTitle("Test Task");
        expectedTask.setCompleted(false);
        expectedTask.setUserId("userId");
        when(taskRepository.save(any(Task.class))).thenReturn(expectedTask);

        Task result = taskService.addTask("Test Task", "userId");

        verify(taskRepository).save(any(Task.class));
        assertEquals("Test Task", result.getTitle());
    }
}